# Changelog

Current release notes are provided in English for publication. Older entries
retain their original language.

## [1.15.1] - 2026-11-22

- Keep /church create as a direct shortcut, open management with /church and group other legacy actions under /church advanced.
- Simplify daily navigation; move founder controls into owner-only management, retain confirmed member departure and inventory donation access.
- Add session-token-bound management requests and explicit church dissolution confirmation. Require empty physical stores, formula stock and treasury plus completed expeditions before deletion. Transfer treasury coins only up to available inventory space.
- Release members/cancel invitations and contracts, clear church faith, dismiss registered servants without drops and clean unloaded/offline state on load/login. Preserve permanent personal anchors and unbound physical altar blocks.
- Persist distinct church identities for villager affiliation across dissolution/recreation, with migration for existing churches.
- Add dissolution blockers, member/invitation cleanup, idempotence and management codec/server-loading checks. Protocol 28; in-game UI/multiplayer validation pending.
## [1.15.0] - 2026-11-21

- Replace free-choice allied recruitment with four persistent shared candidates, eligible learned pathways/ranks, Sequence-based prices and level-based recruitment caps (8/7/6/5/4).
- Rotate by simulation time, level or formula discovery; preserve hired removals through refresh/restart. Validate candidate tokens, vacancies, expiry, knowledge, funds and safe spawn before charging. Keep principal recruitment and advancement requirements.
- Add inventory/hotbar pickers and bounded bulk transfers for donations and formula deposits; expose storage inventory selection at small GUI scales too. Disable unrelated items and exclude armor/offhand. Bulk donations exclude characteristics; potions remain stored.
- Search the approver inventory for the exact advancement characteristic when the vault has none. Preserve formula, approval and church-level checks.
- Extend recruitment persistence/price/eligibility/replay and snapshot codec tests. Protocol 27; in-game visual/multiplayer validation pending.
## [1.14.8] - 2026-11-21

- Scale expedition prices by NPC Sequence (base 4 yields 4/6/8/12/16/24/40/64 Pounds for Sequences 9 through 2), with matching client confirmation and authoritative server payment.
- Add shared per-ingredient-rank failure checks: Sequences 4/3/2/1 miss at 35/50/65/80 percent. Persist pre-rolled rewards, allow empty returns, retain dispatch costs and existing item caps.
- Compact the Expedition Journal into multiple single-line returns per page with full-detail hover, wheel navigation and explicit empty-result text. Preserve history data.
- Add price, probability, empty-history and compact-layout checks. Protocol remains 26; in-game UI verification pending.
## [1.14.7] - 2026-11-21

- Scale expedition quantities by the actual native ingredient Sequence: 9-8 yield 3-6; 7-6 yield 2-4; 5 yields 1-2; 4-1 yield one.
- Cap repeated items across the whole expedition at four for 7-6, two for 5 and one for 4-1, preventing duplicate rolls from multiplying rare ingredients. Preserve existing chance weights, pre-rolled pending jobs and stored/history rewards.
- Update dispatch description and add rank/cross-roll-cap checks. Protocol remains 26.
## [1.14.6] - 2026-11-21

- Replace church overview, mission-board and formula-library chat listings with direct GUI shortcuts, including requested library pathway pages and Growth navigation.
- Replace church invitation chat links with explicit Accept/Decline dialogs. Reuse authoritative faith token/audience/expiry checks, guarded serverbound replies, and notice feedback.
- Add bounded section/invitation codecs and dedicated-server registration checks. Protocol 26; in-game navigation and multiplayer invitation validation remain pending.
## [1.14.5] - 2026-11-21

- Raise the default permanent executor reward to 50 anchors per delivered church quest. Preserve personal cooldown, daily limits and independent divine faith.
- Update example config and remaining-development roadmap. Existing server configs retain their explicit reward; set player_faith_per_mission to 50 when upgrading from a configured value of 10.
## [1.14.4] - 2026-11-21

- Pay executor church quest rewards into permanent normal anchors (default 10), without the temporary 200-point cap or expiry. Keep temporary divine faith separate.
- Convert still-valid legacy personal credits once at login; new pending personal awards do not expire and cannot be claimed twice. Preserve cooldowns and daily restrictions.
- Update native reward descriptions/config comments and add permanent-credit, uncapped accumulation, legacy migration and replay checks. Protocol remains 25; in-game verification pending.
## [1.14.3] - 2026-11-21

