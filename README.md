# PionHitClient

A client-side Fabric mod project for Minecraft Java Edition **1.21.11**.

## Current state

This repository contains the initial Java/Fabric project scaffold:
- Fabric client entrypoint
- Small client-module base class and registry
- FPS information module placeholder
- Local practice-session tracker placeholder

The HUD and in-game settings screen are not implemented yet. This is source code, not a finished or tested JAR.

## Build requirements

- Java 21
- Gradle
- Internet access for Gradle to download Minecraft and Fabric dependencies

From the repository directory, run:

```sh
gradle build
```

The output JAR will be in `build/libs/`.

## Project package

`dev.pionhit.client`

Mod ID: `pionhitclient`

## Scope

The project is intended for client-side interface, performance information, configuration, and local practice tools. It does not implement automated combat or automated aiming at other players.
