# Attribution and asset licensing

This mod ports cosmetic armour sets forward to 1.21.11. Two kinds of set exist,
and only one carries a redistribution obligation:

- Repacked sets. The look ships as textures from `resourcepacks/lowlands-vanity`,
  bundled in the mod jar. These redistribute another author's assets, so each is used under that
  author's terms and carries an in-game credit, shown in the item tooltip while
  SHIFT is held (the tooltip says so). They are listed below and
  in `resourcepacks/lowlands-vanity/ATTRIBUTION.md`, and are the rows in
  `VanitySources`.
- Referenced sets. The look is drawn at runtime from a mod the player already has
  installed (Aerial Hell, Enderscape, Expanded Weaponry, Frostiful, Scorchful,
  Mutant Monsters, and the rest). Nothing of theirs is repacked or redistributed,
  so no asset licence attaches to this project for them.

Geometry (Java model code) and the repacked textures both ship in the mod jar.
The textures come from `resourcepacks/lowlands-vanity/assets`, and the jar carries
each set's LICENSE and that folder's ATTRIBUTION.md
(`ATTRIBUTION_assets_mms-vanity.md`).

## Project-wide terms

The permissions below were granted for a non-commercial, private modpack. The
whole project inherits those conditions:

- Non-commercial. This mod, the resource pack, and any server or modpack shipping
  them must not be monetized.
- No third-party redistribution of the repacked assets. They travel with this
  project's own modpack distribution and must not be repackaged or re-hosted by
  others.

## Clothing of the Lowlands (Anton_Vaedak)

The Lowlands sets carry textures from **"Clothing of the Lowlands"** by
**Anton_Vaedak**, used with the author's permission granted 2026-08-16 under these
terms:

- Visible attribution to Anton_Vaedak and "Clothing of the Lowlands" is required,
  and players must be able to see that these assets come from his mod. This is
  provided in-game via item tooltips (stamped by `VanityKits`) and here.
- Non-commercial only.
- No third-party redistribution. The author's words: any use of the assets that
  can be tracked down to redistributed assets from the server "will not be
  tolerated." Accordingly these textures are git-ignored, are not published to
  packwiz, Modrinth or any other index, and are distributed only inside this
  project's own modpack.

Anton_Vaedak's assets remain **All Rights Reserved** and are **not** covered by
this project's MIT LICENSE. The MIT license applies to the mod's own source code
only. See the carve-out at the end of `LICENSE`.

The grant covers distribution inside this project's modpack. Publishing the
Lowlands textures as a standalone download (for example a public release asset)
is a different distribution form the grant does not clearly cover, and would make
the third-party redistribution the author forbids trivial. Do not do it without
confirming that specific form with the author.

## Weaver's Paradise (Vortianski)

The Weaver's Paradise sets carry textures from **"Weaver's Paradise"** by
**Vortianski** (<https://github.com/Vortianski/Weavers-Paradise>), which the
project declares as MIT. Visible attribution to Vortianski is required, and the
sets are used here on the same non-commercial, attribution-required basis as the
rest of this project.

MIT requires the copyright notice to travel with redistributed copies, and there
is no such notice upstream to copy. This project supplies one at
`resourcepacks/lowlands-vanity/assets/weaversparadise/LICENSE`: the standard MIT
terms with the copyright attributed to Vortianski, so a notice travels with the
copies. Its `VanitySources` row points at that file.

## Armor of the Ages (Poulpinou and TheGoldenWorld)

The Armor of the Ages sets carry textures from **"Armor of the Ages"** by
**Poulpinou and TheGoldenWorld** (<https://modrinth.com/mod/armor-of-the-ages>),
which declares MIT in its `fabric.mod.json`. The pack's geo and animation files
are generated from that mod's Java model code. A notice travels with the copies at
`resourcepacks/lowlands-vanity/assets/armoroftheages/LICENSE`, and the
`VanitySources` row supplies the in-game credit. Patreon-tier skins (silver,
amethyst, crystal) are not ported.

## Fantasy Armor (Kenddie and mon1tor)

The Fantasy Armor sets look like **"Fantasy Armor"** by **Kenddie and mon1tor**
(<https://www.curseforge.com/minecraft/mc-mods/fantasy-armor>), which is All Rights
Reserved and whose licence forbids shipping its jar or code. Nothing of it is
repacked: the mod stays installed and this project only writes its own small
`geo_armor/` definitions that name the mod's geo, texture and item model ids. The
sets draw only where the installed mod's assets are present, the assets are not
redistributable and not monetizable, and the `VanitySources` row supplies the
in-game credit. The mod's real items are converted into these skins as they load.
Its procedural cape physics is not carried over.

## Adding a future port

When a future set repacks another author's assets:

1. Get the permission in writing and record its terms here.
2. Add a `VanitySources.Source` row with the namespace, work, author, licence,
   and whether monetized or standalone redistribution is permitted. The load-time
   check rejects an incomplete row, and the row drives the in-game credit line.
3. Add the pack-side note in `resourcepacks/lowlands-vanity/ATTRIBUTION.md`.
4. If the author forbids standalone redistribution, keep the textures out of any
   public release asset and out of every public index.
