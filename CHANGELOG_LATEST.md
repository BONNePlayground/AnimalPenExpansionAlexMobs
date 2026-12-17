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
- Cockroach ootheca is produced every 24000 ticks, like in Alex's Mobs.
- Bison shearing gives 2-3 fur, like in Alex's Mobs.
- Alligator Snapping Turtle shearing gives a Spiked Scute with a 5% chance.
- Banana Slug slime is produced every 24000-36000 ticks, like in Alex's Mobs.
- Lobster, Mantis Shrimp and Mimic Octopus sit on the aquarium floor; Cachalot Whale and Orca sit lower in aquariums.
- Anaconda can no longer be picked up: Animal Pens shows only its head, as its body is made of separate entities.
