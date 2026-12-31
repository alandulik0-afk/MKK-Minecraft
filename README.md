# MKK Minecraft

MKK is being developed as two separate Minecraft implementations:
- **Java Edition (Fabric 1.21.1)** for PC.
- **Bedrock Edition add-on packs** as the separate route for compatible Bedrock platforms.

## Java Edition

The current Java prototype includes:
- MKK Phone item and launcher (press **P**).
- Meowis laptop item and a role-selection demo screen.
- Swedish and English item names.

The phone's Chat, Calls, Video, Mitt MKK and Store buttons are not connected to live services yet. The Meowis role screen is an offline UI prototype, not a real school system.

## Bedrock Edition

The Bedrock packs now include the first custom MKK Phone item definition and Swedish/English names. Its icon currently reuses a built-in Minecraft compass texture as a temporary placeholder.

This is an early add-on foundation, not a finished PS4 release. PlayStation 4 has platform-specific restrictions on importing and enabling custom add-ons; the pack must be tested on the actual console before PS4 compatibility can be claimed. The Bedrock version still needs the laptop, app UI, building catalogue, structures, vehicles, trains, roads and the rest of the requested systems.

## Planned gameplay systems

- A selectable building catalogue that generates structures at the chosen location.
- Roads, motorways, markings, signs, junctions and traffic controls.
- Drivable cars, police cars, post vehicles and delivery vehicles.
- Functional trains, carriages, stations and tracks.
- MKK phone production, SIM cards, shop and deliveries.
- Meowis laptop and separate teacher, student and guardian views.

These are planned features until implemented and tested in-game. Java and Bedrock require separate code and assets; a Java Fabric JAR cannot run on PS4.

## Online services and safety

Online chat, voice/video calls and cross-play need a secure backend. Never embed passwords, BankID codes, card details, API tokens or private keys in a mod or resource pack. No real banking, payments or government services are included.

## Build Java Edition

Use JDK 21 and Gradle from the `java-fabric` directory. GitHub Actions is configured to build the Fabric JAR. Use a successful workflow run's Artifacts section for the generated build.

## Project status

Active prototype development. Features are only marked complete after they have been built and tested in the relevant Minecraft edition.
