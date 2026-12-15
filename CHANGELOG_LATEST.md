# Version 14.0

First release for Minecraft 1.21.9 and 1.21.10, for Alex's Mobs Continued. Requires Animal Pens 2.6.0.

- Every animal shows what it drops when attacked, or that it is protected.
- Interactions are ordered like vanilla animals: feeding, products, extras, attack, ambient sound.
- Each interaction is in its own file (`animal_interactions/<entity>/<interaction>.json`), so datapacks can override a single interaction.
- Mob animations are registered through the Animal Pen addon API.
- Hummingbirds eat everything in the bee food tag, because Minecraft 1.21.4 removed the flowers item tag.
- Fixed Moose antler drop using a missing loot table.
- Fixed Stradpole giving a Terrapin bucket instead of a Stradpole bucket.
- Fixed Banana Slug slime drop using a missing loot table.
