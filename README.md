# MKK Phone – Minecraft

MKK Phone is a Minecraft mobile-phone project targeting Java Edition and Bedrock Edition.

## Planned phone apps
- MKK Chat: direct and group text chat
- MKK Calls: voice calls
- MKK Video: opt-in video calls
- Mitt MKK: a Minecraft-friendly app view
- MKK Store: an in-world shop for phones and accessories
- Minecraft: an in-game game/menu experience

## Editions
- Java Edition: Fabric mod scaffold for Minecraft 1.21.1 / Java 21.
- Bedrock Edition: Behavior Pack + Resource Pack scaffold.

## Important
This repository is a starter source project, not a finished or tested release. Cross-player chat, voice/video calls, cross-play, and account integration need a secure server service. Video calls require explicit camera/microphone permissions and controls. The Minecraft app tile is an in-game interface; it cannot launch a second full Minecraft client inside the current game.

Mitt MKK must use a secure backend/API. Never store passwords, BankID codes, card details, or payment secrets in the mod. Real payments require an authorized payment provider; no payment processing is implemented here.

## Java build
Use JDK 21 and Gradle. From java-fabric/, run gradle build after importing the project in an IDE or generating a Gradle wrapper. The first scaffold does not include the wrapper or a built mod JAR.

## Bedrock
Import both packs from bedrock/ into a development world and validate against the installed Bedrock version.
