# PionHitClient

A client-side Fabric utility mod for Minecraft Java Edition **1.21.11**.

## Implemented
- Fabric client entrypoint.
- Right Shift opens the in-game client menu.
- FPS HUD with an in-menu ON/OFF toggle.
- Lightweight client module registry and local practice-session counter.

## Planned
- Config persistence.
- More HUD widgets and visual settings.
- Offline-only aim-training exercises that do not steer the player's view or automate attacks.

## Build
Requirements: Java 21 and Gradle.

From the project directory:

```sh
gradle build
```

The remapped JAR is written to `build/libs/`.

## Versions
- Minecraft: 1.21.11
- Fabric Loader: 0.18.4
- Fabric API: 0.141.1+1.21.11
- Java: 21

## Controls
Default menu key: Right Shift. It can be changed in **Options → Controls → Key Binds → PionHitClient**.

## Scope
PionHitClient is a client-side UI, HUD and practice utility project. It does not automate combat or aim at other players.

## License
MIT
