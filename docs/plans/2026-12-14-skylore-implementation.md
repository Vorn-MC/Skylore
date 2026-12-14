# Skylore implementation plan

Status: draft, 2026-12-14

Target: Minecraft 26.3, Fabric, Forge and NeoForge, Java 25, Kotlin core.

Repository: `Vorn-MC/Skylore`

## 1. Product intent

Skylore replaces the global vanilla weather with a regional weather and wind
system. Weather is server-authoritative and rendered by the client. Wind is a
first-class field, not a cosmetic effect: it pushes players, boats and
projectiles, changes elytra flight, and drives precipitation and fog.

The first release should feel like a coherent weather layer, not a collection
of unrelated events:

- clear, cloudy, rain, storm, snow and fog vary by region;
- fronts move across the world and produce forecasts;
- wind has direction, strength, gusts and terrain modifiers;
- severe events are rare, warned and configurable;
- players can read the weather with instruments and a HUD;
- the server never simulates weather per block or per tick.

## 2. Scope

### 2.1 First release (0.1)

- Core weather state: clear, cloudy, rain, storm, snow, fog.
- Regional grid with moving fronts.
- Wind field with prevailing direction, gusts, altitude and simple terrain
  modifiers.
- Server simulation, persistence and networking.
- Client HUD: wind arrow, speed, weather icon, short forecast.
- Client rendering: rain, snow, fog, cloud tint, lightning, wind streaks.
- Gameplay: wind push on players, boats and projectiles; elytra turbulence and
  a configurable no-flight threshold with a warning.
- Commands and config.
- Unit tests for core simulation and config.

### 2.2 Second release (0.2)

- Forecasts, barometer/weather station items or blocks.
- Temperature, humidity and wetness.
- Hail, blizzard, heatwave, cold snap, sandstorm.
- Agriculture, fire, mob and village reactions.
- Weather alerts and shelter hints.
- Audio pass: wind, rain, thunder, indoor muffling.

### 2.3 Later releases

- Tornado and cyclone events with a safe, bounded implementation.
- Ash storms, volcanic events, geology.
- Aurora, meteor showers, eclipse and other sky events.
- Ecology events: insect swarms, migrations, blooms.
- Optional fantasy module.
- Ferrymen and Wayweaver integration: storm cancellations, boat drift, muddy
  roads, caravans delayed.
- Horizon support if the client rendering path can be shared.

### 2.4 Non-goals for 0.1

- Real fluid dynamics or a full meteorological simulation.
- Per-block weather or per-tick global scans.
- A shader pack dependency.
- Changing vanilla terrain generation.
- A full seasons system with crop calendars.

## 3. Architecture

### 3.1 Modules

| Module | Responsibility |
| --- | --- |
| `core/` | Pure Kotlin: weather model, fronts, wind, forecast, config, serialization-friendly state |
| `fabric/` | Fabric entrypoint, server tick, payloads, client entrypoint and renderer |
| `neoforge/` | NeoForge entrypoint, server tick, payloads, client entrypoint and renderer |
| `forge/` | Forge entrypoint, server tick, payloads, client entrypoint and renderer |
| `horizon/` | Deferred Rust scaffold; not part of 0.1 |

`core/` must not import Minecraft, loader or client classes. Loader modules
adapt the core to events, saved data, networking and rendering.

### 3.2 Core types

- `WeatherType`: CLEAR, CLOUDY, RAIN, STORM, SNOW, FOG, HAIL, BLIZZARD,
  HEATWAVE, COLD_SNAP, SANDSTORM, ASH_STORM, AURORA.
- `WeatherFront`: id, centre, radius, velocity, intensity, type, age, seed.
- `WeatherCell`: grid coordinates, precipitation, cloud cover, fog, temperature,
  humidity, wind vector, active event id.
- `WindSample`: x, z, speed, direction, gust, altitude, terrain factor.
- `Forecast`: per-region entries with time, type, confidence and wind.
- `WeatherEvent`: type, severity, start, duration, region, warning lead time.
- `SkyloreConfig`: all user-facing options with defaults and clamping.

### 3.3 Regional grid

- Cell size: 128 blocks by default, configurable 64-512.
- Simulation radius: 1024 blocks around each player by default, capped.
- Update cadence: weather state every 5 seconds; wind samples every 2 seconds;
  client interpolation every tick.
- Only cells near players are simulated. Cells outside the radius keep their
  last state and decay slowly when they re-enter.
- The world seed plus a per-front seed makes the simulation deterministic.
- The grid is saved with the world; fronts are saved with their age and
  velocity so a reload does not reset the weather.