- Route ordinary church feedback to a transient panel notice or action bar instead of chat. Keep clickable command links functional and expedition records persistent in the journal.
- Route native acceptance/completion/discard messages only for registered church quests; unrelated LOTMCraft quests retain their original chat behavior.
- Bound notice text to 1024 characters and suppress unchanged repeated feedback. Extend dedicated-server packet-handler checks. Protocol 25; in-game notice rendering remains unverified.
## [1.14.2] - 2026-11-21

- Store donated native potions for future use instead of consuming them for church expansion. Add persistent independent potion stock and a third chest-grid category with existing Sequence tabs, bulk deposits and authorized native-stack withdrawals.
- Simplify permanent overview, NPC and mission text; retain contextual reward/item details in dialogs and tooltips.
- Replace new stone/iron expansion donations with treasury funding (16 Pounds per current level), retaining missions and Beyonder supplies. Honor legacy project materials as a one-time funding discount; consume only outstanding funds at divine approval.
- Separate generated Villager, registered Beyonder NPC and player counts in church/growth views, including principal servants and allied NPCs.
- Update protocol to 24. Add potion isolation/withdrawal and expansion-funding checks. In-game visual validation remains pending.
## [1.14.1] - 2026-11-21

- Show existing native LOTMCraft quests in the altar instead of misleadingly displaying no active mission; support explicit confirmed discard and report the exact acceptance restriction.
- Reuse altar/registered-NPC proximity validation for church quests and route changed progress through native QuestManager. Keep server-authorized turn-in, exact item consumption and replay protection.
- Simplify native quest objective/reward text; add separate, capped temporary faith for executors and persistent per-player cooldown across mission templates (defaults: 10 anchors, 300 seconds).
- Group player missions and NPC expeditions under Missions; route NPC management directly to one Missionary/Ally roster and compact player membership rows.
- Accept native Beyonder potions as expansion donations; add persistent Pound/Soli treasury using the native nine-Soli exchange. Authorized recruitment/expeditions spend treasury first, with no fractional currency loss.
- Add configurable unique passive-reserve shares for bishops/pontiffs (defaults 10%/20%), revoked by loss of membership or rank.
- Gate NPC advancement by church level: Sequence 5/4/3/3/2 at levels 1-5. Retain stronger existing NPCs and support angel expeditions and saved progression.
- Separate automatic polling and user-action throttles so a refresh cannot swallow a click, while retaining the connection budget and shared mutation cooldown.
- Update protocol to 23. In-game visual and multiplayer validation remain pending.
## [1.14.0] - 2026-11-21

- Add a chest-style virtual storage grid for both characteristic Vault and ingredient depot, with item icons, enlarged stock counts, Sequence 9-1 tabs, All view, pagination and inventory preview on taller GUIs.
- Add bulk deposits for the selected Sequence or all eligible Sequences from main inventory/hotbar, preserving armor/offhand, wrong types and items that do not fit.
- Add per-slot deposits and left/native-stack or right/single-unit withdrawals; merge into compatible inventory stacks and require church leadership for withdrawals.
- Reuse existing counted storage and UUID/component variants without migration. Keep independent storage caps, native withdrawal stack limits and server-side altar/membership/distance checks.
- Add batch conservation, kind/Sequence isolation, partial-capacity, replay, variant, packet and GUI-bound tests; extend dedicated-server network registration checks.
- Audit addon packet flow: gate the three serverbound channels on the network thread before main-thread enqueue (burst eight, refill eight/sec, max two queued), retain world/inventory work on the main thread and skip disconnected sessions.
- Close follower-removal rate-limit bypass, throttle direct GUI/book/command responses, suppress unchanged storage/affiliation snapshots and remove the unused ingredient catalog from periodic expedition responses.
- Preserve explicit storage-kind transitions despite duplicate suppression and ignore stale responses from previously selected kinds. Add synthetic burst/queue/state/maximum-size tests.
- Update version to 1.14.0 and protocol to 22. In-game storage interaction and visual validation remain pending.

## [1.13.0] - 2026-11-21

- Add 22 church pathway missions, one per pathway, retaining ten common quests. Offer the church's divine pathway mission first to all its faithful, with server-side eligibility, original-altar delivery and existing native quest limits.
- Persist the last validated divine pathway for offline mission boards. Keep accepted contracts tied to their original church.
- Add registered principal/allied Beyonder servants as Sequence-scaled anchor sources (10/15/25/35/50/100 at Sequences 9-4), with independent church_servants configuration.
- Require a living eligible divinity, active loaded altar and an actual living uncontrolled NPC within its area. Departed expedition snapshots, unloaded NPCs and controlled bodies grant no church servant value; preserve native body deduplication.
- Validate passive altar clocks and population persistence; adjust faithful arrival placement to prefer the altar floor instead of surface heightmaps that selected indoor church roofs.
- Add pathway authorization, localized objectives, servant eligibility/deduplication and growth clock checks. Native gameplay remains subject to in-game validation.
- Update addon version to 1.13.0 and network protocol to 21; use matching client/server versions.

