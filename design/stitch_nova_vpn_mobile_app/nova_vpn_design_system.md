---
name: "NOVA VPN Design System"
description: "A futuristic, high-trust dark-first design system for NOVA VPN on Android, built on deep midnight navy surfaces, electric blue and cyan telemetry accents, and crisp geometric typography."
---

## Overview

NOVA VPN is a commercial-grade Android VPN application engineered for speed, privacy, and zero-compromise security. The visual language balances **minimalist precision** with **subtle glassmorphism**—evoking the quiet confidence of an aerospace mission control interface.

- **Target Audience:** Privacy-conscious professionals, remote workers, travelers, and everyday mobile users who expect NordVPN/Proton-level polish and transparent telemetry.
- **Emotional Response:** Immediate clarity, cryptographic trust, effortless control, and real-time responsiveness.
- **Theme Polarity:** Dark-first by default (`#0D1322` midnight navy and `#080E1D` deep obsidian surfaces) with full light-mode token parity (`#FAF8FF` / `#FFFFFF`) for system-adaptive Android themes.

## Colors

The palette pairs **Electric Blue** (`#1D6BFF`) and **Subtle Cyan** (`#4CD7F6` / `#00687A`) against deep midnight navy neutrals (`#080E1D` to `#2F3445`) in dark mode, and crisp slate-tinted whites in light mode. Status colors (`success`, `warning`, `error`) are reserved strictly for live connection state, latency health, and security alerts—never decorative use.

```yaml
colors:
  accent: "#1D6BFF"
  cyan-accent: "#06B6D4"
  success: "#059669"
  on-success: "#1C1C1C"
  warning: "#B45309"
  on-warning: "#FFFFFF"
  light:
    primary: "#0053D4"
    on-primary: "#FFFFFF"
    primary-container: "#1D6BFF"
    on-primary-container: "#FFFEFF"
    secondary: "#00687A"
    on-secondary: "#FFFFFF"
    secondary-container: "#57DFFE"
    on-secondary-container: "#006172"
    tertiary: "#A53A00"
    on-tertiary: "#FFFFFF"
    tertiary-container: "#CE4A01"
    on-tertiary-container: "#FFFEFF"
    error: "#BA1A1A"
    on-error: "#FFFFFF"
    error-container: "#FFDAD6"
    on-error-container: "#93000A"
    background: "#FAF8FF"
    on-background: "#151B2B"
    surface: "#FAF8FF"
    surface-dim: "#D4D9EF"
    surface-bright: "#FAF8FF"
    surface-container-lowest: "#FFFFFF"
    surface-container-low: "#F2F3FF"
    surface-container: "#EAEDFF"
    surface-container-high: "#E2E7FD"
    surface-container-highest: "#DDE2F8"
    on-surface: "#151B2B"
    surface-variant: "#DEE2F4"
    on-surface-variant: "#424655"
    outline: "#737687"
    outline-variant: "#C2C6D8"
    inverse-surface: "#2A3040"
    inverse-on-surface: "#EEF0FF"
    inverse-primary: "#B3C5FF"
    shadow: "#000000"
    scrim: "#000000"
  dark:
    primary: "#B3C5FF"
    on-primary: "#002B75"
    primary-container: "#1D6BFF"
    on-primary-container: "#FFFEFF"
    secondary: "#4CD7F6"
    on-secondary: "#003640"
    secondary-container: "#03B5D3"
    on-secondary-container: "#00424E"
    tertiary: "#FFB599"
    on-tertiary: "#5A1C00"
    tertiary-container: "#CE4A01"
    on-tertiary-container: "#FFFEFF"
    error: "#FFB4AB"
    on-error: "#690005"
    error-container: "#93000A"
    on-error-container: "#FFDAD6"
    background: "#0D1322"
    on-background: "#DDE2F8"
    surface: "#0D1322"
    surface-dim: "#0D1322"
    surface-bright: "#33394A"
    surface-container-lowest: "#080E1D"
    surface-container-low: "#151B2B"
    surface-container: "#191F2F"
    surface-container-high: "#242A3A"
    surface-container-highest: "#2F3445"
    on-surface: "#DDE2F8"
    surface-variant: "#424655"
    on-surface-variant: "#C2C6D8"
    outline: "#8C90A1"
    outline-variant: "#424655"
    inverse-surface: "#DDE2F8"
    inverse-on-surface: "#2A3040"
    inverse-primary: "#0054D7"
    shadow: "#000000"
    scrim: "#000000"
```

## Typography

NOVA VPN uses **Poppins** for geometric, authoritative display and section headers, **Lato** for clean, high-legibility body copy and settings descriptions, and **Spline Sans Mono** for IPv4/IPv6 addresses, ping telemetry, encryption ciphers, and connection timers (`tabular-nums`).

