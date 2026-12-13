# NOVA VPN Free-Only Product Policy

This is the project's product and implementation requirement.

## User-facing features

Everything included in the NOVA app must be available without payment:
- Connection and disconnection
- Available server list and protocol selection
- Security and privacy settings
- Connection history
- Account/profile screens, if retained
- Support and app information

Do not implement:
- VIP or Premium plans
- Paid subscriptions or renewals
- In-app purchases or payment screens
- Feature limits that require payment
- Ads, ad SDKs, or tracking for advertising

If a design screen currently shows subscription plans, replace it with a clearly labeled free-features / connection-status screen. Do not display fake prices, fake server locations, fake latency, or fake availability.

## Infrastructure and honest limits

The client software and repository are free. Real VPN traffic still needs a reachable server and network bandwidth. Use only a provider plan explicitly marked free/Always Free, and check its current eligibility and estimated cost before provisioning. Never enable paid resources, paid upgrades, or usage that can incur charges.

A free provider may impose quotas, require identity/payment-card verification, run out of capacity, change terms, or discontinue a free offer. NOVA must disclose these limits and must never claim that hosting is guaranteed free forever.

## Release acceptance checklist

- [ ] No paywall, VIP, premium, subscription, purchase, or payment flow.
- [ ] No advertising SDK or advertising tracker.
- [ ] No paid server provisioning automation.
- [ ] Clear notice when no free server is configured.
- [ ] Do not label demo server data as live.
- [ ] Do not ship or commit private keys or cloud credentials.
- [ ] Verify actual tunnel connectivity before showing Connected.