## [1.12.0] - 2026-11-17

- Add a LOTM Anchors creative inventory tab containing the Church Altar and Expedition Journal, with localized title and altar icon.
- Give the Expedition Journal a unique 3D book model with a blue cover, leather spine, gold compass and emerald inset, using existing Minecraft textures.
- Replace its shapeless recipe with a shaped recipe using feather/compass/ink, leather/book/leather, paper/gold nugget/paper.
- Record the altar model/texture and recipe revision in docs/ROADMAP.md, preserving its current accepted appearance for now.
- Update version to 1.12.0. Network protocol remains 20; no payload changes.

## [1.11.0] - 2026-11-17

- Fix expedition ingredient matching for comma-separated native pathway lists, including Justiciar Gold/Red Wine. Also accept native recipe membership for shared potion ingredients.
- Increase new reward rolls from 1-3 to 3-6 units (9-18 total with three default rolls), preserving existing pre-rolled missions and enlarging pending-reward bounds.
- Add a craftable Expedition Journal (book + feather + ink sac) and a GUI Journal button. Portable access is read-only and limited to the reader's church.
- Persist the last 20 completed expeditions with NPC, pathway, Sequence, completion tick and aggregated loot. Record full rewards before storage transfers; deduplicate returns and notify online members.
- Add regression checks against actual native comma-separated registrations, quantity range, journal persistence, limits, deduplication, codecs and dedicated-server handlers.
- Update version to 1.11.0 and protocol to 20. In-game book crafting, reading and Justiciar departure require validation.

## [1.10.0] - 2026-11-16

- Fix church NPC advancement by applying the next native Sequence directly after formula/characteristic/approval validation, without the broken player animation pipeline. Recover legacy interrupted floating NPCs. Applies to the principal servant and allied NPCs.
- Replace local ground-item gathering with timed expeditions. Preserve the exact absent entity, pre-roll pathway ingredient rewards at departure, and restore the same UUID once with pending storage rewards retained.
- Add 5-minute expeditions costing 4 Pounds by default, three rolls of 1-3 ingredient units and 75% same/15% weaker/10% stronger Sequence distribution. NPCs earn 10 service contribution on return. All costs/durations/limits are configurable.
- Recruit native allied Beyonders from learned Sequence 9 pathways, 2 allies per church level by default, with bounded passive wandering. The principal servant retains the divine leader pathway.
- Add Roster/Ingredients/Recruit screens; retain ingredient chapters from Sequence 9 to 1. Church NPC interaction now opens the GUI directly, without the chat mission board.
- Replace the displayed Patron label with Subsidiary God for Sequences 2/1, King of Angels for Sequence 1 with an extra absorbed Sequence 1 characteristic OR native Uniqueness, and True Deity for Sequence 0. Preserve the last validated title offline.
- Add reward/persistence/title/GUI routing checks and dedicated-server registration coverage. Full in-game entity return, wandering and direct advancement verification remains pending.
- Update version to 1.10.0 and protocol to 19; install matching client/server versions.

## [1.9.0] - 2026-11-16

- Add the first church NPC work order: gather up to 16 existing dropped native potion ingredients within the altar region and return to the station.
- Add Gathering from the altar NPC tab, with ingredient encyclopedia-style Sequence 9-1 chapters, alphabetical ingredients, main/supplementary labels, stock and live progress.
- Restrict collection to ingredients at the registered NPC's Sequence or weaker, leadership authority and one active order. Suspend work while unloaded, without the altar or when storage is full; block advancement during an order/return.
- Add a separate persistent ingredient depot with 256 units per church level by default, component-preserving grouping, member deposits and leadership withdrawals.
- Transfer actual item counts only, honor pickup delays/reservations, use bounded native pathfinding searches and suppress autonomous combat while working. No generated materials or repeatable collection rewards.
- Add tests for gathering ranks, conservation, cancellation, order persistence, codecs and dedicated-server registration. In-game pathfinding and storage validation remain pending.
- Update version to 1.9.0 and protocol to 18; install matching client/server versions.

