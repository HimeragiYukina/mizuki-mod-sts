# Mizuki Mod - Slay the Spire

[Project Page](https://himeragiyukina.github.io/#/mods/mizuki) · [Steam Workshop](https://steamcommunity.com/sharedfiles/filedetails/?id=3764504027) · [Report an Issue](https://github.com/HimeragiYukina/mizuki-mod-sts/issues)

Character mod of Mizuki from Arknights for the card game [Slay the Spire](https://store.steampowered.com/app/646570/Slay_the_Spire/).
- Arknights official website: [[English](https://www.arknights.global/)] [[Chinese](https://ak.hypergryph.com/)]
- Wiki page of Mizuki from Arknights: [[English](https://arknights.wiki.gg/wiki/Mizuki)] [[Chinese](https://prts.wiki/w/%E6%B0%B4%E6%9C%88)]

## Installation

**Via Steam Workshop (recommended)**

1. Subscribe to the mod on the [Steam Workshop](https://steamcommunity.com/sharedfiles/filedetails/?id=3764504027), along with the required items:
   [ModTheSpire](https://steamcommunity.com/sharedfiles/filedetails/?id=1605060445) ·
   [BaseMod](https://steamcommunity.com/sharedfiles/filedetails/?id=1605833019) ·
   [StSLib](https://steamcommunity.com/sharedfiles/filedetails/?id=1609158507)
2. Launch Slay the Spire with **Play With Mods**, tick **Mizuki Mod** (BaseMod and StSLib tick automatically as dependencies), and press Play.

**Manual install**

1. Download `mizuki.jar` from this repository's **Releases** page.
2. Drop it into `SlayTheSpire/mods/` (create the folder if it doesn't exist).
3. You still need ModTheSpire, BaseMod, and StSLib (Workshop subscriptions or manual jars), then enable everything in the ModTheSpire launcher.

## Links

- Steam Workshop: [水月 - 明日方舟 / Mizuki - Arknights](https://steamcommunity.com/sharedfiles/filedetails/?id=3764504027)
- Built on the [BasicMod](https://github.com/Alchyr/BasicMod) template

## Assets
All assets are from:
- In-game and official content of Arknights;
- In-game content of Slay the Spire.

## Build & deploy

Prerequisites: JDK 8, Maven, and a local Slay the Spire installation with the Steam Workshop items **ModTheSpire** (1605060445), **BaseMod** (1605833019), and **StSLib** (1609158507) subscribed (their jars are resolved from the Steam folder, not Maven Central).

1. Point `<steam.windows>` in [pom.xml](pom.xml) at your `steamapps` folder (e.g. `F:/SteamLibrary/steamapps`). On macOS/Linux the matching profile activates automatically.
2. Build with JDK 8 (a JRE is not enough):

   ```bash
   export JAVA_HOME="C:/Program Files/Java/jdk1.8.0_251"   # adjust to your JDK 8 path
   mvn clean package
   ```

3. Packaging **is** the deploy: on success the built `target/mizuki.jar` is copied into `SlayTheSpire/mods/` automatically. Launch the game with **Play With Mods** and enable the mod in ModTheSpire.

Notes:
- Use `mvn clean package` (not plain `package`) for any jar you intend to ship — the build excludes the `cards_original/` source art from the jar, but a stale `target/classes` from an old build can keep previously copied files.
- The `validate` phase runs a JSON validator over all localization files, so malformed JSON fails the build early with a file/line pointer.
- Rebuilding while the game is running works but destabilizes the running instance — see Known non-issues below.

## Mod settings

To open the config panel in game:

1. Launch the game through ModTheSpire (**Play With Mods**).
2. From the **main menu**, click **Mods**, select **Mizuki Mod** in the list, then click the **Config** button under the mod description. (Shortcut: clicking the small Mizuki badge icon BaseMod draws on the main menu opens the same panel.)

Available settings:

- **Disable mod content for other characters** / **禁止其他角色获得本模组内容** (default: off) — when enabled, characters other than Mizuki can no longer obtain Mizuki's **cards** through any-color sources: Prismatic Shard card rewards, the Watcher's Foreign Influence, or the Diverse custom/daily modifier.
  - **Relics and potions never appear for other characters regardless of this setting** — the relics are registered into Mizuki's own relic pool and the potions are Mizuki-only by class restriction. The toggle exists purely for cards, which vanilla mechanics can otherwise pull across characters.
  - The change applies immediately (even mid-run); no restart needed. The choice is saved to `ModTheSpire/mizuki/config.properties` in your ModTheSpire preferences folder.

## Known non-issues

- **Crash in the single-card view after rebuilding while the game runs.** `mvn package` deploys by overwriting `mods/mizuki.jar` in place. A running game keeps stale zip offsets for the old jar, so the next resource it loads lazily — typically the large card frame when a card is first clicked open — comes back null and the game dies with `NullPointerException` at `SpriteBatch.switchTexture` (via BaseMod's `SingleCardViewPopup.BackgroundFix`). The jar and the mod are fine; restart the game and the same card opens normally. Rebuilding while the game is running is safe as long as you expect the running instance to become unstable until relaunch.

## Current Cards

The mod currently ships **78 cards** — 72 in the standard reward pool plus 6 special / spawn-only cards generated by other cards (and therefore never offered as rewards).

### Distribution by rarity and type

| Type      | Basic | Common | Uncommon | Rare | Special | **Mizuki total** | Typical base STS character |
|-----------|:-----:|:------:|:--------:|:----:|:-------:|:----------------:|:--------------------------:|
| Attack    |   1   |   10   |    11    |  4   |    0    |      **26**      |          ~30–35            |
| Skill     |   3   |   7    |   16     |  6   |    4    |      **36**      |          ~26–32            |
| Power     |   0   |   0    |    7     |  7   |    2    |      **16**      |           ~8–15            |
| **Total** | **4** | **17** |  **34**  |**17**|  **6**  |      **78**      |          ~73–75            |

A typical base character (Ironclad, Silent, Defect, Watcher) has roughly 20 commons, 36 uncommons and 16 rares in the reward pool, with a signature starter attack (e.g. Ironclad's 2-cost Bash). Mizuki's pool is ~17 commons, 34 uncommons and 17 rares.

### Card summaries

> Abbreviations: **NI** = Nervous Impairment (神经损伤). **[E]** = energy. Damage / Block / Magic numbers are omitted — see the source for tuning.

#### Basic (4)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| Strike | 雨伞打击 | 1 | Deal damage; apply NI. |
| Defend | 雨伞防御 | 1 | Gain Block, NI, and Hope. |
| SelfRegen | 进食 | 1 | Convert up to N Hope into that much Regen. Exhaust. |
| TraumaticHysteria | 创伤性癔症 | 1 | Gain Corruption. Exhaust. |

#### Common — Attacks (10)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| CaerulaTouch | 深蓝之触 | 0 | Deal damage; apply NI. |
| Call | 呼唤 | 1 | Deal damage; apply NI; consume 1 Hope to apply the NI again. |
| Confluence | 归流 | 1 | Deal damage; gain Hope. |
| Galaxy | “银河” | 1 | Deal damage; apply NI to ALL enemies. |
| LightTouch | 轻触 | 0 | Deal damage; apply 1 NI; draw 1 card. |
| SurgingWaves | 波涛迭起 | 1 | Deal damage to a random enemy N times; each hit applies 1 NI. |
| Sympathy | 交感 | 1 | Deal damage; +N damage per NI on the target. |
| TentacleStrike | 触手打击 | 1 | Deal damage; apply NI. |
| UmbrellaTip | 雨伞尖 | 1 | Consume 1 Hope to boost damage; deal damage. |
| WaterWave | 水斩波 | 1 | Deal damage; gain Regen. |

#### Common — Skills (7)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| Crystallize | 结晶 | 1 | Gain Block and Regen; consume 1 Hope for 2 extra Regen. |
| DimmedLighthouse | 晦暗灯塔 | 0 | Gain Hope and NI. |
| EnergyDrink | 能量饮料 | 0 | Gain [E]; gain Hope; take NI. Exhaust. |
| Invitation | 邀约 | 1 | Apply NI to enemy; gain Block. |
| Light | 光芒 | 0 | Draw cards; lose NI. |
| OnFire | 温暖的火 | 0 | Lose NI. |
| WayOfEvolution | 进化之路 | 1 | Choose your evolution path. Exhaust. |

#### Uncommon — Attacks (11)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| Crystal | 晶体 | 1 | Deal damage equal to your current Block; gain 1 NI. |
| CrystalLife | 晶体生命 | 1 | Deal damage; if you have Regen, apply NI. |
| DariosLantern | 达里奥的提灯 | 1 | Deal damage; lose NI. Consume 1 Hope to add a LingeringGlimmer to the draw pile. |
| FleshMutation | 血肉畸变 | 1 | Deal damage; each play, this card's damage grows this combat. |
| ManInTheMirror | 镜中人 | 1 | Deal damage 2 times; if the target has NI, attack 1 additional time; consume 1 Hope for +1 hit. |
| Noise | 噪声 | X | Deal damage and 1 NI to ALL enemies X times. |
| RejoinTheSwarm | 重返大群 | 1 | Deal damage to ALL enemies; gain 2 NI per enemy hit. |
| Mist | 白雾 | 1 | AoE: deal damage and apply NI to all enemies. |
| PrisonersDilemma | 囚徒困境 | 2 | Deal damage and apply Entangled to target + a random enemy. |
| StrandingSwords | 搅动潮汐之剑 | 1 | AoE damage; draw cards; discard cards. |
| Storm | 风暴 | 2 | AoE: deal damage and apply NI to all enemies; consume 1 Hope for +1 NI. |

#### Uncommon — Skills (16)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| Awaken | 唤醒 | 1 | Gain Awakening. Exhaust. |
| Bartending | 调酒 | 1 | Gain a Mizuki-exclusive potion. Exhaust. |
| BuyNowPrintNow | 现买现印 | 1 | Double your Hope. Exhaust. |
| CaerulorumSemina | 深蓝之籽 | 1 | Apply Counter-empathy to all enemies. Exhaust. |
| CRT | 老式显像器 | 1 | Replay the last card played this turn. Ethereal. Exhaust. |
| DoubleRegen | 断肢再生 | 1 | Double your Regen (or gain Regen if none). Exhaust. |
| Dream | 梦境 | 0 | Gain NI and Block; consume 1 Hope for 5 extra Block. Exhaust. |
| EntreatyOfTheHerald | 使者之约 | 2 | Apply Slow to all enemies. Exhaust. |
| FastRegen | 触手烧烤 | 1 | Gain Regen. Exhaust. |
| GlowingJellyfish | 发光水母 | 1 | This turn, each card played applies NI to all enemies. Exhaust. |
| Homeward | 归乡 | 0 | Lose NI; draw cards at start of next turn. |
| LotteryTicket | 奖券 | 2 | Random: deal damage to a random enemy / draw cards / gain Block. Exhaust (upgrade removes it). |
| OriginiumSlugCraftBeer | 源石虫精酿啤酒 | 1 | Draw cards; gain Strength. Exhaust. |
| Reunion | 再会 | 1 | Draw cards; gain [E]; gain NI. |
| Ripple | 波纹 | 1 | Gain Block; lose all your NI and gain that much Block. |
| SafeHouse | 安全屋 | 0 | Gain Hope; heal HP. Exhaust. |

#### Uncommon — Powers (7)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| EndlessLife | 未尽的生命 | 1 | Whenever you gain Regen, gain 1 Hope. |
| FocusDisorder | 专注失调 | 1 | Each turn, automatically play the first Skill drawn. |
| Intoxication | 迷醉 | 2 | Whenever you take NI, draw cards. Ethereal. |
| Lighthouse | 灯塔 | 2 | At the start of each turn, lose NI. Ethereal. |
| PulseOfTheOcean | 海洋的脉搏 | 1 | Gain NI; gain [E] at the start of each turn. |
| ReturnToNest | 归巢 | 1 | At the end of your turn, apply NI to ALL enemies. |
| TranquilEra | 静谧时代 | 1 | At the start of each turn, gain Hope. |

#### Rare — Attacks (4)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| CognitiveFilter | 认知滤镜 | 2 | Deal damage; +2 damage per NI you have. Exhaust. |
| LingeringGlimmer | 残存微光 | 2 | Deal damage to all enemies N times. Exhaust. |
| MoonInTheWater | 镜花水月 | 3 | Stun target; deal damage to a random enemy N times; gain 6 NI. |
| Resistance | 抗争 | 2 | Deal damage; consume all Hope and deal extra damage scaling with consumed Hope. Exhaust. |

#### Rare — Skills (6)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| Heritage | 黄金的遗产 | 1 | Gain Hope and gold. Exhaust. |
| Memories | 回忆 | 1 | Gain Regen; lose NI. Exhaust. |
| ProfoundSilence | 大静谧 | 3 | Apply NI to all enemies. Exhaust. |
| Reflection | 倒影 | 0 | Convert all your NI into the same amount of Regen. Exhaust. |
| SettingSun | 残阳 | 1 | Remove all your NI; heal 1 HP per stack removed. Exhaust. |
| UrsusRoar | 乌萨斯的怒号 | 2 | For the next N turns, all enemies temporarily lose Strength and Dexterity. Exhaust. |

#### Rare — Powers (7)

| Card | 中文 | Cost | Effect |
|------|------|:----:|--------|
| Ascension | 飞升 | 1 | Gain Corruption. |
| Exaltation | 升格 | 2 | At the start of each turn, gain Strength and 3 NI. |
| CaerulaRitual | 深蓝仪式 | 1 | Innate. All enemies gain Strength; on victory, gain max HP. Ethereal. |
| ChildhoodsEnd | 童年的终结 | 1 | Halve all damage taken. |
| MegaEvolution | 超进化 | 3 | Gaining NI also grants [E]. |
| PriceOfPeace | 息潮的代价 | 1 | Each card played applies 1 NI to all enemies; lose [E] at turn start. Ethereal. |
| Sublimation | 升华 | 1 | Gain Strength, Dexterity, Regen, and Layered Armor. |

#### Special / spawn-only (6)

> Not in the reward pool — generated by other cards.

| Card | 中文 | Type | Cost | Effect | Spawned by |
|------|------|------|:----:|--------|------------|
| Hesitation | 犹疑 | Skill | 1 | Gain Regen; shuffle a Vigil into the draw pile. Exhaust. | (starter / events) |
| Vigil | 观望 | Skill | 1 | Gain Regen; shuffle a Determination into the draw pile. Exhaust. | Hesitation |
| Determination | 决心 | Power | 1 | At turn start, gain Regen. At turn end, lose 1 Hope and all Block. | Vigil |
| OriginiumsI | 源石I | Skill | 1 | Lose HP; gain Strength; shuffle an OriginiumsII into the draw pile. Exhaust. | (events) |
| OriginiumsII | 源石II | Skill | 1 | Lose HP; gain Strength; shuffle an OriginiumsIII into the draw pile. Exhaust. | OriginiumsI |
| OriginiumsIII | 源石III | Power | 1 | Double all damage dealt; lose HP at turn end. | OriginiumsII |

## Current Relics

The mod ships **9 relics**, registered into Mizuki's own relic pool (they never appear for other characters). Numbers below are base values (before Sacred Bark / other modifiers).

| Relic | 中文 | Tier | Effect |
|-------|------|------|--------|
| CaerulaArborRelic | 深蓝之树 | Starter | Mizuki's starting relic. After each combat, if you took no HP loss, gain 3 Max HP. On pickup, obtain a Nervous Impairment Reagent. |
| VitalCells | 生机细胞 | Common | At the start of each combat, gain 1 Regen. |
| GildedBoneDice | 镀金骰子 | Common | At the start of each combat, randomly trigger one: deal 5 damage to a random enemy, gain 5 Block, or gain 1 Hope. |
| GreatSuccess | 大成功 | Uncommon | At the start of each combat, gain 2 Hope. |
| Marionette | 提线木偶 | Uncommon | Whenever an enemy's Nervous Impairment detonates, it loses 7 additional HP. |
| Bloom | “绽放” | Rare | The first time you lose HP each turn, gain 1 Hope. |
| FamiliarEmblem | 似曾相识的徽记 | Rare | At the start of each turn, apply 1 Nervous Impairment to a random enemy. |
| FirstAidKitRelic | 战地急救箱 | Shop | Whenever you heal HP, heal 2 more. |
| CaerulaHeart | 深蓝之心 | Boss | Gain 1 additional [E] at the start of each turn. At the start of each combat, take 4 Nervous Impairment (self). |

## Current Potions

The mod ships **5 potions**, all Mizuki-only (`playerClass` restricted) and combat-gated unless noted. Potency doubles with Sacred Bark.

| Potion | 中文 | Rarity | Effect |
|--------|------|--------|--------|
| NervousImpairmentPotion | 神经损伤试剂 | Common | Thrown: apply 5 Nervous Impairment to the target enemy. |
| HopePotion | 希望试剂 | Common | Gain 6 Hope. |
| RegenPotion | 生机试剂 | Common | Gain 4 Regen and 2 Hope (both scale with Sacred Bark). |
| DeepBlueTidePotion | 深蓝之潮 | Uncommon | Apply 5 Nervous Impairment to ALL enemies. |
| FirstAidKitPotion | 急救药箱 | Rare | Out of combat: increase your Max HP by 5%. |
