# Agent Guidelines

## Engineering Rules

1. Keep this project client-only until a server-driven animation feature requires protocol support.
2. Prefer small, focused mixins that only touch rendering or animation state.
3. Keep package names under `io.github.theminiluca.animation`.
4. Add tests or compile checks for implementation changes when practical.
5. Do not add core/api/protocol/paper modules unless the feature needs non-client logic or plugin messaging.
6. Do not revert user changes or unrelated working tree changes.

## Current Scope

- Restore classic Minecraft animation feel, starting with client-side visual animation behavior.
- Build on Fabric for Minecraft 1.21.11 using Java 21.
