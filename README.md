# MKK Minecraft

MKK is being developed as two separate Minecraft implementations:
- **Java Edition (Fabric 1.21.1)** for PC.
- **Bedrock Edition add-on packs** as the separate route for compatible Bedrock platforms.

## Java Edition

The current Java prototype includes:
- MKK Phone item that opens the launcher when used, plus the **P** key shortcut.
- Meowis laptop item and a role-selection demo screen.
- MKK Builder item, which opens a selectable in-game building catalogue.
- Four operator SIM items: MiauViq, KviQvik, Telekatt and Marsvinstelia.
- Four vehicle-spawner items: MKK car, police car, post vehicle and delivery van. The current Java vehicle prototype spawns named rideable vanilla minecarts and therefore requires rails; free-steering road vehicles and custom vehicle models are still pending.
- A server-side building command catalogue with 14 structure templates.

### Java building catalogue

Enable cheats / use an operator account, then run:
- `/mkkbuild list`
- `/mkkbuild polisstation`
- `/mkkbuild vardcentral`
- `/mkkbuild skola`
- `/mkkbuild mobilbutik`
- `/mkkbuild postkontor`
- `/mkkbuild brandstation`
- `/mkkbuild hus`
- `/mkkbuild lagenhetshus`
- `/mkkbuild kontor`
- `/mkkbuild matbutik`
- `/mkkbuild mack`
- `/mkkbuild fabrik`
- `/mkkbuild paketterminal`
- `/mkkbuild tagstation`

The road catalogue is available through the same item, or directly with `/mkkroad list` and `/mkkroad street`, `/mkkroad motorway`, `/mkkroad countryroad`, `/mkkroad crosswalk`, `/mkkroad roundabout`, `/mkkroad trafficlights`, `/mkkroad streetlights`, `/mkkroad postbox` and `/mkkroad signpost`, `/mkkroad traintrack` and `/mkkroad trainstation`. The rail prototype uses Minecraft powered rails and minecarts; it is rideable with vanilla minecarts, but custom locomotives and carriages are not implemented. These are block-built prototypes; the traffic lights do not cycle automatically yet.\n\nThe first templates are simple block-built prototypes. They generate a structure at the command user's position and can replace terrain in that footprint, so use an open, flat area. In creative inventory, select **MKK-byggkatalog** and right-click to open the graphical catalogue. The catalogue also has a button to switch to the road catalogue.

In the Java creative Tools tab, the four vehicle items can be used to spawn a named rideable minecart. Build a track first with `/mkkroad traintrack` or `/mkkroad trainstation`; these are rail-based prototypes, not cars that can drive freely on asphalt.\n\nThe phone's Chat, Calls, Video, Mitt MKK and Store buttons are not connected to live services yet. The Meowis role screen is an offline UI prototype, not a real school system.

## Bedrock Edition

The Bedrock packs now include:
- MKK Phone, Meowis laptop and four operator SIM item definitions.
- Swedish and English item names.
- A first building catalogue with 14 structure functions.
- A road catalogue with city street, motorway, country road, pedestrian crossing, roundabout, traffic lights, streetlights, signs and post boxes.
- A minecart-based rail line and station prototype.
- Four Bedrock vehicle spawn functions for car, police car, post vehicle and delivery van; these currently spawn ordinary minecarts and need rails.

### Bedrock commands

Activate both MKK packs and enable cheats, then run:
- `/function mkk/catalogue` for buildings.
- `/function mkk/roads/catalogue` for roads.

Example: `/function mkk/build/polisstation`, `/function mkk/roads/motorway` or `/function mkk/rail/track`. Use `/function mkk/rail/catalogue` for rail commands. The first rail system uses vanilla minecarts and powered rails; a custom locomotive and carriages are not implemented yet. Bedrock vehicle functions also spawn vanilla minecarts, not free-driving custom cars.

These functions build at the command execution location and can replace blocks in the target area. The Bedrock items currently use temporary built-in Minecraft icons. The Bedrock version is an early add-on foundation, not a finished PS4 release. PlayStation 4 has platform-specific restrictions on importing and enabling custom add-ons; the pack must be tested on the actual console before PS4 compatibility can be claimed.

## Planned gameplay systems

Still to implement and test:
- A graphical, place-and-build catalogue with a preview and rotation.
- More detailed interiors and individual designs for every building.
- Roads with signs, junctions, exits, traffic lights, guardrails and bus stops.
- Free-steering drivable cars, police cars, post vehicles and delivery vehicles with custom models, lights and road handling.
- Functional trains, carriages, stations, switches and tracks.
- MKK phone production, SIM cards, shop inventory and deliveries.
- Meowis laptop with separate teacher, student and guardian experiences.
- Online chat, voice/video calls, contacts and notifications.

These are planned features until implemented and tested in-game. Java and Bedrock require separate code and assets; a Java Fabric JAR cannot run on PS4.

## Online services and safety

Online chat, voice/video calls and cross-play need a secure backend. Never embed passwords, BankID codes, card details, API tokens or private keys in a mod or resource pack. No real banking, payments or government services are included.

## Build Java Edition

Use JDK 21 and Gradle from the `java-fabric` directory. GitHub Actions is configured to build the Fabric JAR. Use a successful workflow run's Artifacts section for the generated build.

## Project status

Active prototype development. Features are only marked complete after they have been built and tested in the relevant Minecraft edition.
