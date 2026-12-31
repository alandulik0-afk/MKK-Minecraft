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

The road catalogue is available through the same item, or directly with `/mkkroad list` and `/mkkroad street`, `/mkkroad motorway`, `/mkkroad countryroad`, `/mkkroad crosswalk`, `/mkkroad roundabout`, `/mkkroad trafficlights`, `/mkkroad streetlights`, `/mkkroad postbox` and `/mkkroad signpost`, `/mkkroad traintrack` and `/mkkroad trainstation`. The rail prototype uses Minecraft powered rails and minecarts; it is rideable with vanilla minecarts, but custom locomotives and carriages are not implemented. These are block-built prototypes; the traffic lights do not cycle automatically yet.

The first templates are simple block-built prototypes. They generate a structure at the command user's position and can replace terrain in that footprint, so use an open, flat area. In creative inventory, select **MKK-byggkatalog** and right-click to open the graphical catalogue. The catalogue also has a button to switch to the road catalogue.

In the Java creative Tools tab, the four vehicle items can be used to spawn a named rideable minecart. Build a track first with `/mkkroad traintrack` or `/mkkroad trainstation`; these are rail-based prototypes, not cars that can drive freely on asphalt.

The phone's Chat, Calls, Video, Mitt MKK and Store buttons are not connected to live services yet. The Meowis role screen is an offline UI prototype, not a real school system.

## Bedrock Edition

The Bedrock packs include:
- MKK Phone, Meowis laptop and four operator SIM item definitions.
- Swedish and English item names.
- Building functions for the original 14 structure types.
- Road catalogue and minecart-based rail line/station prototypes.
- Four vehicle spawn functions; these currently spawn ordinary minecarts and need rails.
- New structure prototypes: car repair garage, EV charging area, supermarket checkout counters, ferry terminal and a docked passenger ferry.

### Bedrock commands

Activate both MKK packs and enable cheats, then run:
- `/function mkk/catalogue` for the building list.
- `/function mkk/roads/catalogue` for roads.
- `/function mkk/build/verkstad` for a repair-garage building.
- `/function mkk/build/laddstation` for EV charging posts.
- `/function mkk/build/kassor` for four checkout-counter props.
- `/function mkk/build/farjeterminal` for a ferry terminal.
- `/function mkk/build/farja` for a docked ferry model.
- `/function mkk/build/mack` for the existing fuel-station building.
- `/function mkk/build/matbutik` for the existing supermarket building.

Example: `/function mkk/build/polisstation`, `/function mkk/roads/motorway` or `/function mkk/rail/track`. Use `/function mkk/rail/catalogue` for rail commands. These functions create block-built structures at the command execution location and can replace blocks in the target area. Use an open, flat area.

**Current Bedrock gameplay status:** the building templates are structures, and the economy/service commands below are command-driven gameplay prototypes. MKK fuel, battery and condition values are player scoreboard values; they are not yet physically linked to a moving car entity. Refuelling, charging and repair deduct fictional MKK credits and update those values. Supermarket product commands deduct fictional MKK credits and give an item. Membership discounts are supported. Ferry ticket/boarding/route commands simulate a crossing by moving passengers; the ship itself is still a static structure. No real cards, bank details or payment credentials are collected.

The Bedrock items currently use temporary built-in Minecraft icons. The Bedrock version is an early add-on foundation, not a finished PS4 release. PlayStation 4 has platform-specific restrictions on importing and enabling custom add-ons; the pack must be tested on the actual console before PS4 compatibility can be claimed.

### Bedrock vehicle-service and supermarket commands

Run `/function mkk/economy/setup` once in a new test world to create MKK balance and membership. If you already have a world with the economy set up, run `/function mkk/vehicle/setup` once to add fuel, battery and vehicle-condition scoreboards without adding another 100 MKK.

