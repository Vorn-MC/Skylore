# Skylore

[![Build](https://github.com/Vorn-MC/Skylore/actions/workflows/build.yml/badge.svg)](https://github.com/Vorn-MC/Skylore/actions/workflows/build.yml)
[![Minecraft](https://img.shields.io/badge/Minecraft-26.3-3C8527.svg?style=for-the-badge)](#version-support)
[![Loaders](https://img.shields.io/badge/Loaders-Fabric%20%2B%20Forge%20%2B%20NeoForge-orange.svg?style=for-the-badge)](#version-support)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

Skylore is a regional weather and wind mod for Minecraft 26.3. It replaces the
global vanilla weather with moving fronts, local precipitation, fog, storms and
a wind field that affects travel, boats and elytra flight.

The project is at the scaffold stage. The implementation plan is in
[`docs/plans/2026-12-14-skylore-implementation.md`](docs/plans/2026-12-14-skylore-implementation.md).

## Design

- Server-authoritative weather simulation on a coarse regional grid.
- Client rendering for rain, snow, fog, clouds, lightning and wind.
- Deterministic, seed-based fronts and gusts.
- Gameplay effects are configurable and warned before they become dangerous.
- No hard dependency on shaders, seasons mods or other weather mods.

## Modules

| Path | Purpose |
| --- | --- |
| `core/` | Loader-agnostic weather, wind, forecast and config code |
| `fabric/` | Fabric entrypoint, networking and client rendering |
| `neoforge/` | NeoForge entrypoint, networking and client rendering |
| `forge/` | Forge entrypoint, networking and client rendering |
| `horizon/` | Rust scaffold, not part of the initial weather scope |

## Version support

| Minecraft | Fabric | Forge | NeoForge | Horizon |
| :--- | :---: | :---: | :---: | :---: |
| 26.3 | Yes | Yes | Yes | Scaffold |

## Build

```bash
./gradlew :core:test :fabric:build :neoforge:build :forge:build
cargo test --manifest-path horizon/Cargo.toml
```

The loader jars are written to each module's `build/libs/` directory.

## Licence

MIT. See [LICENSE](LICENSE).