## [1.8.0] - 2026-11-16

- Add a persistent characteristic Vault to the altar, with shared capacity of 64 units per church level (64-320 by default).
- Group identical ItemStacks beyond native inventory stack limits while retaining component variants, names and original item data. Withdraw single units into a free inventory slot.
- Allow members to deposit held native characteristics (Sequences 9-1); restrict withdrawals to church leadership and validate altar ownership, membership and distance server-side.
- Use Vault stock first for approved NPC advancement, with main-hand fallback and restoration on rejected/cancelled attempts.
- Preserve saved stock when the altar is broken or configured capacity is lowered. Add bounded stock/variant codecs and conservation tests. Full ItemStack persistence remains subject to in-game validation.
- Update version to 1.8.0 and protocol to 17; use matching client/server versions.

## [1.7.0] - 2026-11-16

- Raise passive church reserve to 5,000 per level (25,000 at level five), additive with previously earned normal anchors and other eligible sources. Generate 50 per level per loaded 30-second interval. New config keys apply the rebalance to existing installations without filling saved reserves.
- Require only the known exact formula, next-Sequence characteristic and authorized approval for NPC advancement. Consume one characteristic after native acceptance; retain service contribution and remove church-level gates.
- Extend affiliation reads to Decryption, Eye of Order, Eye of Death, Spirit Vision, Discernment, Weakness Detection, Luck Perception and Dimension Sight, following native authorized targets. Use a shared HUD for information abilities.
- Update network protocol to 16; install matching client and server versions. In-game validation remains pending.

## [1.6.0] - 2026-11-16

- Add loaded-time, capped passive altar faith and church levels 1-5 with increasing reserve/population limits. Preserve reserves when altars unload or are replaced; never grant offline catch-up or permanent normal anchors.
- Add periodic arrivals of normal adult affiliated Villagers, with native trades/jobs and a church hover name. Track generated UUIDs across unloading to prevent unbounded arrivals; deaths restart the arrival interval.
- Add material expansion projects, native Beyonder ingredient donations, cumulative mission requirements and patron-only level approval. Add Growth controls to the altar menu.
- Add Missionary service contribution, pending advancement requests, rank/Sequence approval, exact formula/potion requirements and progression 9 through 4. Execute through native potion advancement, preserving native failure risk. Synchronize native NPC backing fields at save so advances survive reload.
- Add native Spectating affiliation display, supplied only after an authorized native target update. Client overlay is isolated from dedicated-server loading.
- Add growth, persistence, expansion and NPC approval regression tests. Population, perception and full native NPC advancement remain pending in-game validation.
- Update addon version to 1.6.0 and network protocol to 15; update clients and servers together.

## [1.5.0] - 2026-11-16

- Expand native church quests from three to ten templates: add specialized Zombie, Skeleton and Spider hunts, plus Gunpowder, Glowstone Dust, Paper and Wheat deliveries.
- Pay 3-5 native Pounds per mission instead of emeralds. Refresh previously locked church rewards at validated completion so existing active missions also pay Pounds. Native bonus-map behavior remains unchanged.
- Generalize collection counting/consumption to each mission's actual item and filter specialized kills by exact entity type.
- Update altar pagination, reward descriptions and disabled-template packet bounds for the expanded catalog. Keep the default daily limit at three, with configurable range 0-100.
- Add target, ingredient, native currency and ten-template packet regression checks. New mission gameplay still needs in-game validation.
- Update addon version to 1.5.0 and network protocol to 14; update clients and servers together.

## [1.4.2] - 2026-11-16

- Show up to three formulas at once in each pathway page. Compact library rows on smaller GUI layouts while retaining Sequence, stock and both actions.
- Remove the Showing index range from the library header; keep only pathway and total formula count.
- Preserve pathway grouping, Sequence 9-to-1 ordering and scrolling. Network protocol remains 13.

## [1.4.1] - 2026-11-16

- Group the formula library into one alphabetical page per pathway, in both the altar screen and chat command. List Sequences 9 through 1 together; scroll within the selected pathway instead of creating a page for every formula.
- Preserve the selected pathway when new formulas reorder the library; show pathway/formula counts and improve small-GUI row capacity.
- Reject Sequence 0 formulas at deposit, persisted-data loading, packet decoding and command input. Potion formula knowledge is limited to Sequences 9 through 1.
- Add the reported Fool 9/8/7 plus Error 9 persistence and snapshot scenario, and pagination/layout regression checks. The reported images showed 1/3 then 1/4 pages; grouping avoids the appearance of overwriting entries.
- Network protocol remains 13. Existing valid formula knowledge and stock are preserved.

