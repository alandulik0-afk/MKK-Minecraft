# MKK Minecraft – feature specification

All listed content is intended to exist inside the Minecraft world as playable blocks, items, vehicles, structures and interfaces. This is a specification; a feature is not complete until implemented and tested in-game.

## MKK Phone
- Craftable/obtainable phone item that opens an in-game phone interface.
- Calendar showing the current date and weekday.
- Apps planned: MKK Chat, MKK Calls, MKK Video, Mitt MKK, MKK Store and Settings.
- SIM cards and fictional mobile operators: MiauViq, KviQvik, Telekatt and Marsvinstelia.
- Chat/calls/video require a separate secure online service; UI placeholders are not live services.

## Buildings: choose-and-place construction system
- Add a dedicated in-game building catalogue item/menu.
- The player chooses a building, then selects a valid location in the world.
- Show a placement preview/outline before confirming.
- On confirmation, construct the selected structure at that exact location using Minecraft blocks.
- Check build permissions, world height, protected areas and available space before construction.
- Provide cancel/rotate options and avoid overwriting existing builds.
- Include all structure templates in the catalogue, grouped by category.

### Building catalogue
- Police station.
- Healthcare centre / vårdcentral.
- Hospital and ambulance station.
- Fire station.
- Post office and parcel sorting centre.
- MKK mobile-phone factory.
- MKK mobile-phone shop.
- General shops and supermarkets.
- Houses/apartment buildings and offices.
- Schools and other public buildings.
- Petrol stations, parking garages and service areas.
- Bus stations and railway stations.

## Roads, signs and traffic
- Road pieces: asphalt, straight roads, curves, T-junctions, crossroads, roundabouts, rural roads, city streets, motorways, ramps, bridges and tunnels.
- Markings: centre lines, edge lines, lane arrows, pedestrian crossings, cycle lanes and parking bays.
- Roadside objects: guardrails, barriers, streetlights, traffic lights, road signs, direction signs, speed-limit signs and motorway signs.
- Placeable speed cameras and other decorative/functional traffic equipment.

## Vehicles
- Driveable passenger cars.
- Police cars with in-game lights and siren effects.
- Postal vans/trucks.
- MKK delivery vehicles that transport phones from the factory to the shop and to the ordering player.
- Vehicle controls, fuel/energy and parking can be implemented as gameplay systems.

## Postal system
- Placeable mailboxes.
- Players can send and receive in-game letters and parcels.
- Postal vehicles can collect and deliver mail between mailboxes, post office and parcel centre.

## Delivery phases
1. Finish and test the Java phone item and launcher.
2. Implement the building catalogue, preview, placement validation and structure templates.
3. Add roads, markings, signs and street furniture.
4. Add vehicle framework and vehicle types.
5. Add postal and MKK phone-order delivery gameplay.
6. Implement phone calendar and SIM/operator screens.
7. Implement secure online communication services after the in-game foundations are stable.
8. Add Bedrock support and cross-edition testing.

## Implementation and safety notes
- Building placement must respect server permissions and protected regions.
- Do not silently replace terrain or player-built structures.
- Online chat/video and account features need secure backend services and privacy controls.
- This document describes planned features; it does not claim that they are already implemented.

## Functional rail and road transport (required gameplay, not decoration)

### Driveable vehicles
- Vehicles must be actual controllable entities that players can enter and drive.
- Implement steering, acceleration, braking, reverse, collision handling and dismounting.
- Passenger cars, police cars, postal vans/trucks and MKK delivery vans.
- Police vehicle lights and siren are in-game effects.
- Vehicles should use the road network where possible; road blocks are not required for basic vehicle movement.
- Multiplayer synchronization: passengers, vehicle position and controls must stay consistent for nearby players.

### Working trains
- Enterable locomotive and passenger/freight car entities.
- Placeable rail tracks, curves, switches/points, stations and platforms.
- Players can board, ride as passengers and leave at stations.
- A driver can control speed, braking and direction; train cars remain coupled while moving.
- Station stops, doors and passenger boarding/alighting.
- Multiplayer synchronization and collision/track validation.
- Trains must physically travel along the rail network; a decorative train model does not satisfy this requirement.

### Acceptance tests
- A player can enter, drive, steer, brake and exit each vehicle type.
- Another player sees the same vehicle movement in multiplayer.
- A player can board a train, travel between two stations, and get off.
- A train follows track curves and switches without leaving the rails.
- Vehicles and trains do not silently delete or overwrite player builds.