```yaml
typography:
  display-lg:
    fontFamily: "Poppins"
    fontSize: 40px
    fontWeight: 700
    lineHeight: 46px
    letterSpacing: -0.75px
  display-lg-mobile:
    fontFamily: "Poppins"
    fontSize: 30px
    fontWeight: 700
    lineHeight: 36px
    letterSpacing: -0.5px
  headline-lg:
    fontFamily: "Poppins"
    fontSize: 28px
    fontWeight: 600
    lineHeight: 34px
    letterSpacing: -0.35px
  headline-md:
    fontFamily: "Poppins"
    fontSize: 22px
    fontWeight: 600
    lineHeight: 28px
    letterSpacing: -0.2px
  title-lg:
    fontFamily: "Poppins"
    fontSize: 18px
    fontWeight: 600
    lineHeight: 24px
    letterSpacing: -0.1px
  title-md:
    fontFamily: "Poppins"
    fontSize: 16px
    fontWeight: 600
    lineHeight: 22px
    letterSpacing: 0px
  body-lg:
    fontFamily: "Lato"
    fontSize: 16px
    fontWeight: 400
    lineHeight: 24px
    letterSpacing: 0px
  body-md:
    fontFamily: "Lato"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0.1px
  body-sm:
    fontFamily: "Lato"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 16px
    letterSpacing: 0.2px
  label-lg:
    fontFamily: "Lato"
    fontSize: 14px
    fontWeight: 700
    lineHeight: 20px
    letterSpacing: 0.2px
  label-md:
    fontFamily: "Lato"
    fontSize: 12px
    fontWeight: 700
    lineHeight: 16px
    letterSpacing: 0.4px
  label-sm:
    fontFamily: "Lato"
    fontSize: 11px
    fontWeight: 700
    lineHeight: 14px
    letterSpacing: 0.5px
  mono-lg:
    fontFamily: "Spline Sans Mono"
    fontSize: 18px
    fontWeight: 600
    lineHeight: 24px
    letterSpacing: 0px
  mono-md:
    fontFamily: "Spline Sans Mono"
    fontSize: 14px
    fontWeight: 500
    lineHeight: 20px
    letterSpacing: 0px
  mono-sm:
    fontFamily: "Spline Sans Mono"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 16px
    letterSpacing: 0.2px
```

## Layout & Spacing

Designed mobile-first for Android smartphones (`390px` viewport width) using a fluid single-column grid with `16px` horizontal page margins and a `4px` / `8px` spacing rhythm. Persistent bottom navigation (`72px` height + safe-area) anchors top-level destinations (`Home`, `Servers`, `Security`, `Account`), while task flows and detail views use a clean contextual top bar with a back action.

```yaml
spacing:
  gutter-xs: 4px
  gutter-sm: 8px
  gutter-md: 12px
  gutter-lg: 16px
  gutter-xl: 24px
  section: 32px
  page-margin: 16px
```

## Elevation & Depth

NOVA VPN uses **tonal surface layering** paired with **subtle glassmorphism** (`backdrop-blur-md` and translucent `outline-variant` hairline borders) to separate interactive cards from the deep midnight canvas. Avoid heavy drop shadows in dark mode; use `surface-container-low` → `surface-container` → `surface-container-high` to step elevation outward, reserving soft electric-blue radial ambient glow strictly for the active VPN connection ring.

## Shapes

Modern Android / Material 3 inspired geometry with generous, tactile rounding: `24px` (`xl`) for primary dashboard hero cards and pricing tiers, `16px` (`lg`) for server rows and settings groups, `12px` (`md`) for buttons and inputs, and `9999px` (`full`) for status pills, switches, and the central Connect orb.

```yaml
rounded:
  sm: 6px
  DEFAULT: 12px
  md: 12px
  lg: 16px
  xl: 24px
  full: 9999px
```

## Motion & Micro-interaction

Motion is crisp, purposeful, and physics-inspired. Toggle switches and button presses respond in `120ms`; bottom sheets and screen transitions decelerate smoothly in `240ms`. The central Connect orb uses a slow, calm concentric pulse when actively connected or negotiating a WireGuard handshake, and honors `prefers-reduced-motion`.

```yaml
motion:
  state-change:
    duration: 120ms
    delay: 0ms
    timingFunction: ease-out
  surface-enter:
    duration: 240ms
    delay: 0ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
  surface-exit:
    duration: 160ms
    delay: 0ms
    timingFunction: cubic-bezier(0.3, 0, 1, 1)
  pulse-ring:
    duration: 2400ms
    delay: 0ms
    timingFunction: ease-in-out
```

## Voice & Content Strategy

- **Tone of Voice:** Calm, technically transparent, and reassuring—never alarmist or hype-driven. Say *"Protected via WireGuard · 14 ms"* rather than *"ULTIMATE MILITARY SHIELD ACTIVE!"*.
- **Capitalisation:** Sentence case for all headings, toggles, and descriptions; uppercase only for compact protocol/status badges (`WIREGUARD`, `STATIC IP`, `PRO`).
- **Terminology:** Consistent domain terms: *Connect / Disconnect*, *Smart Connect*, *Dedicated US IP*, *Kill Switch*, *Tunnel*, *Latency*.
- **Numbers & Telemetry:** Always use `tabular-nums` (`Spline Sans Mono`) for IPv4/IPv6 addresses, millisecond ping (`14 ms`), load percentages (`24%`), speeds (`142.8 Mbps`), and session timers (`02:14:39`).
- **Empty, Loading, & Error States:** Never fabricate a static IP or connection state. Unassigned Dedicated IP shows a clear provisioning state; disconnected state shows the real ISP/unprotected notice with a single primary *Connect Now* action.

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Badge** → `@components/badge.html` — `badge-numeric`, `badge-dot`
- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Input Field** → `@components/input-field.html` — `input-field-text`, `input-field-icon`
- **Toggle** → `@components/toggle.html` — `toggle-standard`, `toggle-label`, `toggle-description`