## [1.4.0] - 2026-11-16

- Add an altar interaction screen with Church, Missions, Library and Clergy tabs, pagination, refresh, confirmations and existing native quest/recipe dialogs.
- Revalidate church identity, exact active altar, distance and role permissions on every server action. Preserve dedicated-server loading isolation for the new client screen.
- Change Missionary recruitment payment from emeralds to native LOTMCraft One Pound items. Default price is 16 Pounds; configure missionary_pound_cost. The previous emerald setting is no longer used. Mission rewards are unchanged.
- Add packet round-trip, altar authorization, layout and native-currency regression checks. In-game visual and payment validation remain pending.
- Update addon version to 1.4.0 and network protocol to 13; update clients and servers together.

## [1.3.1] - 2026-11-16

- Fix formula library integration with the native Brewing Cauldron, which requires a physical formula in its recipe slot.
- Store physical formula copy counts separately from permanent knowledge. Repeated deposits add stock; leader-only withdrawals return one native formula without erasing knowledge or generating unlimited copies.
- Recover the single formula copy consumed per known entry by version 1.3.0. Persist explicit zero stock so withdrawn legacy copies never reappear on reload.
- Reject empty-stock, unknown-formula, unauthorized and inventory-full withdrawals before changing stock. Log deposits/withdrawals in church history.
- Add stock conservation, duplicate deposits, empty vault and one-time migration regression checks. Brewing with a withdrawn formula still needs in-game validation.
- Network protocol updated to 12; clients and servers must update together.

## [1.3.0] - 2026-11-16

- Add a persistent church formula library keyed by exact native potion pathway and Sequence. Recognize server-held LOTMCraft formula items through the native catalog, not display names or client metadata.
- Add main-hand formula deposits at the active church altar, available to confirmed members and solo founders. Consume one copy for new knowledge; duplicates consume nothing. Deposits grant no anchors or contribution.
- Add paginated library listings and read-only ingredient viewing through the native LOTMCraft recipe menu. Preserve knowledge across restart, donor departure and altar removal.
- Require the patron pathway's Sequence 9 formula before recruiting a new principal Missionary, before charging emeralds. Preserve existing NPCs without granting free formula knowledge.
- Add exact-Sequence, church-isolation, persistence, malformed-data and legacy-world regression checks. In-game deposit, native recipe menu and recruitment validation remain pending.
- NPC contribution-based advancement, approvals, auxiliary clergy and pathway services remain future stages.
- Update addon version to 1.3.0 and network compatibility to protocol 11; update clients and servers together.

## [1.2.1] - 2026-11-13

- Spawn Missionaries two blocks to the left of a player facing the altar front, respecting all four altar orientations. Face the same direction as the altar.
- Reject blocked left-side stations instead of silently choosing another side. Add leader-only /church missions reposition for an already loaded, registered Missionary without recruitment cost or duplication.
- Add four orientation regression checks. Record user confirmation that NPC creation and mission board interaction work in game; mission delivery and restart validation remain pending.
- Network protocol remains 10.

## [1.2.0] - 2026-11-13

- Integrate three church mission templates with the native LOTMCraft QuestRegistry, acceptance screen, active-quest tracking, discard flow and item rewards. Support founders in solo worlds as well as faithful players.
- Add altar mission boards, explicit validated delivery, consumed collection ingredients, monster-only hunting and altar-local threat removal. No terrain purification is implied.
- Add persistent personal contribution and temporary capped patron faith, including offline patron credits. Prevent replay rewards and enforce server-owned membership, source proximity, cooldowns and daily limits at native acceptance/completion entry points.
- Add one recruitable, persistent native Sequence 9 Missionary per church, using the patron pathway, with mission interaction and no drops/trades. Higher NPC ranks/progression remain future work.
- Add player bishop administration and persistent per-church template toggles. Arbitrary leader-authored objectives/rewards remain future work.
- Add native-registration, contract, persistence, cooldown, expiry and replay regression checks. Full native-screen/gameplay/multiplayer validation remains pending.
- Update addon version to 1.2.0 and network compatibility to protocol 10; update clients and servers together.

## [1.1.2] - 2026-11-13