- `/function mkk/vehicle/setup` — one-time setup for vehicle values in an existing world.
- `/function mkk/vehicle/refuel` — spend 20 MKK for +50 fuel (up to 100).
- `/function mkk/vehicle/charge` — spend 15 MKK for +50 battery (up to 100).
- `/function mkk/vehicle/repair` — spend 30 MKK to restore vehicle condition to 100.
- `/function mkk/vehicle/status` — show fuel, battery and condition values.
- `/function mkk/shop/buy_apple`, `/function mkk/shop/buy_bread`, `/function mkk/shop/buy_milk` — buy one item for 10 MKK, or 8 MKK with membership.
- `/function mkk/shop/scan_member` — activate the in-game membership discount.
- `/function mkk/shop/checkout` and `/function mkk/shop/self_checkout` — retain the bread checkout test.

These commands are run by the player at the relevant station/terminal. They are not yet activated automatically by touching a pump, charger or checkout block. Fuel, battery and condition are not yet consumed by driving or damage, because free-driving custom cars are not implemented. The MKK balance is fictional Minecraft currency only.

## Planned gameplay systems

Still to implement and test:
- A graphical, place-and-build catalogue with a preview and rotation.
- More detailed interiors and individual designs for every building.
- Roads with signs, junctions, exits, traffic lights, guardrails and bus stops.
- Free-steering drivable cars, police cars, post vehicles and delivery vehicles with custom models, lights and road handling.
- Automatic pump/charger/repair-station interactions, vehicle-linked fuel and battery consumption, and actual vehicle damage/handling; command-based service values and payments are now prototyped.
- Physical checkout interaction, product/barcode scanning, a full product catalogue and an in-game card-terminal animation; command-based product purchases and membership discounts are now prototyped.
- Functional ferries with boarding, doors, passenger decks, routes and timetables. Ships should be fictional MKK vessels inspired by Baltic Sea ferries; no official Stena Line branding or assets are included.
- Functional trains, carriages, stations, switches and tracks.
- MKK phone production, SIM cards, shop inventory and deliveries.
- Meowis laptop with separate teacher, student and guardian experiences.
- Online chat, voice/video calls, contacts and notifications.

These are planned features until implemented and tested in-game. Java and Bedrock require separate code and assets; a Java Fabric JAR cannot run on PS4.

## Online services and safety

Online chat, voice/video calls and cross-play need a secure backend. Never embed passwords, BankID codes, card details, API tokens or private keys in a mod or resource pack. Any in-game checkout/payment simulation must use fictional Minecraft currency only; it must not collect real payment credentials. No real banking, payments or government services are included.

## Build Java Edition

Use JDK 21 and Gradle from the `java-fabric` directory. GitHub Actions is configured to build the Fabric JAR. Use a successful workflow run's Artifacts section for the generated build.

## Project status

Active prototype development. Features are only marked complete after they have been built and tested in the relevant Minecraft edition.


## New Bedrock gameplay prototypes: tolls, ferry tickets and checkout

Run `/function mkk/economy/setup` once in a new test world to create the MKK currency objectives and give players a starting balance of 100 MKK. These are fictional in-game credits only.

- `/function mkk/toll/build` builds an A1-inspired toll plaza.
- `/function mkk/toll/pay` charges 25 MKK and removes the nearby barrier blocks when the player has enough balance.
- `/function mkk/ferry/ticket` charges 40 MKK for a ferry ticket.
- `/function mkk/ferry/board` marks a ticket-holding player as aboard.
- `/function mkk/ferry/depart` transports tagged passengers 80 blocks east as a test route.
- `/function mkk/ferry/return` transports newly boarded passengers 80 blocks west.
- `/function mkk/shop/scan_member` activates the player's MKK membership price.
- `/function mkk/shop/checkout` runs an ordinary checkout: it deducts 10 MKK (8 MKK for members) and gives one bread item as the purchased product.

- `/function mkk/shop/self_checkout` runs the same purchase flow at a self-checkout station.

These functions are early gameplay tests, not a finished ferry simulation. The ferry hull is still a static structure; the route currently simulates the crossing by moving passengers between test docks. There is not yet a moving ship entity, vehicle-on-deck transport, automatic card reader, product barcode scanner, full shop inventory, or animated toll barrier. The Java Fabric version does not yet include these Bedrock economy interactions. No real money, bank cards or personal payment details are involved.
