# VoidTier Arsenal — Paper Edition

Java/Paper port of the VoidTier Arsenal weapon pack. Two components:

- `resourcepack/` — 35 custom item models, textures, and display names.
- `plugin/` — Paper plugin (Maven project) providing the 35 items, a give command, and the
  charge-ability particle effects.

## Requirements

- Paper 1.21.4 or later
- JDK 21
- Maven

## Building

```
cd plugin
mvn package
```

Output: `plugin/target/VoidTierArsenal-1.2.0.jar`. Install to the server's `plugins/` folder.

## Installing the resource pack

Zip the contents of `resourcepack/` (`pack.mcmeta` at the zip root) and host it, then
configure it via `server.properties` (`resource-pack`, `resource-pack-sha1`) or distribute
it to clients directly. Without the resource pack, items use vanilla appearance but retain
correct names, stats, and behavior.

## Usage

```
/vta give <weapon_id> [player]
```

Tab completion lists all 35 weapon ids.

## Combat design

Sword, axe, mace, spear, and bow categories are backed by their matching vanilla item
(`NETHERITE_SWORD`, `NETHERITE_AXE`, `MACE`, `NETHERITE_SPEAR`, `BOW`), so sweep, shield
disable, the mace smash mechanic, spear reach, and bow draw/shoot are all native vanilla
behavior. The neutral/staff category has no vanilla weapon type and is backed by a plain
stick with its own attack-damage modifier and durability.

The charge ability (particle aura while held, particle burst on completion) applies to
sword, axe, mace, and staff items. Bow and spear are excluded, since both use right-click
for their own native mechanics.

## Model notes

Item model geometry is converted from the original cube-based models. Each cube supports a
single rotation axis in this format; cubes using multi-axis rotation are converted using
their dominant axis. Position and scale are preserved exactly.
