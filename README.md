# Vorn-MC multiloader mod template

[![Loaders](https://img.shields.io/badge/Loaders-Fabric%20%2B%20Forge%20%2B%20NeoForge%20%2B%20Horizon-orange.svg?style=for-the-badge)](#version-support)
[![Minecraft](https://img.shields.io/badge/Minecraft-26.3-3C8527.svg?style=for-the-badge)](#version-support)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

A multiloader mod template for Vorn-MC. It uses a shared Kotlin `core`, one module per loader, a Gradle version catalog and the organisation's reusable CI workflows.

## Using this template

1. Create a repository from this template.
2. Replace `examplemod` with the mod ID and `dev.vornmc.examplemod` with `dev.vornmc.<modid>`.
3. Rename `Example Mod` and update the loader metadata files, `README.md`, `AGENTS.md` and `CHANGELOG.md`.
4. Update `gradle.properties` and `gradle/libs.versions.toml`.
5. Add the mod to `Vorn-MC/.github` and `Vorn-MC/wikis`.

## Modules

| Path | Purpose |
| --- | --- |
| `core/` | Loader-agnostic Kotlin code and unit tests |
| `fabric/` | Fabric entrypoint and resources |
| `neoforge/` | NeoForge entrypoint and resources |
| `forge/` | Forge entrypoint and resources |
| `horizon/` | Rust port scaffold |

## Version Support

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
