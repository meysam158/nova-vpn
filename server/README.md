# NOVA VPN: free-tier WireGuard server

This folder contains a self-hosted WireGuard installer. GitHub stores the installer; the VPN runs on a separate Linux VM.

## Cost and availability

The software is free and open source. A cloud VM may be available on a provider's always-free tier, but availability, region capacity, account verification, and provider terms vary. Never enable paid resources or upgrades. This repository cannot create a cloud account or guarantee a permanently free public IP.

A practical option is an eligible Oracle Cloud Always Free Ampere A1 VM running Ubuntu 22.04/24.04. Oracle may require payment-card verification and free capacity is not guaranteed. Before creating anything, confirm the instance shape and estimated cost show 0 and that it is eligible for Always Free.

## Create the VM

1. Create an eligible Always Free Ubuntu VM with a public IPv4 address.
2. In the VM's Virtual Cloud Network security list or Network Security Group, add an ingress UDP rule for destination port 51820, source 0.0.0.0/0. Do not open TCP 51820.
3. Connect to the VM over SSH.
4. Download and run the installer:

       curl -fsSL https://raw.githubusercontent.com/meysam158/nova-vpn/main/server/setup-wireguard.sh -o setup-wireguard.sh
       sudo bash setup-wireguard.sh

The installer targets a fresh Ubuntu 22.04/24.04 server. It installs WireGuard, enables IPv4 forwarding, configures NAT, creates one client profile, and starts the tunnel service.

## Import on Android

1. Install the official WireGuard app.
2. Securely copy /root/nova-vpn-client/nova-client.conf from the VM to the phone.
3. In WireGuard, tap + then Import from file or archive.
4. Activate the imported tunnel.

## Verify

On the VM:

       sudo wg show
       sudo systemctl status wg-quick@wg0

On Android, activate the tunnel and visit an IP-check website. The displayed public IP should match the VM's public IPv4.

## Security notes

- The generated client profile contains a private key. Treat it like a password.
- Never upload wg0.conf, nova-client.conf, private keys, or cloud credentials to this repository.
- The script creates one client only. To add more devices, generate separate peer keys and unique tunnel IPs.
- This is a basic IPv4 full-tunnel setup, not an anonymity guarantee. Your cloud provider can associate traffic with your VM/account.
- Keep Ubuntu and WireGuard updated. Restrict SSH access to your own IP where practical.
- This installer does not configure IPv6 tunneling. Disable IPv6 on the client or ensure the app does not route IPv6 outside the tunnel if you need to avoid IPv6 leaks.
