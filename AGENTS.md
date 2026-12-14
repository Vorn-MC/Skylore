# AGENTS.md — Vorn-MC/Skylore

Regional weather, storms and wind for Minecraft 26.3, built for Fabric, Forge
and NeoForge with a shared Kotlin core.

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
| `core/` | Loader-agnostic weather, wind, forecast and config code |
| `fabric/` | Fabric entrypoint, networking and client rendering |
| `neoforge/` | NeoForge entrypoint, networking and client rendering |
| `forge/` | Forge entrypoint, networking and client rendering |
| `horizon/` | Rust scaffold, not part of the initial weather scope |
| `docs/plans/` | Implementation plans |
| `gradle/libs.versions.toml` | Dependency and plugin versions |
| `.github/workflows/build.yml` | Build and metadata lint callers |

## Build and check

```bash
./gradlew :core:test :fabric:build :neoforge:build :forge:build
cargo test --manifest-path horizon/Cargo.toml
```

## Rules

- Keep the mod ID and data namespace `skylore`.
- Keep the package root `dev.vornmc.skylore`.
- Keep `core/` free of Minecraft and loader classes; simulation, wind, forecast and config belong there.
- The server owns weather and wind state. Clients render and interpolate; they never decide gameplay outcomes.
- Do not simulate weather per block or per tick. Use the coarse regional grid and update only near players.
- Keep `gradle.properties` and `gradle/libs.versions.toml` in sync with the supported Minecraft and loader versions.
- Update `docs/plans/2026-12-14-skylore-implementation.md` when a phase or scope changes.
- Do not commit `build/`, `run/`, `.gradle/` or IDE files.
