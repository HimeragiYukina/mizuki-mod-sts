# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

A Slay the Spire character mod (Mizuki from Arknights) built on the BasicMod template. Targets Java 8, runs under ModTheSpire alongside BaseMod and StSLib.

## Build & run

This is a Maven project. The build depends on jars from a local Slay the Spire / Steam Workshop installation — not on Maven Central.

- `mvn package` — compile, run JSON validation, and on success **copy the built jar into the STS mods folder** so ModTheSpire picks it up. There is no separate "install" step; packaging is the deploy.
- `images/cards_original/**` is **excluded from the jar** via a `<resources>` exclude in [pom.xml](pom.xml) (it's ~68MB of pre-mask source art the game never loads; kept in the repo only for regeneration). The exclude only governs the copy step, so after pulling this change run `mvn clean package` once — a plain `mvn package` over a stale `target/classes` keeps the old copies. Use `mvn clean package` for any jar you intend to ship.
- The Steam path is set via `<steam.windows>` in [pom.xml](pom.xml) (currently `F:/SteamLibrary/steamapps`). Update this to match the local Steam install before first build. Mac/linux profiles activate automatically by OS.
- Required workshop jars (resolved via `systemPath` against `${steam.path}`): `ModTheSpire.jar` (workshop id 1605060445), `BaseMod.jar` (1605833019), `StSLib.jar` (1609158507), plus `desktop-1.0.jar` from the base game.
- There are no unit tests. To test changes, package the jar and launch the game through ModTheSpire. Packaging while the game is running is fine but makes the running instance unstable — see "Known non-issues" in [README.md](README.md).

The `validate` phase runs `yaml-json-validator-maven-plugin` over `src/main/resources/**/*.json`, so malformed localization JSON fails the build early.

## Architecture

### Mod entry point and registration

[MizukiMod.java](src/main/java/mizuki/MizukiMod.java) is the `@SpireInitializer`. It registers everything via BaseMod subscriber callbacks. Cards, relics, and potions are **auto-discovered** at runtime via `basemod.AutoAdd` scanning the mod's package for subclasses of:

- `BaseCard` → `receiveEditCards` adds them and marks them seen in the compendium.
- `BaseRelic` → `receiveEditRelics` adds shared, color-pool, or character-pool relics depending on `relic.pool` / `relic.relicType`.
- `BasePotion` → `registerPotions` (called from `receivePostInitialize`) adds them with optional `playerClass` restriction.

Adding a new card/relic/potion = drop a new class extending the right base in the right package; **no central registry edit needed**. When adding/removing/retuning a **relic or potion**, also update the `Current Relics` / `Current Potions` tables in [README.md](README.md) (Name / 中文 / Tier|Rarity / Effect) and bump the counts. New potions that `Bartending` should be able to roll also need adding to `getRandomMizukiPotion()` + `mizukiPotionCount` in [MizukiMod.java](src/main/java/mizuki/MizukiMod.java).

### Resource layout and `${modID}` filtering

`modID` comes from `pom.xml` (`mizuki`). The Maven `resources` plugin filters JSON files only — it expands `${modID}` inside `*.json` so localized IDs and `ModTheSpire.json` references stay in sync with the pom. Non-JSON resources are copied unfiltered.

The resources folder under `src/main/resources/` **must be named the same as the mod's root Java package** (`mizuki/`). [`MizukiMod.checkResourcesPath`](src/main/java/mizuki/MizukiMod.java) derives the resource root from the package name at startup and crashes loudly if `images/` or `localization/` aren't found there.

### Card and ID conventions

- Every gameplay ID uses `MizukiMod.makeID("Foo")` → `"mizuki:Foo"` to avoid collisions with other mods. Card classes use `public static final String ID = makeID(ClassName.class.getSimpleName())`.
- Card art is auto-resolved by `TextureLoader.getCardTextureString(name, type)` from `images/cards/{attack|skill|power}/{ClassName}.png`, falling back to a per-type `default.png`. To add a new card image, just drop a PNG with the matching name in the matching subfolder.
- [`BaseCard`](src/main/java/mizuki/cards/BaseCard.java) wraps `CustomCard` with builder-style helpers (`setDamage`, `setBlock`, `setMagic`, `setExhaust`, etc.) and a **custom dynamic-variable system** (`setCustomVar`) for cards with extra numeric fields beyond damage/block/magic. Custom vars can be flagged as `DAMAGE` or `BLOCK` so they recompute through `applyPowers` / `calculateCardDamage`. When adding a new var-driven card, prefer `setCustomVar` over rolling a new `DynamicVariable`.
- Card stats are passed via [`CardStats`](src/main/java/mizuki/util/CardStats.java) to keep constructors short.

### Adding a new card

End-to-end:

1. Drop a `BaseCard` subclass in `src/main/java/mizuki/cards/` — `AutoAdd` registers it at runtime, no central registry edit.
2. Add a localization entry in `src/main/resources/mizuki/localization/zhs/CardStrings.json` keyed `${modID}:ClassName` with `NAME` + `DESCRIPTION` (and `UPGRADE_DESCRIPTION` if the upgrade changes wording). Existing keyword conventions: spaces around `虚无` (Ethereal), `消耗` (Exhaust), `固有` (Innate); `NL` for line breaks; `!D!`/`!B!`/`!M!` for damage/block/magic placeholders.
3. Place card art at `src/main/resources/mizuki/images/cards/<type>/ClassName.png` and `ClassName_p.png` (upgraded variant) — see pipeline below.
4. **Update the `Current Cards` section in [README.md](README.md)** — bump the totals in the distribution table, add the card to the right `<Rarity> — <Type>` list **and** to the matching `Card summaries` sub-table (Card / 中文 / Cost / Effect; include Chinese name and effect description), and re-evaluate the gap-analysis table and "Underserved archetypes" bullets. This applies to **any pool change**: adding a card, removing a card, or changing a card's rarity/type/cost. The chart, summary tables, and missing-archetype commentary must stay in sync with `src/main/java/mizuki/cards/`.

### Card art pipeline

Card art expects **25:19 aspect** — 250×190 for the in-card thumbnail, 500×380 for the single-card view (`_p.png`). The gitignored [`StSCardImagesCreator/`](StSCardImagesCreator/) tool generates both variants plus type-correct masks from one 500×380+ input:

1. Drop a 25:19, ≥500×380 PNG into `StSCardImagesCreator/cards/` **and** mirror the same file into the matching type subfolder of [`src/main/resources/mizuki/images/cards_original/`](src/main/resources/mizuki/images/cards_original/) — `attack/`, `skill/`, or `power/` matching the card's `CardType`. This keeps the pre-mask source checked into the repo so future regeneration doesn't need the gitignored `assets/` or `StSCardImagesCreator/` folders. If a card's type changes later, move the original to the new subfolder as well (the masked output in `images/cards/` follows the same structure).
2. Run `StSCardImagesCreator/run.bat` (wraps `java -jar StSCardImagesCreator-0.0.5-jar-with-dependencies.jar`).
3. Copy the pair from the output folder **matching the card's `CardType`** — `images/Attacks/`, `images/Skills/`, or `images/Powers/`. The tool renders **every** input into **all three** folders, each cut with that type's mask (`masks/{Attack|Skill|Power}Mask[_p].png`), so the masks differ per type and copying from the wrong folder succeeds silently but ships a wrongly-shaped image. Pick the folder by the card's type, not by whichever file exists.

When the source is the wrong aspect or below 500×380, preprocess before feeding the tool:

- **Crop to 25:19** with ImageMagick (`magick in.png -gravity center -crop WxH+0+0 +repage`). Cropping is lossless; padding usually looks wrong because the card frame doesn't accommodate borders.
- **Neural-upscale** low-res sources before the final downsize. waifu2x-caffe handles integer scales only (`-m noise_scale -s 2 -n 1 --model_dir <models/photo|cunet>` — `photo` for photographic art, `cunet` for anime/illustration). Typical pipeline: **lossless crop → waifu2x 2× → `magick -resize 500x380!` → StSCardImagesCreator**.

### Powers, actions, and the "Nervous Impairment" mechanic

Mizuki's signature mechanic lives in [`ApplyNervousAction`](src/main/java/mizuki/actions/ApplyNervousAction.java) + [`NervousImpairmentPower`](src/main/java/mizuki/powers/NervousImpairmentPower.java). Thresholds and damage values are centralized in [`MizukiConstants`](src/main/java/mizuki/util/MizukiConstants.java) — change tuning numbers there rather than hunting them in card files. When the stacked debuff hits `NERVOUS_IMPAIRMENT_THRESHOLD` (both detonation sites — fresh bulk application in the action, and incremental stacking in `stackPower`), the NI resets to 0 and the bearer gains 1 [`FrenzyPower`](src/main/java/mizuki/powers/FrenzyPower.java) via [`ApplyFrenzyAction`](src/main/java/mizuki/actions/ApplyFrenzyAction.java). Frenzy is the escalation: on each gain the bearer loses `FRENZY_DAMAGE_PER_STACK × (new Frenzy stacks)` HP (so 10, 20, 30…), and a **monster** is stunned (StSLib `StunMonsterPower`) only on its **first** Frenzy — which is what prevents boss stun-locking while letting sustained NI ramp into real damage. The damage is universal (the player's own self-NI detonations escalate too), so `ApplyFrenzyAction` is the single source of truth for both detonation sites; `Marionette.onDetonation` is also invoked there.