### 3.4 Simulation loop

1. Advance existing fronts by velocity and age.
2. Spawn or decay fronts based on climate, season hooks and config.
3. Recompute cells covered by fronts.
4. Compute base wind from prevailing direction and pressure gradient.
5. Add gust noise, altitude factor and terrain factor.
6. Compute temperature, humidity, cloud, precipitation and fog.
7. Emit events and warnings.
8. Send changed cells and alerts to nearby clients.

The first version uses a small number of fronts and cheap math. It must remain
stable with several players and a large view distance.

## 4. Wind model

Wind is a vector per cell, interpolated on the client:

```text
wind = prevailing
     + frontGradient
     + gustNoise
     + altitudeFactor
     + terrainFactor
```

- `prevailing`: world-level direction and speed, slow variation.
- `frontGradient`: wind around a front, stronger near a storm.
- `gustNoise`: deterministic value noise with short pulses.
- `altitudeFactor`: stronger and steadier wind above the surface.
- `terrainFactor`: ridges accelerate, valleys channel, lee sides shelter.

Initial terrain modifier is sampled from a small height ring, not from a full
raycast. It is a gameplay approximation, not a fluid simulation.

## 5. Gameplay effects

### 5.1 Movement

- Walking and swimming: a small acceleration along the wind, scaled by config.
- Boats: stronger drift and turning resistance; storms make control harder.
- Projectiles: a small lateral drift, disabled by default for balance.
- Elytra: turbulence, lift changes and a no-flight threshold. The server
  applies the outcome; the client shows the warning and the HUD.

### 5.2 Environment

- Rain wets surfaces, creates puddles and slows some blocks.
- Snow accumulates in cold cells; ice forms on water at low temperature.
- Fog reduces visibility; indoor spaces muffle sound and reduce wind.
- Lightning starts fires only when the config allows it and a fire rule passes.
- Crops, saplings and animals react to temperature, rain, hail and drought.
- Villagers seek shelter during severe events.

### 5.3 Safety and balance

- Every dangerous effect has a warning lead time.
- Elytra no-flight is preceded by a HUD alert and a sound.
- Shelter is always available through vanilla blocks, caves and buildings.
- Profiles: `REALISTIC`, `ADVENTURE`, `LIGHT`, `OFF`.
- Server operators can disable damage, movement effects or visuals separately.

## 6. Client rendering

- Replace or blend vanilla rain/snow particles with regional precipitation.
- Fog colour and density from the local cell; indoor detection reduces it.
- Cloud tint and speed from the wind field.
- Lightning flashes from storm cells, with thunder delay by distance.
- Wind streaks, blowing snow, dust and ash particles.
- HUD: weather icon, wind arrow, speed, gust, temperature, forecast.
- Optional weather station block/item with a detailed panel.
- No core shader dependency. Shader compatibility is a later compatibility
  task, not a requirement.

## 7. Networking and persistence

- Server sends cell snapshots, wind samples, alerts and forecasts.
- Payloads are versioned and size-limited; changed cells only.
- Client interpolates between snapshots and never changes server state.
- Persistence uses the loader's saved-data mechanism with a serializable core
  state.
- A world reload keeps fronts, wind phase and forecast history.

## 8. Configuration

Initial fields:

| Field | Default | Notes |
| --- | --- | --- |
| `profile` | `REALISTIC` | `REALISTIC`, `ADVENTURE`, `LIGHT`, `OFF` |
| `weatherGridSize` | `128` | Blocks per cell |
| `simulationRadius` | `1024` | Blocks around players |
| `weatherUpdateSeconds` | `5` | Server state cadence |
| `frontFrequency` | `1.0` | Multiplier for new fronts |
| `maxFronts` | `8` | Per world |
| `windBaseSpeed` | `1.0` | Blocks per second at surface |
| `windGustStrength` | `0.6` | Multiplier |
| `windAltitudeFactor` | `1.5` | At high altitude |
| `windTerrainFactor` | `0.5` | Ridge/valley strength |
| `movementWindFactor` | `0.15` | Player push |
| `boatWindFactor` | `0.5` | Boat drift |
| `elytraWindLimit` | `18.0` | No-flight threshold |
| `elytraWarningSeconds` | `10` | Warning lead time |
| `enableFog` | `true` | Visual |
| `enableLightning` | `true` | Visual and fire |
| `enableTemperature` | `true` | Gameplay |
| `forecastHours` | `6` | HUD and station |
| `enableDamage` | `false` | Safe default |

