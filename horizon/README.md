# Horizon scaffold

This directory holds the Rust port of the template mod. It builds as a standalone crate so `cargo test` works without the Horizon SDK.

To turn it into a real Horizon mod:

1. Install the Horizon SDK and expose `horizon-mod-api` at `.horizon/sdk/api/crates/horizon-mod-api`.
2. Add `horizon-mod-api` to `Cargo.toml`.
3. Replace the placeholder API in `src/lib.rs` with the SDK entrypoints.
4. Keep `horizon-mod.toml` in sync with the mod ID, version and native revisions.

```bash
cargo test --manifest-path horizon/Cargo.toml
```