[`BasePower`](src/main/java/mizuki/powers/BasePower.java) adds an `amount2` secondary counter (rendered next to `amount`) — use it for powers that track two independent values without inheriting the normal stacking behavior of `amount`.

Every new power needs **two icons** named after the power class, loaded by `BasePower` via `TextureLoader`: `images/powers/<ClassName>.png` (32×32, required — if absent the game silently renders the `missing.png` placeholder) and `images/powers/large/<ClassName>.png` (84×84, used for the hi-def tooltip; optional but all existing powers ship one). Square-crop a focal detail from the card art and downscale (`magick in.png -gravity center -crop NxN+0+0 +repage -resize 32x32` / `-resize 84x84`). Also add a `${modID}:<ClassName>` entry to `PowerStrings.json` (`NAME` + `DESCRIPTIONS` array — `updateDescription()` typically concatenates `DESCRIPTIONS[i]` around `amount`).

### Mod settings

Persistent settings live in [`ModConfig`](src/main/java/mizuki/util/ModConfig.java) (ModTheSpire `SpireConfig`, saved as `mizuki/config.properties` in the MTS preferences folder) and are exposed on the BaseMod config panel built in `MizukiMod.makeSettingsPanel()`; toggle labels/tooltips come from `UIStrings.json` (`${modID}:ConfigPanel`). The one current setting, "lock content to Mizuki" (default off), keeps other characters from getting Mizuki cards: [`CardPoolPatch`](src/main/java/mizuki/patches/CardPoolPatch.java) instrument-patches both `CardLibrary.getAnyColorCard` overloads (covers Prismatic Shard rewards and Watcher's Foreign Influence), and `MizukiCharacter.getCardPool` returns an empty pool when the active run isn't Mizuki's (covers BaseMod's Diverse-modifier fill, which calls it on a dummy instance of every modded character). Relics, potions, and events don't need gating — relics register into Mizuki's custom color pool, potions are `playerClass`-restricted, and the mod adds no events; keep it that way or route new shared content through `ModConfig.isContentLockedToMizuki()`.

### Localization

Default language is **`zhs` (Simplified Chinese)**, set in [MizukiMod.java](src/main/java/mizuki/MizukiMod.java) (`defaultLanguage = "zhs"`). The default is always loaded; the active game language is layered on top, so missing keys silently fall back to zhs. Adding a new language = create `src/main/resources/mizuki/localization/<lang>/` with the same eight JSON files. `Keywords.json` is loaded separately via Gson into `KeywordInfo` and registered through `BaseMod.addKeyword`.

### Character

[`MizukiCharacter`](src/main/java/mizuki/character/MizukiCharacter.java) uses **Spine** (not Spriter) animation — `char_437_mizuki.atlas` + `.json` under `images/character/animation/battle_front/`. The `Meta` inner class holds `@SpireEnum` declarations for `PlayerClass` / `CardColor` / `LibraryType`; the `MIZUKI_BLUE_COLOR` SpireEnum names must match between `CARD_COLOR` and `LIBRARY_COLOR`. `DEBUG_MIZUKI_CHARACTER` (in the same file) toggles a stripped starting deck — leave `false` for normal play.
