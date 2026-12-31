# MKK Phone – Minecraft

MKK Phone is a Minecraft phone project for Java Edition and Bedrock Edition.

## Java Edition – Fabric 1.21.1

The current Java build includes:
- A registered MKK Phone item.
- Press **P** to open the in-game phone launcher.
- App tiles for MKK Chat, MKK Calls, MKK Video, Mitt MKK and MKK Store.
- Swedish and English key labels.
- A GitHub Actions build that creates a downloadable Fabric JAR artifact.

The launcher is an initial UI slice. The app tiles explain which service is needed; they do not pretend that online chat, calls, video or payments are already connected.

## Bedrock Edition

The repository includes behavior-pack and resource-pack foundations. The Bedrock implementation is not yet a complete playable phone; it still needs its item definition, textures, UI and scripts.

## Planned connected features

- Player-to-player direct and group chat.
- Voice calls and opt-in video calls.
- Contacts, notifications and presence.
- A Minecraft mobile shop for phone models and accessories.
- A safe Mitt MKK connection.

Online chat, voice/video calls and Java/Bedrock cross-play require a separate secure backend. Video calls need explicit camera and microphone permission, clear call controls, and block/report functionality.

Mitt MKK must connect through a secure API. Never put passwords, BankID codes, card details, private keys or payment secrets in a mod or resource pack. Real payments require an authorized payment provider and a certified payment flow. No real payment processing is included.

## Build Java Edition

Use JDK 21. Open the `java-fabric` folder in an IDE with Gradle support, or run:

```bash
gradle build
```

The GitHub Actions workflow also builds the Fabric JAR on pushes and pull requests. A successful build artifact will appear under the workflow run's **Artifacts** section.

## Status

This is active starter development, not a finished release. Test the generated mod against Minecraft 1.21.1 and the matching Fabric Loader/API before using it in a main world.
