# LiquidGlass

A client-side Fabric mod for Minecraft Java Edition 1.21.11.

## Visual scope

LiquidGlass is intended to restyle only inventory/container slots, the hotbar item-slot surfaces and item tooltip panels. Vanilla item icons, item colors, text, fonts, hearts, armor, hunger, recipes, slot interactions and container logic are not intentionally changed.

The shared handled-screen hook covers vanilla screens such as the player inventory, crafting table, chests, furnaces, blast furnace, smoker, anvil, grindstone, smithing table, brewing stand, hopper and dispenser/dropper screens.

## Build

Requirements: Java 21.

```sh
gradle build
```

The mod JAR is written to `build/libs/`. GitHub Actions also packages the JAR into a ZIP artifact named `LiquidGlass-1.21.11-Fabric`.

## Current implementation status

- [x] Fabric client mod project and metadata
- [x] Shared slot-surface rendering hook for handled screens
- [x] Hotbar item-slot surface hook
- [x] Tooltip panel rendering hook (requires in-game visual verification)
- [x] CI build and ZIP artifact packaging
- [ ] Runtime verification in Minecraft 1.21.11
- [ ] Visual tuning for readability and PvP
- [ ] Test matrix for all vanilla container types

A successful Gradle build confirms compilation and packaging only. It does not by itself prove that every mixin behaves correctly in a live Minecraft client. Please report any rendering issue with the screen name and a screenshot so it can be reproduced.
