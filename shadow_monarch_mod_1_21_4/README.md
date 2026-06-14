# Shadow Monarch Fabric Mod Starter

A starter Fabric mod for Minecraft 1.21.4.

## Features included

- Mod name: Shadow Monarch
- Mod ID: shadowmonarch
- Package: com.spykesham.shadowmonarch
- First death awakening condition
- `/system yes`, `/system no`, `/system stats`, `/system daily`
- Private client-side 3D hologram renderer
- R key opens/closes hologram
- Y key accepts awakening
- N key rejects awakening and opens fake death screen
- Crystal / anchor / totem mastery starter XP logic
- Voice command manager placeholder
- Mic modes: OFF, PUSH_TO_TALK, ALWAYS_LISTEN

## Build

Install JDK 21.

If you have Gradle installed:

```bash
gradle build
```

If you add a Gradle wrapper later:

```bash
./gradlew build
```

The jar will be in:

```txt
build/libs/
```

## Run client

```bash
gradle runClient
```

## Important notes

This is a starter source zip, not a finished polished mod.
The mic system is only a placeholder because real speech recognition needs a local speech-to-text library or bridge.
The data store is memory-only for testing, so player data resets when the game/server restarts. Add persistent saving later.

Keep the mod fair: do not add auto crystal, auto totem, kill aura, reach boost, packet abuse, or auto anchor.


## Updated target
This package targets Minecraft 1.21.4 with Yarn 1.21.4+build.4 and Fabric API 0.119.4+1.21.4.