- Replace the placeholder cube with a directional ritual altar model: stepped dark stone pedestal, gold trim, red runner, open book and two candles. Reuse vanilla textures for resource-pack compatibility; this is an original design inspired by the setting, not a deity-specific canonical asset.
- Add a shaped collision outline, modest candle lighting and inventory display transforms. Keep the existing altar ID, recipe and church links. Existing altars default to facing north.
- Record author-confirmed in-game checks: Villager affiliation/contribution, altar removal/replacement, second-altar rejection and duplicate-contribution prevention. Restart and multiplayer validation remain pending; the new visual model also needs in-game review.
- Network protocol remains 9.

## [1.1.1] - 2026-11-13

- Display patron player names in church summaries and altar interactions; retain the last known name for offline patrons and refresh from server profiles.
- Unlock the altar recipe in the recipe book when obtaining stone bricks. The recipe still requires stone bricks, not clay bricks or cobblestone.
- Network protocol remains 9. Existing churches and affiliations are preserved.

## [1.1.0] - 2026-11-13

- Add persistent player-founded churches for Sequence 2, 1 and 0, with unique names and one altar per church.
- Add craftable Church Altars with configurable spherical influence areas and gradual adult Villager affiliation based on loaded simulation time.
- Preserve affiliations when Villagers leave, unload, or the altar is destroyed. Only living, loaded adult faithful in an active area contribute, with configurable values and a per-church contribution cap.
- Reuse consent-based player faith bonds for membership; add patron-assigned pontiff/cleric roles, invitations, removal and voluntary departure commands.
- Show Villager contributions in the existing NPC sources tab, without duplicating native controlled entities. Include contributions in stability, advancement and sanity calculations.
- Add persistence, founding, permission and recruitment-time regression checks. In-game altar placement, Villager gameplay and multiplayer validation remain pending.
- Bump addon version to 1.1.0 and network compatibility to protocol 9; clients and servers must update together for the new block registry.

## [1.0.3] - 2026-11-08

- Restrict unique-source contributions to the controller current dimension, including Team members, NPCs, avatars, marionettes and Personas. Persistent faith bonds remain dimension-independent.
- Replace repeated world scans per player with a shared per-dimension, per-tick owner index. Continue validating native control, life and contribution values on every query.
- Invalidate candidate indexes on entity/player lifecycle events and clear them at shutdown. Manual panels and advancement checks force a fresh membership scan.
- Remove a duplicate follower Sequence refresh pass and add scan-count, scope-isolation, ownership-change and cache-lifecycle regression checks.
- No additional chunk-loading requests or network protocol changes.

- Fixed dedicated-server startup failure caused by resolving client GUI classes during packet registration.
- Deferred client handler resolution for the overview, Sources and History packets until client-side packet handling.
- Added a regression check that blocks client classes while constructing packet handlers.
- Corrected internal mod metadata and the generated JAR version to 1.0.3.
- Network protocol remains 8; no world-data format changes.

## [1.0.2] - 2026-11-06

- Recognize verified native source ownership across pathways, including borrowed abilities and Visionary roles, without unlocking blocked native abilities.
- Keep Red Priest Team leadership requirements; allow valid controlled NPC sources on other pathways.
- Prevent one entity body from contributing through multiple categories, with priority for marionette control.
- Show extra tabs only for existing sources and use two rows for more than three categories.
- Exclude dead sources and invalid owners from contribution; share the same collection between overview, panel and stability calculation.
- Update network protocol to 8; client and server must use the same addon build.
- Add regression checks for cross-pathway snapshots, codecs, body priority and dynamic tab layouts.

## [1.0.0] - 2026-11-05

Updated for **LOTMCraft 1.13.3**, **Minecraft 1.21.1** and **NeoForge 21.1.217+**.

### Faith and anchor sources

- Integrated native honorific-name prayers with follower invitations. The praying player must accept before the bond contributes anchors.
- Follower contributions now scale with their own Sequence. Bonds and last known Sequences persist while followers are offline.
- Added native sources: Red Priest Team members and subordinate NPCs, Error avatars, Fool marionettes and Visionary virtual personas.
- Improved ownership checks, Team validation and duplicate prevention.
- Preserved valid Red Priest NPC contributions after death-related regression to Sequence 4.

### Interface and history

- Added a Sources panel with pathway-specific tabs, Sequence ordering, contribution values and detailed tooltips.
- Added follower removal with confirmation and a separate History screen for the latest 32 events.
- Added next-Sequence requirements, missing anchors and additional advancement risk to the overview.
- Fixed blurred text, improved layouts across GUI scales and corrected Back to sources navigation.
- Removed the fictional-data preview. All addon interface text is in English.

### Optional sanity integration

