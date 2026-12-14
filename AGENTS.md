# AGENTS.md — Vorn-MC/mod-template

Multiloader mod template for Vorn-MC, written in Kotlin with Kotlin DSL and a Gradle version catalog. It targets Fabric, Forge, NeoForge and Horizon.

## Organisation-wide instructions

Read [Vorn-MC/.github/AGENTS.md](https://github.com/Vorn-MC/.github/blob/main/AGENTS.md) first. The shared rules apply here, especially:

- English only in code, comments, commit messages and documentation.
- Small, focused commits.
- Push the working branch after every commit so CI runs early.
- Never push directly to `main`; open the pull request early so each push triggers CI.

This file only adds repository-specific details.

## Layout

| Path | Purpose |
| --- | --- |
| `core/` | Shared Kotlin code and unit tests |
| `fabric/` | Fabric entrypoint and resources |
| `neoforge/` | NeoForge entrypoint and resources |
| `forge/` | Forge entrypoint and resources |
| `horizon/` | Rust port scaffold |
| `gradle/libs.versions.toml` | Dependency and plugin versions |
| `.github/workflows/build.yml` | Build and metadata lint callers |

## Build and check

```bash
./gradlew :core:test :fabric:build :neoforge:build :forge:build
cargo test --manifest-path horizon/Cargo.toml
```

## Rules

- Keep `gradle.properties` and `gradle/libs.versions.toml` in sync with the supported Minecraft and loader versions.
- Keep the mod ID and data namespace `examplemod` unless a migration is planned.
- Do not commit `build/`, `run/`, `.gradle/` or IDE files.