All values are clamped on load. Unknown fields keep defaults. The config is
written on first launch and reloadable with a command.

## 9. Commands

All commands require permission level 2 unless noted.

- `/skylore status` — current cell, wind, temperature and active events.
- `/skylore forecast` — short forecast for the player's region.
- `/skylore weather <type> [duration]` — force a local event (admin/debug).
- `/skylore wind <speed> <direction>` — force wind for testing.
- `/skylore reload` — reload config.
- `/skylore debug` — grid, front and payload counters.

## 10. Compatibility and performance

- No hard dependency on seasons or weather mods. Use biome tags and optional
  integration hooks.
- Avoid conflicting with shaders: no required core shaders.
- Keep simulation near players; cache height and terrain factors.
- Limit payloads to changed cells; throttle alerts.
- Add a debug counter for simulation time and payload size.
- Test with two players far apart and with a player teleporting between cells.

## 11. Testing

### Core tests

- Front movement is deterministic for a fixed seed.
- Wind vector combines prevailing, front and gust terms within clamps.
- Forecast entries are stable and ordered.
- Config normalization clamps unsafe values.
- Grid cell transitions keep state and decay correctly.

### Loader tests

- Payload encode/decode round trip.
- Command permission and argument validation.
- Saved data round trip.
- Client interpolation does not overshoot.

### Manual scenarios

- Rain front crosses a village; precipitation follows the front.
- Storm wind pushes a boat and an elytra player; warning appears first.
- Fog reduces visibility outdoors but not indoors.
- Snow accumulates in a cold biome and melts in a warm one.
- Two players in different regions see different weather.
- Reloading the world keeps the front positions.

### CI

```bash
./gradlew :core:test :fabric:build :neoforge:build :forge:build
cargo test --manifest-path horizon/Cargo.toml
```

The reusable build and metadata lint workflows must stay green.

## 12. Delivery plan

Each step is a small commit and a push; each milestone is a pull request.

### M0 — Repository scaffold

- Create the repository from `Vorn-MC/mod-template`.
- Rename the mod ID, package, metadata, README, AGENTS and changelog.
- Add this plan.
- Verify the template build.

### M1 — Core weather model

- Add `WeatherType`, `WeatherFront`, `WeatherCell`, `WindSample`, `Forecast`.
- Add deterministic front movement and decay.
- Add config and normalization.
- Add core tests.

### M2 — Server simulation and persistence

- Add the regional grid and simulation loop.
- Add loader tick adapters and saved data.
- Add debug counters and `/skylore status`.
- Test reload and multi-player regions.

### M3 — Networking and client HUD

- Add payloads and client cache.
- Add HUD: wind arrow, speed, weather, forecast.
- Add `/skylore forecast` and `/skylore debug`.
- Test payload size and interpolation.

### M4 — Client weather rendering

- Regional rain, snow, fog, cloud tint and lightning.
- Wind streaks and blowing snow/dust.
- Indoor detection and sound muffling.
- Test with shaders disabled and enabled.

### M5 — Wind gameplay

- Player, boat and projectile wind effects.
- Elytra turbulence and no-flight warning.
- Config thresholds and safety profile.
- Test on a dedicated server with two clients.

### M6 — Events, forecast and instruments

- Hail, blizzard, heatwave, cold snap, sandstorm.
- Weather station and forecast item.
- Alerts, shelter hints and villager reactions.
- Balance pass.

### M7 — Documentation and release

- README, wiki pages, changelog and Modrinth/CurseForge metadata.
- Add Skylore to `Vorn-MC/.github` and `Vorn-MC/wikis`.
- Release 0.1.0.

## 13. Risks

- **Client/server divergence**: server owns state; client only interpolates.
- **Performance**: coarse grid, near-player updates, cached terrain factors.
- **Elytra frustration**: warning, configurable threshold, safe default.
- **Vanilla weather conflicts**: explicit replacement hooks per loader; test
  with and without other weather mods.
- **Scope creep**: geology, ecology and fantasy are separate milestones.
- **Shader conflicts**: no required shaders; compatibility is best effort.
- **Horizon**: deferred until the rendering path is proven on Java loaders.

## 14. Acceptance criteria for 0.1

- Weather varies by region and moves over time.
- Wind has a visible HUD and affects at least player movement and elytra.
- Rain, snow, fog, clouds and lightning render without shaders.
- Server state persists across reload.
- Config and commands work.
- Core tests and all loader builds pass.
- Two players in different regions see different weather.