- Added gradual pressure on native sanity when players in Sequences 3–0 lack anchors.
- Pressure scales with the anchor deficit and Sequence, with configurable grace periods and warnings.
- Added a preview of the next Sequence's sanity ceiling using current sources and the current native maximum.
- Disabled by default. Enable `[anchor_sanity] enabled = true` in the world's server configuration to use it.

### Configuration and fixes

- Reorganized the server TOML with clearer sections and English explanations.
- Corrected optional offline decay to respect the configured rate and elapsed time.
- Added automated regression checks for faith, persistence, history, source validation, networking, layouts, configuration and sanity.

### Installation notes

- Install the same addon version on the client and server, together with LOTMCraft 1.13.3 and its required dependencies.
- The complete LOTMCraft mod is required; it is not bundled with this addon.
- Existing configuration values are preserved. New options are added when the updated mod loads.
- The full prayer/invitation/consent flow between players and borrowed-ability gameplay combinations still require in-game validation.

## [0.1.4] - 2026-10-07

### Adicionado

- Adicionado o cálculo de Âncoras únicas geradas por Avatares do Error pertencentes ao jogador.
- Adicionado o agrupamento de Avatares do Error por Sequence, abrangendo as Sequences 1, 2, 3 e 4.
- Adicionadas configurações para definir a quantidade de Âncoras únicas concedidas por Avatar do Error de cada Sequence.
- Adicionado o comando `/anchors debug avatars`, disponível para operadores, para consultar a quantidade de Avatares do Error e o total de Âncoras únicas calculadas.
- Adicionada uma interface gráfica de informações para consultar as Âncoras de um jogador.
- A interface exibe o pathway, Sequence, nome da Sequence, quantidade atual de Âncoras, requisitos para o próximo avanço, Âncoras faltantes, risco adicional, Âncoras obtidas ao longo da vida e informações de Âncoras únicas.
- Adicionado o comando `/anchors info` para abrir a interface do próprio jogador.
- Adicionada a opção `/anchors info <player>` para consultar a interface de outro jogador, disponível para operadores.
- O comando `/anchors` agora abre diretamente a interface gráfica em vez de exibir as informações apenas no chat.
- Adicionada comunicação cliente-servidor por payload de rede para transmitir os dados da interface.
- Adicionado o registro do canal de rede `lotm_anchors:open_anchor_info` com protocolo `1`.
- Atualizada a interface gráfica para exibir Âncoras únicas por grupo e por Sequence.
- Adicionado o valor total de estabilidade, combinando Âncoras normais e Âncoras únicas.
- Adicionada formatação de números com separadores de milhares para facilitar a leitura na interface.
- Ajustado o layout da interface para utilizar duas colunas e acomodar as informações adicionais.

### Commits

