# Moisturization (UNOFFICIAL)

Based on [the MIT 1.20.1 source](https://github.com/RandomMcSomethin/moisturization/tree/68dc4c6c72193f5a2dd48389873ab2c1e97042cf). Build with Java 21 and Gradle 9.2.1 using gradle build.

## Irrigation for Fabric 1.21.1

Power a sprinkler from below or from the side and leave the nozzle clear. By default the regular sprinkler reaches two blocks in each horizontal direction and the netherite version reaches four. A pulse starts a 15-second cycle.

Craft a sprinkler with five copper ingots, two water buckets and an iron ingot. Upgrade it at a smithing table with a netherite ingot and a netherite upgrade template.

Adjust water range, drying rate, crop growth and sprinkler timing in config/moisturization.json. With Simple Copper Pipes installed, enable sprinklersNeedWater to require a filled pipe pointing into each sprinkler.

## Requirements and testing

Install on client and server with Java 21, Fabric Loader 0.16.14+, Fabric API and Cloth Config 15.0.140+. Mod Menu is optional.

Dedicated server tests covered both sprinkler types, soil hydration and data reload. With Simple Copper Pipes 2.0.6 and FrozenLib 2.2.4, the connected sprinkler ran and the dry one stayed off. The server saved all dimensions but took over 45 seconds to exit with those optional mods. Client rendering and multiplayer balance remain untested.

Unofficial MIT port by JustHari01 of [Moisturization by RandomMcSomethin](https://www.curseforge.com/minecraft/mc-mods/moisturization-fabric). [Port source](https://github.com/JustHari01/Moisturization-1.21.1-Fabric-Port).

AI tools assisted with porting, testing, icon preparation and documentation.
