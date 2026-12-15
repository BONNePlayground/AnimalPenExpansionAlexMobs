# Version 6.3

First Fabric release, for Alex's Mobs Continued on Minecraft 1.20.1. Requires Animal Pens 2.6.0.

- Every animal shows what it drops when attacked, or that it is protected.
- Interactions are ordered like vanilla animals: feeding, products, extras, attack, ambient sound.
- Each interaction is in its own file (`animal_interactions/<entity>/<interaction>.json`), so datapacks can override a single interaction.
- Mob animations are registered through the Animal Pen addon API.
- Fixed Moose antler drop using a missing loot table.
- Fixed Stradpole giving a Terrapin bucket instead of a Stradpole bucket.
- Fixed Banana Slug slime drop using a missing loot table.
