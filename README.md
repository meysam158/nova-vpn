# NOVA VPN

NOVA VPN is a personal-use Android VPN project based on the Google Stitch UI concept.

## Free-first project policy

NOVA is intended to remain free for personal use:
- No paid subscription, VIP tier, premium lock, or in-app purchase.
- No feature is intentionally hidden behind a paywall.
- No advertising SDK or ad-based monetization.
- No account is required for basic VPN use unless a future security feature genuinely needs one.
- Server setup must use a provider's explicitly free tier only. Never silently create paid resources.

**Important cost boundary:** the NOVA app and its source code can be free, but a VPN server, public IP, bandwidth, and cloud hosting are infrastructure supplied by a third party. Free-tier capacity and terms can change. This project cannot promise unlimited or permanently free hosting. If no eligible free server is available, NOVA must clearly say so rather than start a paid service.

## Design source

The initial Stitch export contains 13 HTML screens and a shared design-system document. The export is a UI prototype, not a production VPN client.

## Implementation status

Native Android implementation and VPN tunnel integration are still engineering tasks. The `server/` directory contains a WireGuard installer for an eligible Ubuntu VM. The installer does not provision a VM or bypass a cloud provider's account, identity, or capacity requirements.

Server locations, latency/load values, and IP addresses shown in the prototype are illustrative UI data. They must not be presented as live infrastructure or real assigned IP addresses.

## Security

Never commit VPN private keys, client configuration files, cloud credentials, or personal account data to this repository. See [server setup guide](server/README.md).