- [`9fad96f`](https://github.com/KawanVillar/LOTM-Anchors/commit/9fad96f323feadcea630e42d4ba9844e195ebb8e) — `feat: display unique anchors in anchor info screen`
- [`f43b204`](https://github.com/KawanVillar/LOTM-Anchors/commit/f43b20436e7dc14b5cabb4416d3bd6ffbfb6e752) — `feat: implement Error avatar unique anchors and debug command`
- [`61a7405`](https://github.com/KawanVillar/LOTM-Anchors/commit/61a74052834ba058bce5d245905b36827f774c54) — `feat: adicionado sistema de âncoras na interface e conexão via rede.`

## [0.1.3] - 2026-10-06

### Alterado

- Ajustado o tratamento de perda de Âncoras no `PlayerLifecycleHandler` para limitar a perda aplicada após ausência prolongada do jogador.
- A perda aplicada nessa rotina passou a considerar 20% das Âncoras atuais.
- Atualizadas para inglês as mensagens exibidas ao jogador sobre risco de falha, perda de Âncoras e recompensas por oração.
- Adicionado o `HonorificNamesEventHandlerMixin` para observar a conclusão de orações por Nome Honorífico.
- Registrado o novo mixin na configuração `lotm_anchors.mixins.json`.

### Commits

- [`6ac3748`](https://github.com/KawanVillar/LOTM-Anchors/commit/6ac374a8fe1ed34396b6698bc8afb46bbae6a692) — `feat: limitar perda de ancoras na morte no PlayerLifecycleHandler`
- [`9d4cb44`](https://github.com/KawanVillar/LOTM-Anchors/commit/9d4cb4473e131754018eaede680eb1b8ad733ce3) — `feat: limitar perda de ancoras na morte no PlayerLifecycleHandler`
- [`bfb2331`](https://github.com/KawanVillar/LOTM-Anchors/commit/bfb233194b726a9982b2909c5694028672c5f417) — `feat: limitar perda de ancoras na morte no PlayerLifecycleHandler`

## [0.1.3] - 2026-10-05

### Documentação e build

- Atualizado o README com instruções de instalação, comandos de build, execução dos ambientes de cliente, servidor e GameTest, compatibilidade, configuração e limitações atuais.
- Ajustada a estrutura de uso do Gradle Wrapper para o projeto.
- Atualizada a versão do mod de `0.1.0-alpha` para `0.1.3`.
- Configurado o nome dos arquivos JAR para incluir a versão e um timestamp de geração.
- Adicionada a licença proprietária do projeto.

### Commits

- [`6868567`](https://github.com/KawanVillar/LOTM-Anchors/commit/6868567c3bcbf5832d3d03e867b6149f357e9d61) — `docs: atualizar README e corrigir Gradle Wrapper`
- [`b0cd100`](https://github.com/KawanVillar/LOTM-Anchors/commit/b0cd1004999731317d7f914332c23513a95dbe6d) — `docs: atualizar README com setup, comandos e compatibilidade`

## Correções estruturais e de integração - 2026-10-05

### Corrigido

- Corrigida a estrutura do projeto, removendo a cópia antiga localizada no diretório `lotm_anchors/` e consolidando os arquivos na raiz do repositório.
- Removidos arquivos de auditoria, documentação e configuração duplicados da estrutura anterior.

### Commits

- [`12b5476`](https://github.com/KawanVillar/LOTM-Anchors/commit/12b5476254b8e2e3090185fd765e38212b4b8d14) — `Fix: Correção da estrutura do projeto`

### Integração de quests

- Corrigida a concessão de Âncoras após o descarte/conclusão de quests.
- Substituído o acompanhamento baseado em `PlayerTickEvent` por uma integração via Mixin com o gerenciador de quests do LOTMCraft.
- Adicionado o suporte de Mixin ao Gradle e ao `neoforge.mods.toml`.
- Centralizada a recompensa de quests no método `rewardCompletedQuestFromMixin`.
- Mantido o controle de recompensas repetidas e o tratamento especial da quest `defend_village`.

### Commits

- [`e61af76`](https://github.com/KawanVillar/LOTM-Anchors/commit/e61af76b3908af9bd8f815269ee0792fe0c92803) — `Fix: Correção do bug ao discartar a quest ganhar ancoras.`

## [0.1.0-alpha] - 2026-09-29

### Adicionado

- Criada a estrutura inicial do addon NeoForge para Minecraft 1.21.1 e LOTMCraft 1.13.0.
- Implementados dados persistentes de Âncoras por jogador usando Attachments do NeoForge.
- Adicionado o gerenciamento de Âncoras, incluindo concessão, remoção, definição direta e persistência em NBT.
- Adicionados os comandos `/anchors`, `/anchors check`, `/anchors give`, `/anchors take` e `/anchors set`.
- Implementada a configuração de requisitos de Âncoras para avanço às Sequences 3, 2, 1 e 0.
- Integrada a estabilidade de avanço por meio de `StartAdvanceSequencePathwayEvent`, aumentando o risco de falha quando o jogador possui menos Âncoras que o requisito configurado.
- Integrada a leitura de pathway e Sequence por meio de `BeyonderData` do LOTMCraft.
- Adicionadas recompensas por orações válidas usando Nome Honorífico, com cooldown por adorador e alvo para evitar farming por spam.
- Adicionado suporte opcional à perda de Âncoras por tempo offline, desativado por padrão.
- Adicionada a estrutura Gradle com NeoForge, Java 21, Gradle Wrapper e dependência local do LOTMCraft.
- Adicionada documentação inicial sobre APIs do LOTMCraft, configuração, build e setup no Windows.
- Adicionada a licença proprietária do projeto na configuração inicial.

### Commits

- [`1507ea7`](https://github.com/KawanVillar/LOTM-Anchors/commit/1507ea78a70de7679d299f704774a974235373f1) — `init: configuração inicial e estrutura base do projeto`

[0.1.4]: https://github.com/KawanVillar/LOTM-Anchors/compare/0.1.3...master
[0.1.3]: https://github.com/KawanVillar/LOTM-Anchors/compare/0.1.0-alpha...master
[0.1.0-alpha]: https://github.com/KawanVillar/LOTM-Anchors/commit/1507ea78a70de7679d299f704774a974235373f1
