#!/usr/bin/env bash
set -Eeuo pipefail

# Run as root on a fresh Ubuntu 22.04/24.04 VPS.
if [[ "${EUID}" -ne 0 ]]; then
  echo "Run with sudo: sudo bash setup-wireguard.sh" >&2
  exit 1
fi

export DEBIAN_FRONTEND=noninteractive
apt-get update
apt-get install -y wireguard iptables curl qrencode

WAN_IF="$(ip -4 route get 1.1.1.1 | awk '{for (i=1;i<=NF;i++) if ($i=="dev") {print $(i+1); exit}}')"
if [[ -z "${WAN_IF}" ]]; then
  echo "Could not detect the public network interface." >&2
  exit 1
fi

install -d -m 700 /etc/wireguard /root/nova-vpn-client
umask 077
SERVER_PRIVATE="$(wg genkey)"
SERVER_PUBLIC="$(printf '%s' "${SERVER_PRIVATE}" | wg pubkey)"
CLIENT_PRIVATE="$(wg genkey)"
CLIENT_PUBLIC="$(printf '%s' "${CLIENT_PRIVATE}" | wg pubkey)"
SERVER_PUBLIC_IP="$(curl -4fsS https://api.ipify.org)"

cat >/etc/sysctl.d/99-nova-wireguard.conf <<'SYSCTL'
net.ipv4.ip_forward=1
SYSCTL
sysctl --system >/dev/null

cat >/etc/wireguard/wg0.conf <<EOF
[Interface]
Address = 10.77.0.1/24
ListenPort = 51820
PrivateKey = ${SERVER_PRIVATE}
SaveConfig = false
PostUp = iptables -A FORWARD -i wg0 -j ACCEPT; iptables -A FORWARD -o wg0 -m conntrack --ctstate RELATED,ESTABLISHED -j ACCEPT; iptables -t nat -A POSTROUTING -o ${WAN_IF} -j MASQUERADE
PostDown = iptables -D FORWARD -i wg0 -j ACCEPT; iptables -D FORWARD -o wg0 -m conntrack --ctstate RELATED,ESTABLISHED -j ACCEPT; iptables -t nat -D POSTROUTING -o ${WAN_IF} -j MASQUERADE

[Peer]
PublicKey = ${CLIENT_PUBLIC}
AllowedIPs = 10.77.0.2/32
EOF
chmod 600 /etc/wireguard/wg0.conf

cat >/root/nova-vpn-client/nova-client.conf <<EOF
[Interface]
PrivateKey = ${CLIENT_PRIVATE}
Address = 10.77.0.2/32
DNS = 1.1.1.1

[Peer]
PublicKey = ${SERVER_PUBLIC}
Endpoint = ${SERVER_PUBLIC_IP}:51820
AllowedIPs = 0.0.0.0/0
PersistentKeepalive = 25
EOF
chmod 600 /root/nova-vpn-client/nova-client.conf

systemctl enable --now wg-quick@wg0

echo
echo "NOVA WireGuard server is installed."
echo "Endpoint: ${SERVER_PUBLIC_IP}:51820/UDP"
echo "Client config: /root/nova-vpn-client/nova-client.conf"
echo "Copy the client config securely to your Android device and import it in WireGuard."
echo "Do NOT commit server or client private keys to GitHub."
qrencode -t ansiutf8 < /root/nova-vpn-client/nova-client.conf || true
