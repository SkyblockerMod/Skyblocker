# Release 6.12.0

## Highlight
* Update to 26.3
  * Has full support for Improved Transparency (OIT)
* Add NPC Price Only option for Chest Value
* Add Not Very Moldy Bread to Protected Consumables
* Add support for Sven T5 Minibosses for highlights
* Add support for Sven T5 XP in the Slayer HUD
* Add support for new Golemforge Ores in Pickobulus Helper
* Add support for new minions in the Fancy HUD
* Add Giant Killer 7 and Sharpness 7 to Dungeon/Rare Drop Special Effects
* Dungeon Map now appears as soon as the run starts
* Dead players no longer mess up Leap Menu ordering
* Improve Enchanted Book and Pet Wiki Links
* Improve sorting of items in the Recipe Book
* Improve Fancy Tab editing interface
* Improve Boulder Solver
* Update Quiz Solver minion answer
* Update "Gold Mine" to "Golemforge"
* Update Enchantment Abbreviations for 0.28
* Update Rare Drop Special Effects for Wolf Slayer
* Update the name of two Dungeon Rooms
* Change "Unknown" to "Everywhere" in Waypoints screen
* Fix Sack Message Price Value using Incorrect Items
* Fix Golemforge Fairy Soul Trivia Question
* Fix Room Preview not working on 26.3+
* Fix Accessory Helper not tracking accessories
* Fix Rare Drop Special Effects not detecting some drop messages
* Fix outdated Bits Helper prices
* Fix Sweep Overlay warning potentially showing as soon as you join a new server
* Fix Brass display in Garden Tab Widget
* Fix Trophy Fish widget in the Crimson Isle having two buttons
* Fix Upcoming Events toast tooltip spacing
* Fix items in the Profile Viewer
* Fix Custom Armor Trim command suggestions
* Fix Chat Confirmation Prompt Helper not working
* Fix HTTP sockets not closing
* Fix NEU repo update problems
* Fix Looting Enchantment Abbreviation not working
* Fix Slayer Boss Bar not working
* Fix McGrubber count updater
* Fix Item Ability detection
* Fix Map Blur causing crash when the window gets resized
* Fix Swing on Ability not working
* Fix Predicted mana ignoring overflow
* Fix ContainerValue ignoring items in sacks
* Fix Item Protection Toggle not working on Equipment in the Inventory
* Remove BBE breaks clause
* Remove Claw and Helix fossils from Fossil Solver

## What's Changed
* Fix: mana cost regex by @ninjaguardian in https://github.com/SkyblockerMod/Skyblocker/pull/2866
* Fix: predicted mana by @ninjaguardian in https://github.com/SkyblockerMod/Skyblocker/pull/2867
* Add Giant Killer 7 to CroesusProfit by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2863
* Use the repo wiki link for pets by @ejerram1 in https://github.com/SkyblockerMod/Skyblocker/pull/2875
* Fix container value skipping items in large sacks by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/2882
* feat: new Sven Slayer Drops for Rare Drop Effects by @jani270 in https://github.com/SkyblockerMod/Skyblocker/pull/2881
* Fix item protection toggle not working on equipment slots from inventory by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/2873
* Fix Golemforge fairy souls question by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2844
* fix gl error spam on mac with GLA by @dogfountain in https://github.com/SkyblockerMod/Skyblocker/pull/2834
* Various Room Preview Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2847
* make fancy tab a bit easier to deal with by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2779
* Add not very moldy bread to protected consumables by @TheTerrariaGuy in https://github.com/SkyblockerMod/Skyblocker/pull/2792
* improvement: Use generated invokers for the events by @AvrgUser in https://github.com/SkyblockerMod/Skyblocker/pull/2835
* Sort pets in the item list by type and rarity by @ejerram1 in https://github.com/SkyblockerMod/Skyblocker/pull/2849
* Fix Bazaar Helper Not Working on Buy Orders With Sackable Items by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2852
* Fix sack message price ignoring items with duplicate names by @goldkunibert in https://github.com/SkyblockerMod/Skyblocker/pull/2784
* show sweep details HUD only when holding a foraging axe by @legentpc in https://github.com/SkyblockerMod/Skyblocker/pull/2810
* Use the repo wiki link for enchanted books by @ejerram1 in https://github.com/SkyblockerMod/Skyblocker/pull/2850
* NPC price only option for ChestValue by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2781
* Some small fixes for 26.3 by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2831
* RareDropSpecialEffects: log when item can't be found in repo and tweak regex by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2809
* remove claw and helix fossils from excavator solver by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2824
* Use Mort's First Message For Dungeon Started Event by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2252
* remove BBE breaks for recent versions by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2832
* make it clearer that UNKNOWN is "everywhere" in waypoints screen by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2820
* Add new ores to PickobulusHelper by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2836
* Enchantment Abbreviations 0.28 by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/2839
* fix sweep overlay warning showing up as soon as you load in by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2788
* fix #2567 by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2790
* fix accessory helper after hypixel update by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2811
* Boulder solver improvements by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2752
* Update unique minions count by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2838
* Fix Chat ConfirmationPromptHelper by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2755
* fix SlayerBossBar regex by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2805
* looting_new Enchantment Abbreviation by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/2814
* Remove Enrichment Swapper from BitsHelper by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2794
* Fix Phoenix Pet Loading in PV2 by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2816
* refresh http client every 20 minutes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2806
* Fix Ability Name Pattern by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2815
* redownload repo on JGitInternalException by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2808
* fix mc grubber updater by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2791
* Fix Map Blur crash when resizing game window by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2822
* 26.3 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2828 

## New Contributors
* @dogfountain made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2834
* @AvrgUser made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2835
* @ejerram1 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2849
* @goldkunibert made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2784

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.11.0+26.2...v6.12.0+26.3

___

# Release 6.11.0

## Highlight
* Add outline option to Teleport Overlay
* Add Rare Crops Chat Filter
* Add Critter Capsule Helper
* Add Bazaar Max Item Quantity Helper
* Fix Storage Overlay not scrolling initialy to the open page
* Fix Forge widget showing when empty
* Fix Special and Very Special Phoenix Pet not showing correctly
* Fix Shortcuts mod incompatibility issue
* Fix Custom Item Models not working when using Catharsis
* Fix Animated Custom Heads not being selectable
* Fix Inventory Search mod incompatibility issue
* Reorganize Dungeon Messages

## What's Changed
* make solver handler loop thread safe by @TheTerrariaGuy in https://github.com/SkyblockerMod/Skyblocker/pull/2758
* Merge dungeon messages into single category by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2712
* Add outline options to teleport overlay highlight by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2701
* Add rare crops chat filter by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2542
* Critter capsule helper by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/2669
* remove hiding an ElementBasedWidget if it's empty by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2750
* Fix Phoenix Pet ItemStackBuilder issue by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2765
* New Feature - Galatea Invisibug highlight by @IBeHunting in https://github.com/SkyblockerMod/Skyblocker/pull/2497
* Bazaar max item amount alias by @TheTerrariaGuy in https://github.com/SkyblockerMod/Skyblocker/pull/2700
* replace all* formatting codes with components by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2744
* fix(shortcuts): stop pressed keys list from leaking duplicates on key repeat by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/2764
* fix custom models not working with catharsis by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2754
* Scroll storage overlay to the open backpack/ender chest by @CubityFirst in https://github.com/SkyblockerMod/Skyblocker/pull/2771
* a few bug fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2778
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2759

## New Contributors
* @CubityFirst made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2771

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.10.4+26.2...v6.11.0+26.2

___

# Release 6.10.4

## Highlight
* Fixed various Dungeons features not working due to a Hypixel change.

## What's Changed
* strip formatting codes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2741


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.10.3+26.2...v6.10.4+26.2

___

# Release 6.10.3

## Highlight
* Various HUD improvements and fixes
  * Snapping should now be more responsive.
  * Disable All now works on HUD and TAB widgets.
  * Fix an issue with saving.
* Add support for Faction Rabbits
* Fix empty chat messages being removed from chat
* Fix being unable to protect items on /stats
* Fix Powder Mining Tracker not loading/saving data properly.

## What's Changed
* Add support for Faction Rabbits by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2727
* Fix Museum Button Crash by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2731
* Fix filtering empty chat messages by @Polygons1 in https://github.com/SkyblockerMod/Skyblocker/pull/2729
* Add exclusive grouping set by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2728
* Some more hud bug fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2724
* fix item protection not work with /stats by @legentpc in https://github.com/SkyblockerMod/Skyblocker/pull/2737
* Improve hud widget snapping by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2730
* moar hud stuff by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2738

## New Contributors
* @Polygons1 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2729

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.10.2+26.2...v6.10.3+26.2

___

# Release 6.10.2

## Highlight
* Fix Fancy HUD bugs
  * Fix bugs with removing copied widgets
  * Fix confusing label for "Edit hidden Fancy TAB widgets" button
  * Fix hidden TAB widgets not saving
* Fix a crash with Vulkan on certain GPUs

## What's Changed
* Fix numerous fancy hud bugs by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2720


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.10.1+26.2...v6.10.2+26.2

___

# Release 6.10.1

## Highlight
* Fix Fancy HUD config being wiped when updating


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.10.0+26.2...v6.10.1+26.2

___

# Release 6.10.0

## Highlight
* Add new HUD editor
  * The HUD editor has a new look and should much easier to use.
  * Run `/skyblocker hud` and click the "Help" button to learn about the new system.
  * Each widget's options are now found in the HUD editor directly.
  * Add backup support for HUD configs.
* Fix Starts With Terminal Solver & Terminal Click Blocking
* Add SkyShards support to Greenhouse mutation importing.
* Add Greenhouse plot preset system
  * Allows for the saving & quick loading of custom mutation layouts.
  * The menu can be accessed with `/skyblocker garden greenhouse presets`.
  * After saving, use `/skyblocker garden greenhouse paste <presetName>`.
* Add chat filter for Safari Critter capture messages
* Add Chest Value support for the Hunting Box
* Add Search Overlay support for Ironman Cosmetics AH
* Add option to disable the Fairy Soul Helper on Bingo profiles
* Add file-only config for Secret Waypoint colours
* Improve Sweep Overlay axe throwing accuracy to include gravity
* Improve Boulder solver accuracy
* Improve Rarity Backgrounds to work in many more places
* Improve Visitor Helper to show in Bazaar sign inputs
* Improve Dungeons HUD widget colours
* Improve Fancy Bars stat caching
* Improve tooltip compatibility
* Change to using Render Chest library for custom glow
* Change to mark Better Block Entities as incompatible due to crashes
* Update Sweep Overlay to use the new sweep formula
* Fix Chocolate Factory features
* Fix Absorb stacking enchantment tooltip
* Fix Storage Overlay search not highlighting items inside opened storages
* Fix synced Secret Waypoints not hiding themselves
* Fix Tree Felled Notification not working
* Fix Sweep Details HUD not detecting sweep values above 1000
* Fix Beacon Solver not working in the Torrhus Canyon
* Fix Fire Sale runes not having price tooltips
* Fix HUD progress bars not using SkyBlock's new colours
* Fix some issues with custom glow
* Fix Status Bar Tracker stripping formatting

## What's Changed
* Ignore empty action bar messages and cache messages by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2634
* Show visitor helper on all screens by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2647
* Container solver improvements by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2652
* Remove the redundant word 'show' from showTerminalStatus tooltip by @thqnhz in https://github.com/SkyblockerMod/Skyblocker/pull/2654
* Correctly detect high sweep values by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2658
* Fix beacon solver in torrhus canyon by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2659
* Import Order (fake, not real, a figment of your imagination) by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2663
* Imports part two by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2664
* Custom cleanup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2605
* Improve boulder solver by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2666
* Fix status bar tracker stripping formatting by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2667
* Improve Compatibility with Iconographic by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2643
* Add Search Overlay for Cosmetics Auction House by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2644
* Ability to disable fairy soul highlighter on Ⓑ Bingo profiles by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/2635
* Better hud by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2377
* some hud fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2675
* Use BlockPosSet over Set<BlockPos> by @InspectorBoat in https://github.com/SkyblockerMod/Skyblocker/pull/2172
* fix(huntingbox): Show huntingbox container value by @jadencodes in https://github.com/SkyblockerMod/Skyblocker/pull/2656
* fix "missing data" on lobby swap by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2679
* InventorySearch refactor by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2680
* Axe throwing gravity by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/2655
* Update en_us.json by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2684
* Add chat filter for safari critter capture messages by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2677
* feat: update Timber message by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/2688
* Greenhouse plot preset by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2678
* More hud stuff by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2686
* Fix Secret Sync Waypoint Hiding by @PanTruskawka045 in https://github.com/SkyblockerMod/Skyblocker/pull/2693
* Fix Item Pickup Widget Lifetime Not Working Properly by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2696
* Storage overlay fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2685
* simple file-only secret color config by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2691
* more more hud stuff by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2697
* Improve Slot Text API by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2702
* Fix removing Sweep Details from chat when HUD is not shown by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2692
* Support SkyShards Greenhouse layouts for /skyblocker garden greenhouse paste by @Campionnn in https://github.com/SkyblockerMod/Skyblocker/pull/2689
* Fix DungeonScore Network Protocol Error by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2707
* Fix Pasting from SkyMutations by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2706
* Fix Dungeon Splits Widget by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2711
* fix Caxton compat on 26.2 by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2710
* fix widgets that are enabled but have no position by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2704
* Update Chocolate Factory Solver Slot Numbers by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2717
* Fix Terminal Solvers for Pingless Terms + Minister Perks by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2690
* Make fancy status bars instanced by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2714
* Adjust Absorb Enchant Progress for latest SB update by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/2718
* Hud widgets backup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2713
* Add back client game test by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2715
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2653


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.9.1+26.2...v6.10.0+26.2

___

# Release 6.9.1

## Highlight
* Add Tree Felled Notification
* Add Sparkling Critter Highlight
* Add Bloodbat Highlight
* Add ignore slot lock for Shining Coins
* Add Safari equipment preview support
* Add slot text to level 100 Golden/Jade/Rose Dragons
* Fix moving Hideonfloors not highlighting
* Fix Duplico Highlight targeting Hideonwalls and Gimmiegolds
* Fix Rockmite Highlight targeting the Critter Capsule capture animation
* Fix HOTF perk slot text
* Fix aligned tooltips not working with compactor/deletor preview
* Fix compactors and deletors losing their tooltip style with the preview
* Fix tooltip connections not having limits
* Fix Base64 Fixer crash
* Fix some typos

## What's Changed
* move aligned tooltip injection point by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2631
* Fix Base64 Fixer Crashing My Game by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2636
* Add Workflow Timeouts by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2642
* Show Level 100 Slot Text on Dragon Pets by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2645
* Prevent tooltip download connection exhaustion by @Kici33 in https://github.com/SkyblockerMod/Skyblocker/pull/2646
* compress customization button by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2650
* fix(lang): correct English grammatical typos in en_us.json by @LazeXD in https://github.com/SkyblockerMod/Skyblocker/pull/2649

## New Contributors
* @LazeXD made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2649

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.9.0+26.2...v6.9.1+26.2

___

# Release 6.9.0

## Highlight
* Add support for Torrhus Canyon & Critter Safari locations
  * This means you can now create waypoints and customize HUDs on these islands.
* Add Sweep Overlay support to the Torrhus Canyon & Helix Trees
* Add Floor Drop Highlight
  * Works in the Moonglade Marsh, Torrhus Canyon, and Critter Safari.
  * Supersedes the Forest Node Helper.
* Add Desert Temple Puzzles Solver
* Add Hideonsun Highlight
* Add Blue Jay Highlight
* Add Ruby Veilshroom Highlight
* Add Honeyhive Highlight
* Add Phantom Silencer for Safari
* Add Rockmite Mound Highlight
* Add Hideonfloor Highlight
* Add Duplico Highlight
* Add Hide Cold Overlay for the Icy Biome
* Add Dungeon Score support for Murkbat Shard (+1 score from bat kill) & bat kill message
* Add Fairy Soul Finder support for Torrhus Canyon & Critter Safari
* Add Egg Finder support to the Torrhus Canyon
* Add Helix Tree support to Tree Break Progress HUD & Sweep Details HUD
* Add Torrhus Canyon support to Lasso HUD
* Add Torrhus Canyon support to Fishing Helper & HUD
* Add Safari Essence support to Essence Shop Price tooltip
* Add chat filter for "Toggle Beekeeper" messages
* Update references of "Galatea" to "Moonglade Marsh"
* Update enchantment abbreviations
* Fix HUD editing on the Moonglade Marsh
* Fix Shortcuts mouse binds
* Fix Shortcuts keyboard binds conflict detection
* Fix Vitality bar showing in the Rift
* Fix Shredded Sinew not working with Rare Drop Special Effects
* Fix Fancy Auction House item view breaking with grace periods
* Fix Search Overlay incompatibility with Firmament
* Fix Hunting Box shard price tooltips being unaligned
* Fix Catharsis compatibility

## What's Changed
* i hate juna by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2612
* Fix Shortcuts Mouse Keybinds by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2614
* Disable livid color text and title options by default by @InspectorBoat in https://github.com/SkyblockerMod/Skyblocker/pull/2604
* Change /ahSearch to /auctionsearch by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/2617
* Clean up nullability by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2611
* Fix Shredded Sinew Name for Rare Drop Special Effects by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2623
* fix keybind shortcut conflicts by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2622
* Torrhus Canyon + Critter Safari by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2624
* hopefully fix fancy AH breaking on views in grace period by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2625
* no vitality in rift by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2626
* Add Torrhus Canyon Sea Creatures by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2627
* Improve Attributes Debug Exporter by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2628


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.8.2+26.2...v6.9.0+26.2

___

# Release 6.8.2

## Highlight
* Storage Overlay changes
  * Add darkening effect to slots that do not match the search text
  * Add an option to reopen the previous backpack when running /storage
  * Add a small highlight to hovered backpacks/ender chests
  * Fix search not indexing item tooltips
  * Fix some things overlapping with the search bar
  * Fix being able to interact with slots through the search bar
* Fix Kuudra Profit Calculation for enchantments
* Fix Hunting Box Helper
* Fix SkyBlock Item List exclusion zones not working sometimes
* Fix new waypoints not respecting group options
* Fix Fancy Bars config not mentioning the new Vitality bar

## What's Changed
* fix new waypoints not respecting group options by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2597
* Remove Config Check For SkyBlock Item List Exclusion Zones by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2599
* some more storage overlay things by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2598
* fix weird clicky behavior in the screen of the overlay of the storage by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2610


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.8.1+26.2...v6.8.2+26.2

___

# Release 6.8.1

## Highlight
* Storage Overlay changes
  * Add an option to set the maximum number of backpacks per row (default is 3)
  * Change the cursor position to not reset when switching backpacks
* Add a config for whether to show the estimated tilde on Fancy Bars
* Fix Vitality bar not showing in dungeons
* Fix Item Price Lookup opening the Search overlay
* Fix Visitor's Logbook Wiki Lookup

## What's Changed
* Pack storage overlay horizontally by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2589
* Add max storages per row by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2591
* Fix Item Price Lookup Opening Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2593
* vitality fixes and tilde option by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2592
* no reset cursor in storage overlay by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2594


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.8.0+26.2...v6.8.1+26.2

___

# Release 6.8.0

## Highlight
* Add Vitality Fancy Bar
  * Also adds a reset button and an improved colour picker.
* Add Storage Overlay
* Add Item Model Selector
  * In `/skyblocker custom` you can now easily select an item model with the new "Select Model" button.
  * Supports item models from Vanilla, Hypixel SkyBlock resource pack, and other packs you have enabled.
* Add flow direction config for Fancy Bars
* Add equation display to the result of `/skyblocker calculate`
* Add support to protect items in the Loadouts, Wardrobe, and Pet menus
* Add legacy colours option to Item Rarity Backgrounds
* Add autocomplete to `/ahs` and `/bz`
* Remove support for the Official SkyBlock Wiki for Wiki Lookup
* Update enchantment abbreviations for the Vitality enchantmnetsv
* Improve Sweep Overlay to use the official Sweep formula
* Improve duplicate shortcut handling
* Improve the descriptions of a few config options
* Improve NEU Repo loading to use shallow fetches
* Fix Crystal Hollows WebSocket waypoints
* Fix Croesus Helper
* Fix Croesus Profit crash
* Fix Hunting Box Price Tooltips
* Fix Attribute Level Helper
* Fix Bazaar tooltips in the Attribute Menu
* Fix detecting equipment from the `/stats` menu
* Fix equipment preview not being cleared when unselecting an equipment set
* Fix Community Shop (Elizabeth) Slot Text
* Fix Essence Shop Price tooltips being unaligned
* Fix not detecting chat waypoints with decimals
* Fix enchanted books in the Search Overlay
* Fix Moonglade Beacon Solver ignoring middle clicks
* Fix Bazaar Quick Quantities ignoring numbers with commas
* Fix some concurrency bugs
* Fix Cult of the Fallen Star event missing an icon

## What's Changed
* Fix Bazaar Quick Quantities Ignoring Clipboard Numbers With Commas by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2548
* use chars instead of strings in SkyBlockIcons by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2552
* Add item protection for Equipment & Stats, Equipment Sets, Armor Sets, Loadouts, and Pets screens by @legentpc in https://github.com/SkyblockerMod/Skyblocker/pull/2547
* Add flow direction config for fancy bars by @Piggered in https://github.com/SkyblockerMod/Skyblocker/pull/2447
* Add Item Model Selector by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2566
* Fix moonglade beacon solver ignoring middle clicks by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2561
* Clear Equipment When It Is Unequipped by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2568
* Storage Overlay by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/2504
* Fix community shop slot text by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2564
* Fix chat waypoints with decimals by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2565
* Better Shortcut Duplicate Handling by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2571
* feat(SweepOverlay): use official sweep formula by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/2574
* small status bar refactor by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2560
* Add descriptions by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2206
* Clean up some concurrency usage by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2575
* Add Storage Overlay Exclusion Zones by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2578
* Fix Stats & Equipment UI Title by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2579
* vitality and mild defaults code refactor by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2580
* legacy colors for rarity backgrounds by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2559
* Update enchantment abbreviations by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/2584
* Some more threading fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2576
* Also do shallow fetch for NEU repo by @layou233 in https://github.com/SkyblockerMod/Skyblocker/pull/1672
* Add autocomplete to /ahs, /bzs, & /bz by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2378
* Fix Updated Enchanted Books in Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2586

## New Contributors
* @Piggered made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2447

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.7.0+26.2...v6.8.0+26.2

___

# Release 6.7.0

## Highlight
* Add Loadouts Helper
  * Replaces the Wardrobe Helper and allows for binding keys to equip Loadouts, Armour Sets, and Equipment Sets.
  * Each key bind is now configurable and no longer tied to your hotbar keys.
  * Your hotbar keys are automatically copied over for you.
* Add aligned tooltip text
  * All of Skyblocker's item tooltips are now aligned with pixel perfection!
* Add ability to switch to `/stats` over `/eq` for the inventory equipment preview
* Add command to update perk overrides (`/skyblocker updatePerkOverrides`)
* Add Catharsis resource pack compatibility
* Add item name display to Special Effects (configurable)
* Change shortcut character limit to 256
* Change the colour of Rarity Backgrounds, Tab Widgets, and text colours to match SkyBlock
* Change whitespace handling with Chat Rules format codes
* Change Auto Pet chat filter toasts to include an icon
* Change Nukekubi Highlight colour to green
* Remove Skytils Waypoint Exporting
* Fix equipment in the inventory screen
* Fix Fancy Bars
  * Fix Overflow Mana detection
* Fix Rare Drop Effects
* Fix JEI compatibility
* Fix Sweep Overlay
* Fix Dojo Discipline Test Helper
* Fix Glowing Mushroom Highlighter
* Fix Metal Detector Solver
* Fix Sack Autocomplete
* Fix Corpse Profit Tracker
* Fix Powder Mining Profit Tracker
* Fix Block Break Prediction
* Fix Combo Filter
* Fix Prehistoric Egg Slot Text
* Fix some items showing as paper in the Profile Viewer
* Fix area detection which broke numerous features not listed here
* Fix Wardrobe Quick Navigation regex and tooltip
* Fix custom GUIs ignoring tooltip styles
* Fix blocking clicks on empty GUI items
* Fix Skyblocker Screen layout
* Fix Farming XP not being detected in the Farming HUD
* Fix "Enter Name" signs being treated as equations
* Fix Quick Navigation being hidden by Blur+
* Fix Stereo Harmony Helper & Jacob's Contest Pest Highlighter not working

## What's Changed
* fix quick nav being hidden by blur+ by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2511
* save version in data fixing codec by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2516
* increase shortcut character limit by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2519
* Improve consistency of whitespace around formatting chars by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2485
* Add support for new Resource Pack icons by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2499
* Exclude "Enter Name" Signs from Calculator by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2515
* Fix Wardrobe Keybinds and Add Support for Equipment Sets by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2514
* Allow Switching Equipment Command by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2513
* Fix Equipment In Inventory Screen by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2512
* catharsis compatibility by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2508
* Special Effects: display item name and play sound by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2509
* fix farming hud xp regex by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2522
* fix wardrobe quick nav regex by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2524
* Improve autopet chat filter toasts by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2510
* fix the fix for area detection by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2529
* Update ComboFilter.java and RareDropSpecialEffects.java by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2527
* Fix BlockBreakPrediction Mining Speed Pattern by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2532
* fix prehistoric egg adder after hypixel update by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2543
* update JEI compat by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2536
* Aligned tooltip text by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2520
* fix anita crop symbol by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2551

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.6.0+26.2...v6.7.0+26.2

___

# Release 6.6.0

## Highlight
* Updated to 26.2
* Add full support for Vulkan
  * Some rendering takes more optimized paths when Vulkan is in use.
* Add Key Binds to the Config
  * Skyblocker's key binds can be changed in both the Vanilla Controls Menu and the Skyblocker Config.
* Add/Fix Raffle Highlighters
  * Add Raffle Reward Highlight
  * Fix Raffle Task Highlight
* Add Fossil Muncher solver
* Add slot text for crop milestones and crop/greenhouse upgrades
* Add ability to move the Garden Plots Widget
  * Can be moved by holding left click and dragging it around.
  * Use Shift + Right Click to reset the position.
* Add logs folder command (`/skyblocker logsFolder`) and button to `/skyblocker`
* Add command to update config patches (`/skyblocker updateConfigPatches`)
* Add path display to Voidgloom Beacon Highlighter
* Add Smooth AOTE third-person support
* Add missing Enigma Souls and mark missing/found commands under `/skyblocker rift enigmaSouls`
* Add option to use hunger bar textures for vanilla mana bar
* Improve calculator
* Improve resource pack compatibility by splitting equipment slot textures
* Improve item list compatibility
* Deprecate Skytils waypoint exporting for removal due to waypoint data loss
* Fix Ultrasequencer solver not showing the solution
* Fix terminal solvers not hiding incorrect items
* Fix slayer boss kill timer not sending when a boss gets cocooned
* Fix cursor remaining hidden after a server transfer interruption
* Fix item protection working on items you do not own
* Fix Fancy Party finder name colours
* Fix End Stone Protector stage detection
* Fix compatibility issue with FurSky Reborn
* Fix crashes with some pets
* Fix crash with some HUD widgets
* Fix some mod incompatibility issues

## What's Changed
* Fix Extracting Inventory Label Twice by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2475
* Replace Assertion in SlayerManager by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2470
* Send Boss Kill Time When Boss is Cocooned by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2469
* Fix Visitor Helper Not Stripping Formatting Codes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2481
* Fix Fancy Auction House Screens Not Stripping Color Codes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2482
* Add enigma souls and mark closest found/missing commands by @dom3 in https://github.com/SkyblockerMod/Skyblocker/pull/2443
* Add fossil muncher solver by @GrowlingGrizzly in https://github.com/SkyblockerMod/Skyblocker/pull/2364
* Cultivating Needed by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2488
* Smooth aote 3rd person support by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/2439
* Fix Croesus Profit & Chest Value by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2484
* Minor Calculator Improvements by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2457
* feat: Slot text for crop milestones and crop/greenhouse upgrades by @thqnhz in https://github.com/SkyblockerMod/Skyblocker/pull/2440
* Highlight yang glyph path because I am blind by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2387
* Add support for 'SkyBlock Item List' mod by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2464
* 26.2 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2468
* Fix Compact Damage Test by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2490
* Fix 26.2 Merge Issue by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2491
* Fix Pagination Widget taking focus by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2493
* Fix Fancy Party Finder Name Colors by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2492
* separate equipment textures by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2494
* Bump SkyBlock Item List version by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2500
* Add option to use vanilla hunger bar sprites as mana bar by @AlphaNecron in https://github.com/SkyblockerMod/Skyblocker/pull/2471
* movable garden plots widget by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2383
* Fix End Stone Protector Stage Detection by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2501
* add logs folder command and button to SkyblockerScreen by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2446
* Fix item protection triggering on non-owned items by @legentpc in https://github.com/SkyblockerMod/Skyblocker/pull/2427
* Fix Cursor Staying Hidden After a Server Transfer by @anthonylul in https://github.com/SkyblockerMod/Skyblocker/pull/2477

## New Contributors
* @dom3 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2443
* @AlphaNecron made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2471
* @anthonylul made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2477

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.5.3+26.1.2...v6.6.0+26.2

___

# Release 6.5.3

## Highlight
* Restore REI Compatibility
* Fix being able to sell protected items in some NPC Shops

## What's Changed
* Improve Pelt Animal Highlighter Description by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2465
* Fix: Item protection not blocking NPC selling by @legentpc in https://github.com/SkyblockerMod/Skyblocker/pull/2463

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.5.2+26.1.2...v6.5.3+26.1.2

___

# Release 6.5.2

## Highlight
* Add Price Tooltip support for 7th Anniversary Cake Hats
* Update Pets Menu Title in Quick Navigation
* Fix HUD screen not working on some islands
* Fix rare Date Calculator Tooltip crash
* Fix sending /profileid command outside of SkyBlock.

## What's Changed
* Fix WidgetsConfigurationScreen Not Working On Some Islands by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2448
* Fix Sending /profileid Outside of SkyBlock by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2452
* Fix Date Calculator Tooltip Crash by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2451
* Add support for 7th anniversary Cake Hats by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2455
* Fix Pets Menu Title by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2449
* Fix Pet Info Crash by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2456
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2453

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.5.1+26.1.2...v6.5.2+26.1.2

___

# Release 6.5.1

## Highlight
* Add Trophy Special Effects
* Add Lily Pad Minion to Minions Widget
* Add support for Moldy Bread in Evolving Item Slot Text
* Improve Etherwarp Teleport Overlay
* Fix Item Price Lookup not working on updated Enchanted Books
* Fix Lotus Guardian Rarity
* Fix Minion Count for Dungeons Quiz question

## What's Changed
* Fix lotus guardian rarity by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2435
* Fix Item Price Lookup on Updated Enchanted Books by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2436
* Add Lily Pad minion to widget by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2433
* All Modern (Again) (For Real This Time) by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2431
* Fix Experimentation Table RNG Meter Menu Check by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2437
* refactor getItemPrice and usages to use OptionalDouble by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2428
* Add Not Very Moldy Bread to list of evolving items by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2429
* Update Special Effects by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2434
* fix negative coins per hour if you don't have a counter and have replenish by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2438

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.5.0+26.1.2...v6.5.1+26.1.2

___

# Release 6.5.0

## Highlight
* Add support for the Lotus Atoll
* Add tab completions for the /chapters command
* Add support for Kat pet upgrade recipes
* Add Greenhouse Paste Preview
  * Allows previewing a SkyMutations Greenhouse layout on your Garden.
  * Copy a layout's link and run '/skyblocker garden greenhouse paste'.
  * Rotate the layout with '/skyblocker garden greenhouse rotate (left|right)'
  * Remove the preview with '/skyblocker garden greenhouse endPaste'.
* Add option to include formatting in Chat Rules
* Add support for Fossil & Forest Essence
* Add Mouse Lock support for Garden Axes
* Add a warning on the Waypoints Screen when waypoints are disabled
* Improve Pest Highlighter Config
* Improve Chat Rule Config Screens
* Improve accuracy of Wheat Coins/hr in Farming Hud
* Improve accuracy of Sweep Overlay
* Improve contrast of Inventory Search highlights
* Update Fishing HUD Sea Creatures
* Update Sea Creature Cap
* Fix Mouse Lock applying in The Barn
* Fix certain items not showing properly in the Item Selection Popup
* Fix Pets and Potions in Search Overlay
* Fix Price Tooltips not working on certain potions
* Fix Fancy Party Finder crash when using /joinkuudra
* Fix Alpha server profile data not being separate
* Fix /skyblocker screen on small displays
* Fix searching for null items in Search Overlay
* Fix Events Date Calculator being inaccurate on far-away events
* Fix Bank radial menu applying for Banker Broadjaw visitor

## What's Changed
* Change Profile ID when on Alpha Server by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2362
* Add support for Kat Pet Upgrade recipes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2327
* Add option to include formatting in chat rules by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2331
* Add overflow to status bar values if necessary by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2335
* Add Fossil & Forest Essence by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2368
* Fix Price Tooltip Item Quantity in Experimentation Table RNG Menu by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2372
* Fix Pets & Potions in Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2373
* Fix Fancy Party Finder Kuudra Crash by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2385
* More Customizable Pest Highlighter Config by @BonkersTurnip in https://github.com/SkyblockerMod/Skyblocker/pull/2361
* Update sc caps by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2374
* Update Skyblocker screen by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2375
* fix true quiver count after hypixel update by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2379
* Fix Price Tooltip in Attribute Menu by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2380
* Improve Inventory Search Highlight Contrast by @legentpc in https://github.com/SkyblockerMod/Skyblocker/pull/2381
* Hide Egg Waypoints If All Are Collected by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2390
* Detect Party Finder Type from Command by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2392
* Added gardening axes to the farming tools (thus enabling Mouse Lockin… by @Gosigs in https://github.com/SkyblockerMod/Skyblocker/pull/2393
* move a few texture to the sprites folder by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2398
* Remove unused Item Price Refresh config option by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2400
* Fix Rare ForestNodes NPE by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2405
* Pause farming tool mouse lock while in the garden's barn by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2399
* refactor item protection rendering by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2408
* Fix True Hex Color Mutating Lore & Add Config Option by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2403
* Fix Skyblocker screen by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2388
* Fix Item Selection Popup Ignoring Item Model by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2410
* Add Warning on Waypoints Screen if Waypoints are Disabled by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2412
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2369
* Fix Searching for null In Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2422
* skyblock temporal api units by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2416
* 0.25 Update Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2415
* Add Auto Complete for Chapters Command by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2414
* Fix Item Pickup Widget Issues by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2409
* hopefully more accurate wheat coins/h in farming hud by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2384
* Greenhouse Paste by @TheTerrariaGuy in https://github.com/SkyblockerMod/Skyblocker/pull/2382
* Improve chat rule list & chat rule GUIs by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2333
* Remove REI + EMI Entrypoints by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2417
* feat(SweepOverlay): improve formula by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/2423
* Fix PV Active Dungeon Class Indication by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2425

## New Contributors
* @BonkersTurnip made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2361
* @legentpc made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2381
* @Gosigs made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2393

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.4.1+26.1.2...v6.5.0+26.1.2

___

# Release 6.4.1

## Highlight
* Move to new and improved Lowest BIN Average Price API
  * Item value calculations now use Lowest BIN average prices
* Add Farming Toolkit support for Toolkit Indicator and Radial Menus
* Add new enchantment abbreviations
* Fix missing enchantment abbreviation for The One
* Fix enchantment names in Item Value Breakdown Popup
* Fix Hunting Toolkit Indicator not working
* Fix waypoint saving bugs

## What's Changed
* Fix Enchant Names in Value Breakdown Popup by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2351
* Waypoint fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2352
* 0.24.4 by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2356
* Toolkit Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2357
* Update enchantment abbreviations for Harvest Feast by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/2358
* Fix "The One" Abbreviation by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/2360
* average lowestbin by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2363
* Update unpatched config directly and fix name sorting warning by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2354
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2359

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.4.0+26.1.2...v6.4.1+26.1.2

___

# Release 6.4.0

## Highlight
* Add Farming HUD customization options
* Add support for the new [Independent Wiki](https://hypixelskyblock.minecraft.wiki)
* Add George NPC Sell Price Tooltip
* Add a system to override some vanilla textures used in Skyblocker UIs
  * If you are a resource pack creator and want to use this come see us in the Discord for more info.
* Add JEI compatibility back
* Add Spirit Sceptre chat filter
* Add Lava Skull 1x1 for dungeons room matching
* Add Binghoe as a recognized farming tool
* Add new items to rare drop special effects
* Add commands to toggle config options
* Add enum option support for Disable All
* Add automatic detection for McGrubber stacks
* Optimize world rendering buffer creation
* Optimize stack overlay application
* Optimize recipe ingredients
* Fix NEU Repo stack overlays not applying on Windows computers
* Fix worthless items making Chest Profit Calculations show as Incomplete
* Fix REI NPC Shop recipe positioning issues
* Fix Magic Find drop pattern for Special Effects
* Fix Builder's Wand/Ruler Preview incorrectly handling directions
* Fix rare Network Protocol Error with Action Bar parsing
* Fix /call autocomplete for some NPCs
* Fix Call Mismyla triggering inside of Glacite Mineshafts
* Fix various Chat Rules bugs
* Fix Corpse Profit screen bugs
* Fix Fancy Party Finder confusion with the Training Dummy screen
* Fix mayor perks being persisted shortly after the election ends

## What's Changed
* Stop Removing Spaces for Contact Names in CallAutocomplete by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2306
* Add Lava Skull 1x1 by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2305
* Add Binghoe to Farming Tools by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2304
* Minor Chat Rule Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2311
* Remove useless `this.minecraft != null` checks/assertions by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2314
* Fix Powder Filter Config Screen Title Being Off-Center by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2317
* Fix Corpse Profit Screen by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2316
* Exclude some worthless items from chest profit by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2318
* Bump Repo Parser version by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2326
* Fix Magic Find Drop Pattern by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2321
* Add toggleable options for Farming HUD contents by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2296
* Reduce Stack Overlay Loading Performance Impact by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2328
* Fix Fancy Party Finder Error with Training Dummy by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2330
* Hide QuickNav Item Select if Outside of a World by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2323
* Fix Chat Rule Screen Breaking Outside of a World by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2322
* Added option to hide Spirit Sceptre messages by @EGGPEA in https://github.com/SkyblockerMod/Skyblocker/pull/2320
* Update RareDropSpecialEffects.java by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2325
* Don't Show Call Mismyla Message in Glacite Mineshafts by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2332
* feat: Switch to moved independent wiki by @Eejit43 in https://github.com/SkyblockerMod/Skyblocker/pull/2338
* Use VisibleForTesting annotation by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2342
* Config Commands by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2051
* textures with fallback by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2093
* Prioritize Independent Wiki in REI Skyblock Info Display by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2340
* Support Enum Options in Disable All by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2324
* #2288 Builder's Ruler Fix by @TheTerrariaGuy in https://github.com/SkyblockerMod/Skyblocker/pull/2343
* stalker cat by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2300
* Fix Museum Overlay Background by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2344
* Fix REI NPC Shop Recipe Offset by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2345
* Improve Compatibility with FSR by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2336
* Auto-detect McGrubber stacks by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2212
* Add George Pet sell price tooltip by @WilliamTTran in https://github.com/SkyblockerMod/Skyblocker/pull/2239
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2303

## New Contributors
* @EGGPEA made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2320
* @Eejit43 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2338

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.3.0+26.1.1...v6.4.0+26.1.2

___

# Release 6.3.0

## Highlight
* Add support for 26.1.1
* Add Ordered Waypoint Activation Radius option
* Add Poison and Wither effect to the Fancy Health Bar
* Add Sound Selection Menu
* Add IME support to custom text boxes
* Add Sanctuary 1x1 Dungeon room
* Separate the Recipe Book Integration option
* Fix Event Notifications config bugs
* Fix action bar parsing with Crop Fever
* Fix some text boxes having too low character limits
* Fix Item Stack crashes
* Fix stored Equipment data corrupting rarely
* Fix Chat Rules with toasts not loading
* Fix expired Hoppity eggs not being removed
* Fix Fancy Bars absorption value accuracy
* Fix Speed Preset Screen bugs
* Fix customization player model not having the correct skin customization
* Fix Mythological Ritual helper bugs
* Fix Enchanted Book id conversions
* Fix outdated Cultivating thresholds
* Fix Item Stack sizes in recipes
* Fix Quick Navigation Auction House regex
* Fix an ultra-rare Pet Widget performance issue
* Fix Aspect of the Leech tier 3 not working with Teleport Overlays
* Fix some spelling errors

## What's Changed
* Add sound selection menu by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/2090
* Add poison and wither effect to health bar by @WilliamTTran in https://github.com/SkyblockerMod/Skyblocker/pull/2242
* some Mythological Ritual fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2265
* Improve action bar parsing (& handle crop fever) by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2241
* don't save equipment async on game close by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2264
* 26.1 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2255
* Add Sanctuary 1x1 by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2269
* nothing to see here part 3 by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2257
* Fix a bunch of FlexibleItemStack issues by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2272
* Fix Item Tests & Config Data Fix 1 by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2274
* Remove expired hoppity eggs on lobby join by @WilliamTTran in https://github.com/SkyblockerMod/Skyblocker/pull/2246
* Separate Recipe Book Config Option by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2277
* Speed Preset Screen Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2276
* Fix Enchanted Book Names From Lore by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2283
* Improve AH menu detection in the QuickNavigation feature :3 by @RagingEnby in https://github.com/SkyblockerMod/Skyblocker/pull/2284
* 0.24.3 Update Stuff by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2280
* Fix Constants Test again by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2285
* Update Cultivating level thresholds by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/2290
* Fix Recipes With Large Stack Sizes Not Working by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2287
* Add Support for Price Tooltips in Experimentation RNG Meter Menu by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2291
* Fix capitalization of SkyBlock by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2281
* Increase accuracy of absorption health by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2282
* Fix Value Breakdown by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2294
* add activation radius config by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2299
* Add Epic Aspect of the Leech to Teleport Overlay by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2295
* Increase Max Length of Some Item Edit Boxes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2297
* much cooler and awesomer event notifications by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2210
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2261

## New Contributors
* @RagingEnby made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2284

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.2.0+1.21.11...v6.3.0+26.1.1

___

# Release 6.2.0

## Highlight
* Add Animated and Static Dye Selection in /skyblocker custom
* Add Pelt Animal Glow
* Add Dungeon Rare Room Alerts
  * Shows a message on the screen when Trinity, Tomioka, or Duncan are discovered.
  * (Individually configurable)
* Add an option to highlight Stereo Harmony vinyl pests separately
* Add opacity option for Builder's Wand and Ruler preview
* Improve Farming config category organization
* Fix Carnival features not working
* Fix some enchanted books not showing Price Tooltips in the Bazaar
* Fix Event Notifications not saving properly
* Fix Fishing Hud Bobber Timer not clearing sometimes
* Fix Pickobulus not showing in the Great Glacite Lake
* Fix various Craft Price Tooltip issues
* Fix Chocolate Egg Waypoints not hiding sometimes if already found
* Fix Event Toasts showing after an event ends if the game was minimized
* Fix Mayor Jerry Event Toast
* Fix Sweep Details HUD not showing in the Foraging Camp
* Fix Farming HUD BPS with Cactus Knife Mk.2 and Mk.3

## What's Changed
* Enable sweep details widget in foraging camp by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/2187
* Fix Carnival Features by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2190
* Fix WS Connection Error Message by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2191
* fix: Handle enchantment book ids in bazaar by @WilliamTTran in https://github.com/SkyblockerMod/Skyblocker/pull/2197
* Change Dragon's Lair Color by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2200
* rename Component to Element by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2199
* Add option for Stereo Harmony to color pests differently by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2125
* Show hover highlight & pest outline in empty garden widget slots by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2121
* Update .editorconfig by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2142
* Fix Event Notifications Default Reminders Not Saving by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2209
* Clear bobber timer when switching servers by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2205
* Fix Mayor Jerry Event Notifications by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2160
* Change VacuumCache to ScreenEvents#remove by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2204
* Accessory helper bugfix by @Ownwn in https://github.com/SkyblockerMod/Skyblocker/pull/2207
* Add Dye Color Selection by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2213
* add opacity option to builders wand preview by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2094
* Fix pickob not appearing in glacite lake by @WilliamTTran in https://github.com/SkyblockerMod/Skyblocker/pull/2220
* Fix Two Minor Issues by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2225
* Minor Farming Hud Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2223
* Add pelt animal glow by @CornerMercury in https://github.com/SkyblockerMod/Skyblocker/pull/2202
* Adds /dn command by @Beast9265 in https://github.com/SkyblockerMod/Skyblocker/pull/2201
* Remove fishing bobber timer after swapping to non-rod item by @WilliamTTran in https://github.com/SkyblockerMod/Skyblocker/pull/2218
* Fix stealing cursor forever by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2233
* Fix Various Craft Price Tooltip Issues by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2230
* Fix API Id for Renamed Enchanted Books by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2221
* Revert "Temporary migration from some hysky redirects" by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2238
* Remove Jank BlocksMixin by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2244
* Bump dependency versions by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2245
* Remove waypoints for already found eggs by @WilliamTTran in https://github.com/SkyblockerMod/Skyblocker/pull/2243
* Adjust spacing and padding in SkillsPage layout by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/2250
* Revamp Farming Config Category by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2208
* Fix Quick Nav Button 12 by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2251
* Hide event toasts after event end by @WilliamTTran in https://github.com/SkyblockerMod/Skyblocker/pull/2219
* Trinity/Other Rare Rooms Alert by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2231
* More Compatible Way To Hide Chest Names by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2259
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2186

## New Contributors
* @WilliamTTran made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2197
* @CornerMercury made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2202
* @Beast9265 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2201

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.1.1+1.21.11...v6.2.0+1.21.11

___

# Release 6.1.1

## Highlight
* Add Xalx Crystal Hollows waypoint
* Optimize Sven Pup name tag hiding
* Fix Dungeon Chest Profit not working
* Fix Museum Overlay not working
* Fix Client side mining animations not working
* Fix Corpse Profit Tracker not accounting for newer items
* Fix End Stone Protector location being outdated
* Fix being able to drop protected items in dungeon secret chests
* Fix some settings in `/skyblocker hud` not saving properly

## What's Changed
* Fix Museum Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2174
* Fix End Stone Protector Location by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2181
* Add new items for Corpse Profit Tracker by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2183
* Add Xalx CH Waypoint by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2164

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.1.0+1.21.11...v6.1.1+1.21.11

___

# Release 6.1.0

## Highlight
* Various fixes for the 0.24.2 SkyBlock update
* Add MP Calculation in the Profile Viewer
* Remove 1.8 Lever, Cactus, and Mushroom Hitboxes
* Improve Fire Freeze Staff Timer
    * The timer should now be more accurate during server lag
* Improve the Museum resync failure messages 
* Fix some plot icons not saving correctly for the Garden Plots Widget
* Fix Bazaar/NPC Price Tooltips not counting compost correctly in the Composter
* Fix Sweep Details not being hidden in the Garden
* Fix the Profile Viewer sometimes getting stuck loading when an error occurs
* Fix Museum donatable items sometimes showing multiple times

## What's Changed
* Add workflow option to not modify mod version by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2145
* Minor PV Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2150
* Add MP to PV by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2151
* The start of the journey towards Profile Viewer v2 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2156
* Profile Viewer v2: Page & Widget/UI by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/2162
* Handle sweep details in unclean garden plots by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2147
* Fix Egg Finder not being disabled properly by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2158
* Use getPartialOrThrow() for CH Waypoints by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2159
* Minor Room Preview Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2153
* Fix Some Plot Icons Not Saving Correctly by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2152
* Small Config Grammar Fix by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2163
* Check for item count in composter for NPC/bazaar prices by @GrowlingGrizzly in https://github.com/SkyblockerMod/Skyblocker/pull/2165
* pv2 layout based suggestion by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2168
* Use Server Ticks for the Fire Freeze Staff Timer by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2052
* Improve Museum Resync Feedback + Other Museum Stuff by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2140
* 0.24.2 Update Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2170

## New Contributors
* @GrowlingGrizzly made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2165

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.0.3+1.21.11...v6.1.0+1.21.11

___

# Release 6.0.3

## Highlight
 * Rework Update Notifications system
   * Add prompt to configure new updates after installing them
   * Add better algorithm for determining which version a user should update to
   * Fix update notifications not working
 * Add Disable All button to the config
   * Opens a prompt where you can disable all of Skyblocker's features after waiting 10 seconds
 * Fix Accessory Helper loading issues
 * Fix greyscale fonts not rendering properly in in-world text
 * Fix Pickobulus helper working on Private Islands
 * Fix Pickobulus widget not updating if the helper is disabled
 * Fix Smooth AOTE crash
 * Fix empty tab list widgets appearing
 * Fix Mirrorverse waypoints being visible from the Château
 * Fix NEU Repo Scheduler errors

## What's Changed
* Fix NEURepoManager Scheduler Errors by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2127
* Accessory helper loading changes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2130
* Fix smooth aote bug by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/2131
* still update pickobulus widget even if helper is disabled by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2134
* fix grayscale fonts not rendering properly in in-world text by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2133
* Hide mirrorverse waypoints when outside of the mirrorverse by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2139
* Hide tab list widgets that have no content by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2137
* Hide Pickobulus Helper on Private Island by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2143

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.0.2+1.21.11...v6.0.3+1.21.11

___

# Release 6.0.2

## Highlight
 * Add Pumpkin option for Custom Plot Icons
 * Add loading text for the Accessory Helper
 * Fix Rift talismans showing in the Accessory Helper
 * Fix block break predictions not working
 * Fix Garden Plots Widget not using slot highlight textures
 * Fix Garden Plots Widget magnifying glass panes when hovering
 * Fix button border being hard coded with PV buttons
 * Fix NPE with Wiki Lookups
 * Fix slot range with Choose Pet Level Slot Text Adder
 * Fix widget list scroll not resetting sometimes
 * Fix ordering of Slayers config options
 * Fix ambiguous wording with the Raw Craft Cost options

## What's Changed
* Change some configs by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/2100
* Move border in /pv buttons to sprites by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2101
* accessory helper changes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2105
* fix NPE in wiki lookup by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2114
* hide rift talismans from accessory helper by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2118
* Fix Slot Range for Choose Pet Level Adder by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2117
* Fix Widgets List scroll not resetting sometimes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2116
* Add Pumpkin option for Custom Plot Icon by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2115
* fix block break prediction by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2106
* Less ambiguous wording in crafting tooltip option by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2109
* fix GardenPlotsWidget issues that make eljay slightly upset by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2119

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.0.1+1.21.11...v6.0.2+1.21.11

___

# Release 6.0.1

## Highlight
* Fix Item Customization not updating until the menu is reopened
* Fix Search Overlay History not being removed until the menu is reopened
* Update default Quick Navigation AH and BZ UI Titles

## What's Changed
* Fix AH & bazaar quick navigation regexes for co-op players by @LJNeon in https://github.com/SkyblockerMod/Skyblocker/pull/2098

## New Contributors
* @LJNeon made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/2098

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.0.0+1.21.11...v6.0.1+1.21.11

___

# Release 6.0.0

## Highlight
* Add Accessory Helper
* Add Client Side Mining Animations
* Add Custom Plot Icons for the Garden Plot Widgets
    * Allows changing plot icons to be any crop.
* Add Garden Chip Level Slot Text
* Add a command to remove visitors from Visitor Helper
  * `/skyblocker garden visitor remove <visitorName>`
  * `/skyblocker garden visitor removeAll`
* Add "Show Toast" option for Chat Filters
* Add Adaptive Dungeon Waypoint Box Sizes
    * When enabled, the waypoints vary in size depending on type.
* Add Config Patching
* Improve Widget Configuration Screen
  * Note: `/widgets` and `/tab` will now open the default Hypixel menu,
  * Only `/skyblocker hud` will open this screen now!
  * Fix scroll resetting when moving or selecting widgets
  * Add "Reset" and "Reset All" buttons
  * Allow clicking on widgets to select and move them
    * Because of how the Hypixel menu works, you may have to click multiple times. 
    * If this happens, it is shown in a toast message.
* Improve mod compatibility with custom name tags
* Improve Water Board One-Flow Solver
    * The timers should now be more accurate during server lag
* Improve slayer features
  * Add a toggle for alerting on other player's minibosses
  * Add highlighting for unclaimed slayer level rewards
  * Add a toggle for muting blazes, wolves, and spiders
  * Add a toggle for hiding Sven Pup nametags
  * Add chat filters for some slayer chat messages
  * Fix slayer boss detection
* Improve accuracy for Farming HUD's Block Breaks and Farming XP metrics
* Fix Bazaar Price Tooltip not working for Essences
* Fix "Confirm Command Execution" Popup on some commands
* Fix Powder Mining Tracker HUD not clearing with the command
* Fix Config option grammar
* Fix Visitor Helper showing with no visitors
* Fix some items not showing properly in Museum Search Overlay
* Fix Spirit Pet not working for Croesus Profit
* Update Crypt and Super Tall fairy souls

## What's Changed
* Chip level slot text by @ADON15c in https://github.com/SkyblockerMod/Skyblocker/pull/2032
* Fix Room Preview Scheduler warning by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2036
* Add config game test by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1925
* Fix Price Tooltip for Essences by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2035
* Small Room Preview Fix by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2040
* Fix Powder Mining Tracker HUD not clearing with the command by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2044
* oops by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2048
* Add Kuudra Tentacle in Croesus Profit by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2053
* Item Ability API by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1941
* Chat Rules Fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1195
* Rename Silverfish to Ice Path by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2046
* Improve mod compatibility with custom name tags by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/2050
* status bar fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2065
* Fix Confirm Command Execution Popup by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2067
* Update Crypt & Super Tall Fairy Soul Waypoints by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2060
* Use Server Ticks for Waterboard One Flow Solver by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2045
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2064
* Slayers Fixes and new Features by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1932
* More Farming Stuff by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2066
* Widgets Screen Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2011
* Fix "Waiting For Server" Text Showing With No Handler by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2083
* Fix Farming Tools in Museum Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2082
* Remove Fancy AH Escape Override by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2080
* add "show toast" to chat filters by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2079
* backup file if it fails to load in JsonData by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2049
* custom plot icons in GardenPlotsWidget by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2075
* Minor Fancy AH Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2085
* Accessory helper by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1889
* Client side mining animations  by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1959
* Fix Search Overlay History Not Saving by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2096
* Fix Title Container Not Saving by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2095
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/2076

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.0.0-beta.2+1.21.11...v6.0.0+1.21.11

___

# Release 6.0.0 (Beta #2)

## Highlight
* Add an option to hide room checkmarks on the Dungeon Map
* Add Room Label Types
    * Can pick between Room Name, Secrets Found, and Both
* Add Dungeon Room Preview
    * Allows you to view the *skeleton* of a room in singleplayer
    * Useful for adding and adjusting secret waypoints
    * Try it out with `/skyblocker dungeons preview loadRoom <type> <roomName>`
* Add Status Bars in the Rift
* Add Goldor Tasks HUD
* Add Hunting Toolkit Indicator
* Add Rosewater Flask evolution slot text
* Add evolution item progress tooltip
* Add some missing tooltips/descriptions
* Update compact damage precision option
    * If you changed this after Beta #1, you will have to set it again!
* Improve resourcepack compatibility for Fancy AH textures
* Fix Bazaar Price tooltip for Enchanted Books in Superpairs
* Fix command key inputs being bound to control for Mac users on 1.21.11
* Fix score fluctuating after blood room is completed
* Fix the action bar moving with Beta #1
* Fix search text not showing in Fancy AH
* Fix Rose Dragon max level in AH Search Overlay
* Fix clicks being blocked incorrectly in Ultrasequencer if the first item is clicked too early
* Fix a rare crash with room matching
* Fix Treasure Hunter waypoint message
* Fix some grammar mistakes
* Fix the labels for formatting buttons on the Rename Item screen on 1.21.11
* Remove Dicer Filter

## What's Changed
* Forwardport some changes + Fix WaypointsTest by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2006
* Fix Price Tooltip for Enchanted Books by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1945
* Move calls in check block to main thread by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1946
* Hunting Toolkit Indicator by @ADON15c in https://github.com/SkyblockerMod/Skyblocker/pull/1963
* Goldor Tasks Hud by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1872
* Fix search text not showing in Fancy AH by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2016
* Fix Action Bar Moving by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2010
* Add some missing tooltips/descriptions by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2002
* Add rosewater flask growth stage slot text by @ADON15c in https://github.com/SkyblockerMod/Skyblocker/pull/2012
* Fix Rose Dragon max level for Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2017
* Fix Treasure Hunter waypoint message by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2018
* Dungeon Room Preview by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2004
* Fancy ah texture changes + some refactors by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2015
* Evolution item progress tooltip by @ADON15c in https://github.com/SkyblockerMod/Skyblocker/pull/2013
* Don't hide the checkmarks of unmatched rooms by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2023
* fix lasso hud by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/2022
* Fix CustomizeNameWidget Formatting Buttons  by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2021
* Delay Blood Room Completion for Score Calculation by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2014
* Rename Compact Damage Field by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2024
* Add Room Label Types by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2025
* Bring back duration controller by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/2020
* Fix Fancy AH high_hover by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2027
* Remove Dicer Filter by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/2008
* Early clicks in Ultrasequencer can count when the mod thinks it doesn't by @Kazzyyyyyyyy in https://github.com/SkyblockerMod/Skyblocker/pull/1977
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1974
* allow status bars to display in the rift by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1957
* don't read dungeon files from other namespaces by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2029
* (rift status bars) round hearts to nearest 0.5 and add option to show HP by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/2030

## New Contributors
* @Kazzyyyyyyyy made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1977

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v6.0.0-beta.1+1.21.11...v6.0.0-beta.2+1.21.11

___

# Release 6.0.0 (Beta #1)

## Highlight
* Update to 1.21.11
* Improve Dungeon Map Look
  * New background blur and outline options
* Improve Compact Damage
  * Precision is now based on significant digits instead of decimal places
* Add '/skyblocker credits' screen
* Add Radial Menus
* Add Vanilla Style Mana Bar
* Add abbreviation for the Crop Fever ultimate enchantment
* Add support for item overlays from newer versions
* Add support for commas in calculator
* Adjust various config option descriptions
* Make bounding box movement smoother
* Make room labels red for failed puzzles
* Fix dye drop special effects not working
* Fix certain Sea Creatures not being detected
* Fix Shard Sell Price not showing when having more than 999

## What's Changed
* 1.21.11 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1927
* The Great Mojmap Switch by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1933
* fix indentation in mixins json by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1936
* Add abbreviation for crop fever ult enchant by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1967
* Add descriptions to Teleport Overlay Options by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1968
* Remove formatting code by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1969
* Fix parse separators in shard number by @layou233 in https://github.com/SkyblockerMod/Skyblocker/pull/1972
* Add Radial Menus for Inventory Guis by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1566
* use ofEntries method from fastutil update by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1965
* Change Compact Damage precision to signify significant digits, not digits after the decimal by @InspectorBoat in https://github.com/SkyblockerMod/Skyblocker/pull/1978
* Fix Stereo Harmony Helper not working with SkyHanni by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1980
* Update Dye Drop Pattern by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1981
* Improve searchability of Mythological Ritual Helper by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/1987
* Lerp bounding boxes by @InspectorBoat in https://github.com/SkyblockerMod/Skyblocker/pull/1990
* orange by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1998
* Room Checkmark State Enum by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1997

## New Contributors
* @InspectorBoat made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1978

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.11.0+1.21.10...v6.0.0-beta.1+1.21.11

___

# Release 5.11.0

## Highlight
* Add support for new Garden tools and crops
* Greatly improve Chat Rules
  * Output messages can now show as toast notifications
  * Output messages are now separate from the replacement message
  * Formatting in output messages now shows in the preview
  * All existing chat rules will carry over, but some may need to be changed.
  * Chat Rules can now be accessed with `/skyblocker chatRules`
* Add special effects for rare slayer items
* Add an option to hide Pickobulus Helper when Pickobulus is on cooldown
* Add a separate option for the Pickobulus Hud Widget
* Add a separate toggle for Enchantment Abbreviations
* Update Minion Quiz Question Answer
* Update Enchantment Abbreviations
* Fix Sacks Item Value
* Fix Pickobulus Helper not working in Glacite Mineshafts
* Fix Special Zealot glow lag
* Fix Barrier placeholders not showing the proper item name
* Fix Dungeons special effects not showing sometimes on items from Croesus
* Use Fabric Events for Fancy Status Bars
  * Fixes a mod compatibility issue

## What's Changed
* Fix Sacks Item Value by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1935
* Pickobulus fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1937
* Zealot lag fix by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1939
* Pickobulus HUD Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1950
* Refresh SearchableGridWidget scroll when searching by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1953
* 0.24.0 Farming Stuff by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1948
* Build Beta on Push For Backport Branches by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1952
* Fix Barrier Placeholders by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1949
* use HudElementRegistry instead of mixins by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1954
* Update enchantment abbreviations pt. 2 by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1947
* Separate Enchantment Level and Abbreviation Adders by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1956
* hide empty quick craft slots by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1931
* Minor Farming Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1955
* Add rosewater flask by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1960
* annotate ItemStackMixin and reset fields on component change by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1958
* missing farming tools by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1962
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1951
* Chat rules improvements by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1829
* Update DungeonsSpecialEffects.java by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1943


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.10.0+1.21.10...v5.11.0+1.21.10

___

# Release 5.10.0

## Highlight
* Add Room and Secret Syncing
  * Rooms opened and secrets found by other players will sync to everybody in the run with Skyblocker.
* Add Item Value Breakdown Popup
  * Press I while hovering over an item to view a breakdown of its value.
* Add Anvil Helper
* Add Pickobulus Helper
* Add support for Greenhouse crops
* Improve Etherwarp Teleport Overlay
* Update Enchant Abbreviations
* Fix Inventory Search bugs
* Fix Redstone Key Secrets
* Fix Trap Room names
* Fix Slayer XP Buff perk not stacking with Aura's Work Smarter perk
* Fix Moby Duck not being a protected consumable
* Fix rarely saving original item names as custom names
* Fix Null Pointer Exception with PlainTextComponents
* Fix Builder's Wand Block Preview Bug

## What's Changed
* Avoid Star Imports .editorconfig by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1902
* Minor Config Description Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1908
* Fix builder wand block preview bug by @TheTerrariaGuy in https://github.com/SkyblockerMod/Skyblocker/pull/1897
* More Mayor Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1903
* do not save original item name as a custom name by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1909
* Cache lore strings by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1893
* Account for Slayer XP Buff Minister Perk by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1913
* value breakdown popup by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1793
* Add anvil helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1916
* Redstone Key Secret Fix by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1891
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1898
* rename keybind translation keys by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1905
* Add greenhouse crops by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/1921
* Inventory Search Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1918
* Update enchantment abbreviations by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1917
* Use Chest Animation For Chest Secret Detection by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1873
* Slightly Improve Etherwarp Teleport Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1662
* Structure Template <-> Skeleton File Converter by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1675
* Add Dungeon Secret Sync over WS by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1874
* Add Pickobulus Helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1894
* Rename Trap Rooms by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1928
* Fix some Null warnings in Dungeon package by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1911
* Fix null pointer exception when PlainTextComponent constructors are called with null text. by @Nengyi-Jonathan-Jiang in https://github.com/SkyblockerMod/Skyblocker/pull/1929

## New Contributors
* @TheTerrariaGuy made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1897
* @Nengyi-Jonathan-Jiang made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1929

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.9.1+1.21.10...v5.10.0+1.21.10
___

# Release 5.9.1

## Highlight
* Add support for Aura's 50% slayer exp buff
* Add support for Refraction's EZPZ perk
* Update default Quick Navigation Wardrobe UI Title
* Update abbreviation for Corruption enchant
* Fix party notes being cut off sometimes in Fancy Party Finder
* Fix selection not working on Chat Rules config screen

## What's Changed
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1848
* Sort English localization file by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1757
* Update Wardrobe Menu Regex In Quick Nav Config by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1863
* Add DUNGEON_ENDED event by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1865
* Improve Waypoint Type Descriptions by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1867
* Adjust abbreviation for Corruption enchantment by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/1871
* More Fancy Party Finder Fixes  by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1879
* Remove PROFILE_INIT event by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1866
* Minor Chat Rules Screen Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1868
* Add Aura's Slayer EXP Buff by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1877
* Add Friendly Names to All Locations by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1892

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.9.0+1.21.10...v5.9.1+1.21.10
___

# Release 5.9.0

## Highlight
* Update to 1.21.10
* Add an improved waypoint screen
* Add Hoppity's Hunt Egg Waypoint Sharing
  * Egg locations are now shared between players with this feature enabled
* Add Room Name Labels on the Dungeon Map
* Add Arrow Align Device Solver
* Add Target Practice Device Solver
* Add more customization
  * Item Model & Armor Model can now be changed
  * Animated Player Head textures
  * Enchantment Glint Override
  * Improved customization screen
* Add Kuudra Chest Profit Calculator
* Add JEI Support
* Add Cursor Changing on Screens to match 1.21.10 Vanilla
* Add an option to always show corpse profit text in English
* Add support for Galatea Sea Creatures
* Add Quadrillion to Sign Calculator
* Add a way to update Zealot kills from the Bestiary
* Add an option to only highlight donated items in Salvage Helper
* Add support for new attribute shards by using the NEU Repo
* Add a description for the Drill Fuel config option
* Add a command to quickly search the config (MoulConfig only)
  * /skyblocker config (search text)
* Add REI support for the Museum Overlay
* Improve Smooth AOTE/Teleport Overlay when sneaking
* Improve lever highlight size on Lights On Device Solver
* Fix text in the world not rendering properly with Caxton
* Fix Enchanted Book Names in Search Overlay
* Fix Ice Fill Solver lag
* Fix Sign Calculator showing on the Bestiary search sign
* Fix some items not being detected for Corpse Profit
* Fix found Fairy Souls being reset when Fairy Souls are moved
* Fix various issues with the Widget Configuration Screen
* Fix Vampire Slayer XP being incorrect
* Fix Chronomatron solver when using Firmament
* Fix End Hud "Kills Since Last Eye" not being reset sometimes
* Fix Dungeon Score messages showing in Sent Chat History
* Fix block break progress resetting with Custom Durability Bar
* Fix Zombie names for Dojo Discipline Test helper
* Fix Hud Widgets getting stuck off-screen
* Fix Title Resizing Issues in the Title Container Config Screen
* Fix Mythological Ritual Network Protocol Error Disconnect
* Fix shards in Croesus Profit
* Fix the location for Emissary Eliza in the Dwarven Mines
* Fix Mangrove Equipment name in Museum Search Overlay
* Fix dropdown widgets not being prominent enough
* Fix Dungeons Preview Tab not working when in Dungeons
* Fix Croesus Profit & Chest Value
* Fix Mythological Ritual Waypoints
* Fix Wardrobe Keybinds

## What's Changed
* F7 Arrow Align Solver by @layou233 in https://github.com/SkyblockerMod/Skyblocker/pull/1754
* Add checkstyle whitespace around by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1761
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1756
* Customization screen shenanigans by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1655
* Caxton compat the sequel by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1766
* Fix Enchanted Book Names in Search Overlay  by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1767
* Fix ice fill solver by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1768
* Exclude Sign Calculator from Bestiary Search by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1770
* Improve smooth AOTE/ overlay when sneeking by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1769
* Various mining related fixes by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/1724
* Add Galatea Sea Creature by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1775
* Fix unknown found fairy soul locations resetting other found fairy souls by @rafern in https://github.com/SkyblockerMod/Skyblocker/pull/1780
* Update Zealot Kills from Bestiary by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1771
* Tab HUD Config Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1786
* Add Q to Calculator.java by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1779
* Fix vampire slayer xp per tier by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1794
* Widget Configuration Screen Fixes/Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1797
* Salvage Helper - Add Option to Only Highlight Donated Items by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1791
* Fix Chronomatron Solver by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1796
* End Stats Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1799
* Don't Put Dungeon Messages in Sent Chat History by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1801
* Fix Scrolling in Widgets Config Screen by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1804
* avoid changing the item's data for custom durability bar by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1798
* fix dojo bug by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1805
* Very Minor Mythological Ritual Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1788
* Fix Croesus Helper / Profit by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1778
* Fix potential crash in Croesus Profit by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1806
* Fix Dungeon Chest Value by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1808
* quick widget fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1812
* Limit Title Size in Title Container Config Screen by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1813
* Fix Mythological Ritual NPE by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1816
* Switch to NEU Repo for Attribute Shards by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1818
* Add a description for Drill Fuel config option by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1814
* Fix Mythological Ritual Helper Again by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1820
* waypoints screen improvements by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1684
* 1.21.9/1.21.10 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1815
* Split Dungeon Secrets by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1661
* Hoppity Waypoints over WS by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1719
* New Location For Eliza Emissary by @jadencodes in https://github.com/SkyblockerMod/Skyblocker/pull/1824
* Show Room Names on the Dungeon Map by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1782
* Add Config Search Command by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1785
* Fix Mangrove Equipment Showing as Mangrove Armor by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1831
* Add Matching for Mini Boss Rooms by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1833
* Make Dropdown Widget More Obvious by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1828
* Hopefully Fix Dungeons Loading Issue by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1837
* Dungeon Preview Tab Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1834
* Undo StringUtils Removals by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1839
* Add REI Focused Stack Provider by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1594
* Fix Widget Reordering on 1.21.10 by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1840
* Add a Config Search Tag for New Features by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1843
* Config Backup Screen Fixes for 1.21.10 by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1845
* Fix Wardrobe Keybinds After 3rd Page Update by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1846

## New Contributors
* @rafern made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1780

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.8.0...v5.9.0+1.21.10
___
# Release 5.8.0

## Highlight
* Improve Dungeons item secret detection
* Add New /call features:
    * Add prompts for calling Trevor, Maddox, and Queen Mismyla
    * Add recall prompt for failed calls due to "bad signal"
    * Add /call NPC name autocomplete
* Add Shortcut Key Combos
* Add Iris shader support
* Add bazaar order tracker
* Add Builder's wand preview
* Add support for NPC Shop Recipes in REI
* Add support for Pet items and calendar events to Wiki Lookup
* Add an item selector for Quick Navigation buttons
* Add Coralot & Shellwise Highlights
* Add Regex capture group support for Chat Rules
* Add 1.8 Cactus Hitbox
* Add Name Sorting option to Player List tab widget
* Add support for Search Overlay in the Museum
* Make sweep overlay more accurate on Galatea
* Add correct axe preview in Sweep Details Widget for Hub/The Park
* Improve Config Backup Preview
* Improve chronomatron solver
* Add disabled slot texture in Personal Deletor/Compactor preview
* Reduce item repository initial download size
* Add highlighting for the correct answer buttons in Quiz puzzle room
* Add Lasso Hud for hunting on Galatea
* Add true quiver count
* Add support for End Stone sword ability in Compact Damage
* Add responsive mode for Smooth AOTE
* Add mana estimation for Status Bars
* Add Chat Waypoints dedicated option and shareCoords alias
* Add a double click option for Quick Navigation buttons
* Update dungeon crypts message config text to reflect the new default
* Update line width in Waterboard Puzzle to match Vanilla and other Features
* Change progress percentage on hud widgets to show 2 decimal places.
* Change slot lock default style
* Change halfBarColor to FFFF00
* Change item rarity iteration order
* Fix item background color not updating when the rarity changes
* Fix a freeze when purchasing with Fancy AH enabled
* Fix REI items being added outside SkyBlock
* Fix Melon not being recognized after latest SkyBlock update
* Fix the Item Pickup Widget showing Quiver arrows and the SkyBlock Menu
* Fix the Recipe Book not moving with other mods
* Fix a crash with the Garden Plots Widget when using SkyHanni
* Fix input calculator power operator right associativity
* Fix the party leader always being wrong in Fancy Party Finder
* Fix Blaze Puzzle and Guardian Health Text not working with Custom Health Bars enabled
* Fix items failing to load if they have invalid formatting styles.
* Fix being kicked to limbo when clicking a plot widget with a custom icon from SkyHanni
* Fix being able to auction protected items in some cases
* Fix WebSocket Waypoint message spam when joining the Crystal Hollows
* Fix Sign/Input calculator showing up on some search signs
* Fix Sea Creature Tracker double hook not working with SkyHanni
* Fix item count in the Gemstones Sack
* Fix Pest Highlighter for Melon Slice
* Fix ModernUI compatibility
* Fix Don't show Seen Waypoints through walls
* Fix Dungeon Profit Calculator for Scarf & Thorn shards
* Fix Skin Transparency
* Fix QuickNav buttons being tab navigable
* Fix Bestiary Regex
* Remove 1.8 Farmland hitbox feature

## What's Changed
* Update item secrets detection by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1624
* Use disable slot texture by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1637
* Change halfBarColor to FFFF00 by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1628
* Add Call Trevor Prompt by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1625
* Add Call Maddox Prompts by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1630
* Add Call Mismyla Prompt by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1631
* Shortcut keybind combos by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1633
* Fix Bestiary Regex by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1642
* Fix: Setting Tooltip error by @Fyelne in https://github.com/SkyblockerMod/Skyblocker/pull/1654
* [Feat] Wiki Lookup refactor by @SteveKunG in https://github.com/SkyblockerMod/Skyblocker/pull/1559
* Fix AH Popup Freeze by @ninjaguardian in https://github.com/SkyblockerMod/Skyblocker/pull/1481
* Update config backup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1663
* Pickup widget ignore skyblock menu and quiver slot by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1667
* Do shallow clone for NEU repo by @layou233 in https://github.com/SkyblockerMod/Skyblocker/pull/1644
* use vanilla methods in recipe book for mod compatibility by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1668
* Remove Daedalus Axe from Farming Tools by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1676
* Update Spider's Den Relic Position by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1678
* Highlight the Answer Block in Quiz Puzzle Room by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1612
* lasso hud by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1664
* Improved chronomatron solver by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1666
* Fix Cactus Knife Blocks per Second in Farming Hud by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1677
* Remove Buttons Room Prince Waypoint by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1681
* fix rendering order of status bars by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1692
* Calculator improvements by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1671
* add waypoint type config to ender node helper by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1685
* getrdhytfyifuyufuk by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1693
* fix immutable list problem by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1695
* Fix location check for Lasso Hud by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1696
* add iris shader support to renderpipelines by @MicrocontrollersDev in https://github.com/SkyblockerMod/Skyblocker/pull/1691
* Make various icons on tablist widgets work with custom resource packs by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/1649
* Add bazaar order tracker by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1670
* Fix protected item dropping in dungeon by @layou233 in https://github.com/SkyblockerMod/Skyblocker/pull/1683
* Builder's wand preview by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1690
* Dungeon Chest Profit Changes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1694
* Fix Fancy AH not showing for some searches by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1698
* Add support for NPC Shop Recipes in REI by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1700
* Dungeons Stuff by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1702
* Fix item count in the Gemstones Sack by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1705
* Fix Compact Damage for Tarantula Armor Ability by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1709
* Fix potential crash in GardenPlotsWidget by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/1714
* Update dungeonCryptsMessageThreshold.@Tooltip by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1711
* Fix Party Leader being wrong in Fancy Party Finder by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1715
* Don't modify certain mob names in Dungeons when using Custom Health Bars by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1716
* Fix Pest Highlighter for Melon Slice by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/1717
* Update WaterboardOneFlow.java by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1718
* Makes progress components two decimals by @jadencodes in https://github.com/SkyblockerMod/Skyblocker/pull/1726
* Handle invalid Formatting style in NEU Repo item by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1669
* Strip formatting from Plot Names for the Garden Plots Widget by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1721
* Fix/protected item quick auction by @thqnhz in https://github.com/SkyblockerMod/Skyblocker/pull/1733
* Condense Crystal Hollows WebSocket Waypoints Initial Messages by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1708
* Exclude certain search signs from showing Input Calculator by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1731
* Refactor to use ItemStack.getUuid instead of ItemUtils.getItemUuid by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1734
* show true quiver count by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1331
* save on file size 😎  by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1736
* Compact Damage Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1735
* Fix ModernUI compatibility by @layou233 in https://github.com/SkyblockerMod/Skyblocker/pull/1730
* Responsive smooth AOTE by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1587
* estimated mana by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1732
* Replace ChatEvents with Fabric's ALLOW_GAME event by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1737
* Update en_us.json by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1738
* Dungeon Map: Fix self marker not showing if fancy map is off by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1741
* [Alpha] Add New Tic-Tac-Toe Room by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1653
* Revert "[Alpha] Add New Tic-Tac-Toe Room" by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1746
* Don't show Seen Waypoints through walls by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1747
* Add a config option for Math Teacher Helper by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1750
* Fix Dungeon Profit Calculator for Scarf & Thorn shards by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1751
* Quick Nav: Add "Require Double Click" option by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1680

## New Contributors
* @Fyelne made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1654
* @MicrocontrollersDev made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1691
* @jadencodes made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1726

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.7.0...v5.8.0
___
# Release 5.7.0

## Highlight
 - Updated to 1.21.6-1.21.8
 - Add Dungeon Prince Features
    - Prince Score Calculation & Message
    - Prince Waypoints
 - Add Leap Overlay Features
    - Spirit Leap Keybinds
    - Leap messages
 - Dungeon Score Fixes & More Secret Waypoint Fixes
 - Simplified Teleport Maze Solver
 - Hide Wrong Items in Terminal Solvers
 - Add Museum HUD
    - Shows you what items you need to complete the museum.
    - Has customizable filtering.
 - Add Keybind Shortcuts
    - Visit `/skyblocker shortcuts` to create some!
 - Add back Event Notifications Config
    - Requires YACL to add/remove entries, editing existing entries is universally available.
 - Add Gyrokinetic Wand Overlay
 - Add Dungeonbreaker Filters
 - Add Tree Break Progress HUD
 - Add Sweep Details HUD
 - Add Config Backups
 - Add Glowing Mushroom Highlighter
 - Add ability to move Powder Mining Tracker Widget
 - Add ability to move Visitor Helper
 - Add Sellable Dungeon Items Highlighter
 - Add REI collapsible entries
 - Add fallback for missing recipe ingredients
 - Add support for Gardening Hoes to Mouse Lock
 - Remove customizability for Mimic Messages
    - Allowing them to be customized makes detecting them impossible.
 - Remove background blur for Fancy Party Finder
 - Ice Fill Solver Optimizations (3x faster)
 - Backpack Preview Optimizations
 - Change Price Refresh keybind to command
 - Improve Teleport Overlay & Smooth AOTE
 - Improve consistency of solver rendering
 - Improve Tuner Solver searchability
 - Fix Attribute Shard detection for price tooltips
 - Fix Fishing HUD not working
 - Fix Hide Soulweaver Skulls not working
 - Fix terminal click blocking not respecting mouse buttons for Change All to Same Colour
 - Fix dungeon teammate detection issues
 - Fix museum donation tooltip false positives
 - Fix Skyblock Info Display interfering with recipe quantities in REI
 - Fix enchantment books in REI
 - Fix tooltip compatibility with Firmament's REI
 - Fix Caxton compatibility with Fancy Bars text
 - Fix Chat Rules tolerating invalid regexes
 - Fix Garden Plots Widget bugs
 - Fix crash when pets have missing data
 - Fix crash with Mania Indicator
 - Fix rare scheduler crash
 - Fix outdated enchantment abbreviations
 - Fix some Slot Text adders working on unintended items
 - Fix missing option for Attribute Level Helper
 - Fix mission option for Evolving Items Slot Text
 - Fix translation string placeholders with Lunar Client
 - Fix missing translation strings

## What's Changed
* Add missing strings for Item Pickup Widget by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1550
* feat: Option for Evolving Items and New Year Cake Slot Text by @jani270 in https://github.com/SkyblockerMod/Skyblocker/pull/1546
* Gyro wand radius overlay by @617excelle in https://github.com/SkyblockerMod/Skyblocker/pull/1317
* Add Tree Break Progress HUD by @DaysSky in https://github.com/SkyblockerMod/Skyblocker/pull/1403
* 1.21.6-1.21.8 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1518
* Fix Garden Plots Widget tooltips being offset (on 1.21.6+) by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1557
* Fix Garden Plots Widget text not showing (on 1.21.6+) by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1558
* fix tooltip adders not working on firmament's REI by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1551
* Disable Chat Rule if Regex Pattern is invalid by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1561
* Backup Configs by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1439
* Allow moving Powder Mining Tracker Widget by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1560
* Museum HUD by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1170
* draggable visitor helper by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1556
* Fix Visitor Helper Clicks Being Offset by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1565
* caxton compat for outlined text by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1554
* fixes skyblocker settings button tooltip by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1569
* Better Party Finder Settings Page Bug Fixes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1533
* fix AttributeLevelHelper not showing in config and make CommissionLabels work when CommsWidget is disabled by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1549
* Update Enchantment Abbreviations for SB 0.23.3 by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1577
* Fix Attribute Shards by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1574
* fix fishing hud by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1576
* Museum overlay changes by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1571
* Optimize ice fill solver from around 270 ms to around 90 ms by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1580
* Fix Better Party Finder Locked Text on 1.21.6+ by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1578
* Glowing Mushroom by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1279
* Add `JsonData` and make `ProfiledData` extend it by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1345
* Hide item slots in solvers by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1441
* Improvements to Teleport overlay and smooth AOTE by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1435
* Use Line Feed by @ninjaguardian in https://github.com/SkyblockerMod/Skyblocker/pull/1485
* Spirit Leap Message by @layou233 in https://github.com/SkyblockerMod/Skyblocker/pull/1583
* Add Collapsible Entries in REI Item List by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1475
* Add Sellable Dungeon Items Highlighter by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1579
* Fix museum donation status false positives by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/1586
* Fix REI Skyblock Info Display Changing Recipe Quantities by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1589
* Fix Sellable Items Highlighter Slots by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1588
* Fix Enchanted Books in REI Item List by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1585
* Fix Dungeon Player Regex Not Matching When Level is Missing by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1593
* Rename Enchanted Book Collapsible Categories to the Enchantment Name by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1592
* Reload Recipes After the Item Repository Has Finished Loading by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1591
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1545
* Update spotless and clean up en_us.json by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1584
* Add Item Price Lookup to Museum Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1595
* Add Fallback for Missing Items in Recipes by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1599
* Support Basic and Advanced Gardening Hoes for Mouse Lock by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1601
* Fix: Change `/skyblocker protectItem` to always send output without respecting the config option by @Bloxigus in https://github.com/SkyblockerMod/Skyblocker/pull/1603
* Improve searchability of Tuner Solver by @lunaynx in https://github.com/SkyblockerMod/Skyblocker/pull/1606
* Sweep Details Hud Widget by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1413
* [Feat] Pest Highlight and Stereo Harmony Helper during Jacob's Contest by @SteveKunG in https://github.com/SkyblockerMod/Skyblocker/pull/1537
* Keybind Shortcuts by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1604
* [Alpha] Add Dungeonbreaker Simple Chat Filter by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1607
* Fix Puzzles Regex Not Matching if Username is Missing by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1608
* Only show Teleport Maze Pads through walls if Debug is Enabled by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1609
* Remove background blur on Fancy Party Finder Screen by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1610
* Replace %d with %s by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1611
* Fix Update Notification Channel Names Not Showing Correctly by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1617
* Add back event notifications config by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1618

## New Contributors
* @617excelle made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1317
* @layou233 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1583
* @Bloxigus made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1603

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v.5.6.0...v5.7.0
___
# Release 5.6.0

## Highlight
 * Config Changes
    * Added Support for **MoulConfig** which has much better searching
    * MoulConfig is now the default interface
    * You can switch between MoulConfig and YACL in Misc tab
    * **Fabric Language Kotlin is now required** since MoulConfig needs it
  * Add Fancy Dungeon Map
    * You can now see player heads on the map instead of markers
    * The fancy map also shows in the Spirit Leap Overlay
    * More to come!
 * Secret Waypoint Fixes
 * Add Player Head Customization
    * You can customize the look of player heads with `/skyblocker custom` just like your armour!
 * Add GUI for renaming items
    * Accessed with `/skyblocker custom renameItem`
 * Add ability to move the Fancy Bars anywhere on screen
 * Add Blood Camp Helper
 * Add Dungeon Splits Widget
 * Add Door Key Highlighter
 * Add Moonglade Beacon Tuner Helper
 * Add Bazaar Quick Quantities
 * Add Basic Networth Calculator for Profile Viewer
 * Add Block Incorrect Clicks for Experimentation Table
 * Add Sack Message Prices
 * Add Toggle Lottery Chat Filter
 * Add Disable All Command
 * Add Reorder Helper config
 * Add Autocomplete for /rngmeter, and /rng
 * Add Autocomplete for /joininstance, /joindungeon, and /joinkuudra
 * Add support for super craft input to sign calculator
 * Add Wiki Lookup support for visitors
 * Add Skyblock Info Display to REI
 * Add Bestiary Slot Text
 * Add log suppression for invalid fishing bobbers
 * Add option to split sack and inventory notifications for the Item Pickup Widget 
 * Waypoint import fixes and improvements
 * Various improvements for the Search Overlay
 * Various localization improvements and changes
 * Improved compatibility with chat message detection
 * Changed some titles to not have a prefix
 * Fix some messages not sending to party chat
 * Fix issues with legacy ordered waypoints
 * Fix for Smooth AOTE
 * Fix some Slot Text and Tooltip features
 * Fix Title Container position not defaulting to screen centre
 * Fix bottom QuickNav buttons being slightly offset
 * Fix Fetchur Solver not mentioning other door types
 * Fix integer overflow with Farming HUD
 * Fix Sea Lumies Highlighter not disabling properly
 * Fix Starred Mob Glow not applying to player mobs
 * Fix lag when opening the recipe book
 * Fix prioritization of REI Plugin
 * Fix Mute Enderman Sounds not working in some cases
 * Fix a rare crash with purse parsing
 * Fix a rare crash with the Commissions Widget
 * Fix a rare crash in F3/M3

## What's Changed
* Fix Guardian Health Text Crash by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1460
* Add other wooden doors to fetchur by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/1450
* Fix skyblocker's REI compat taking priority over Firmament's by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1474
* Config Multi Backend + MoulConfig by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1467
* Bestiary Level Slot Text & Slot Text Fixes by @MisterCheezeCake in https://github.com/SkyblockerMod/Skyblocker/pull/1452
* Bazaar Quick Quantities by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1354
* Basic Networth calculator for Profile Viewer by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1431
* Don't apply Hunting Box tooltip adder for shards in the inventory by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1479
* Fix Smooth AOTE working in Dojo by @DaysSky in https://github.com/SkyblockerMod/Skyblocker/pull/1477
* Support Item Price Lookup for Items in the Recipe Book by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1476
* Add support for new shards in Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1427
* Block incorrect clicks in experiment table by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1447
* Add Sack Message Prices by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1379
* Disable All Command by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1454
* Dungeon splits by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1464
* Refactor NEURepoManager by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1480
* Blood Camp Helper by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1446
* Don't append [SKYBLOCKER] to 270 and 300 Titles by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1492
* Only send Livid Color to party chat by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1494
* fix quick nav offset by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1487
* Livid Highlighter Localization Cleanup + Custom Color Option by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1486
* Tuner solver by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1430
* Fix Item Price Lookup for Enchanted Books by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1498
* Do not log invalid owner for fishing bobber on Hypixel by @SteveKunG in https://github.com/SkyblockerMod/Skyblocker/pull/1513
* Remove [SKYBLOCKER] Prefix from Livid Color Title by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1507
* Fix powder mining codec initialization order by @ninjaguardian in https://github.com/SkyblockerMod/Skyblocker/pull/1502
* Add a description to quick navigation toggle by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1515
* Add a Config Option to Disable Bazaar Reorder Helper by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1508
* Fix Max Pet Level for Jade Dragon and Searching for Null Ovoids in Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1509
* Make quicknav grab backgroundScreen by @ninjaguardian in https://github.com/SkyblockerMod/Skyblocker/pull/1488
* waypoint import options + fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1434
* save warps to file in case api takes a nap by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1313
* Strong and independent bars by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1432
* [WIP] Standardized text style by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1380
* use longs to prevent overflow in FarmingHud by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1527
* Only Send "Mimic Dead" Message to Party Chat by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1523
* Standardized text style by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1522
* smooth aote fix by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1520
* Customize player heads by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1423
* REI /viewrecipe Crafting, Skyblock Info Display  by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1496
* Added Visitor Wiki Lookup by @SteveKunG in https://github.com/SkyblockerMod/Skyblocker/pull/1512
* Fix Sea Lumies being highlighted when highlighter is disabled by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1493
* Fix speed cap preset and sign calculator conflict by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1530
* fix: some mixin injections preventing things in cases they shouldn't by @meowora in https://github.com/SkyblockerMod/Skyblocker/pull/1495
* Fancy Dungeon Map by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1239
* Make title container default to center by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1538
* Waypoints import fix by @CapinolDev in https://github.com/SkyblockerMod/Skyblocker/pull/1484
* add option to split sack and inventory notifications of pickup widget by @salbeira in https://github.com/SkyblockerMod/Skyblocker/pull/1387
* Improve secrets detection by @GatienDoesStuff in https://github.com/SkyblockerMod/Skyblocker/pull/1483
* Fix black glow on dungeon mobs when Class-Based Player Glow is enabled by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1540
* Rename item GUI by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1490
* fix bug and set text field focused by default by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1542

## New Contributors
* @MisterCheezeCake made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1452
* @DaysSky made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1477
* @SteveKunG made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1513
* @CapinolDev made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1484

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.5.0...v.5.6.0
___
# Release 5.5.0

## Highlight
* Resource pack compatibility
* Sweep Overlay
  Disclaimer: Sweep Overlay is not accurate on Galatea due to technical limitations
  the sweep formula is currently unknown.
* Forge recipe 
* Show Input Calculator on Bazaar flip input sign
* Add up/down buttons to move waypoint indices
* Fix ColorSelectionWidget showing on chain armor
* Fix Farming Hud Skill EXP not working when Fancy Status bars are disabled

## What's Changed
* Initial Sweep Overlay by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1415
* Small improvement to Swing Animation by @contionability in https://github.com/SkyblockerMod/Skyblocker/pull/1440
* Fix ColorSelectionWidget showing on chain armor. by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1438
* Item list things and forge!!!!!! by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/948
* Add Spotless and Checkstyle by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1189
* Fix Farming Hud Skill EXP not working when Fancy Status bars are disabled by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1449
* Show Input Calculator on Bazaar flip input sign by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1457
* resourcepack compatibility by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1407

## New Contributors
* @contionability made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1440

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.4.0...v5.5.0
___
# Release 5.4.0

## Highlight
* Use custom vanilla GSON config serialization
  The mysterious config wipe errors were the result of malformed json,
  normal GSON is extensively tested and is highly unlikely to produce that
  itself but YACL uses an intermediary parser that has had similar
  problems with this stuff in the past.
* Add HOTF perk level slot text adder
* Add hunting box helper
* Hunting Mobs features
* Hunting Box Shard Prices
* Add a minimum pickle count to sea lumies
* Add attribute level slot text
* Same Color Terminal Solver
* Copy Underbid Price to Clipboard
* Add a config option to toggle item protection chat notifications
* Calculator improvements
* Config for config button and customize button
* Add attribute list for bazaar price support
* Add new shards to dungeon profit calculators
* Sea Lumies Highlighter improvements
* Fix ARGBTextInput crash when pasting
* Fix Item Pickup Widget Network Protocol Error Disconnect
* Get rid of ETF log spam
* Fix suggestions flashing sometimes when removing history entry
* New items like Fig and Mangrove Logs are now displayed as the correct item (not a player head)

## What's Changed
* Add HOTF perk level slot text adder by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1391
* ignore seen waypoints outside loaded chunks by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1392
* Add hunting box helper by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1394
* fix ARGBTextInput crash when pasting by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1408
* Fix Item Pickup Widget Network Protocol Error Disconnect by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1416
* Add a minimum pickle count to sea lumies by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1395
* Fix hunting box helper not matching non-player head items by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1400
* Add attribute level slot text by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1399
* Get rid of ETF log spam by @ninjaguardian in https://github.com/SkyblockerMod/Skyblocker/pull/1404
* Copy Underbid Price to Clipboard by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1370
* Add a config option to toggle item protection chat notifications by @salbeira in https://github.com/SkyblockerMod/Skyblocker/pull/1382
* Fix suggestions flashing sometimes when removing history entry by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1383
* Calculator improvements by @Ownwn in https://github.com/SkyblockerMod/Skyblocker/pull/1368
* config for config button and customize button by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1390
* Same Color Terminal Solver by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1372

## New Contributors
* @ninjaguardian made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1404
* @salbeira made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1382

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.3.0...v5.4.0
___
# Release 5.3.0

## Highlight
* Fancy Armor Customization GUI
* Added legacy attribute background 
* Add Lushlilac and Sea Lumies Highlighters 
* Add forest temple puzzle solver 
* Add collapse button to waypoint screen
* Item pickup Widget
* Adds an oxygen bar
* Add waypoints to forest nodes
* Add Absorb Stacking Enchant Progress
* One flow waterboard solver
* Visitor helper added a copy amount and open Bazaar option
* Treasure Hunter Waypoints
* Farming HUD choose between NPC, Bazaar, or Both for calculating coin/h
* Farming HUD now displays which pricing source is being used
* Fancy Bar Overflow display options
* Add ingame fishing hook timer display
* Add basic ordered waypoint commands
* Item Background Refactor + Jacob's Contest Medal Background Colors
* Add /warp garden and /setspawn buttons to gardens plots widget
* Add slottext for "choose pet" and "skyblock guide"
* Confirmation Prompt Helper 2.0
* Refresh inventory search highlight when slot changes
* Show all warp autocompletes for Bingo profiles
* Add optional item name parameter to search overlay commands
* Add separate wiki lookup keybinds
* Add more slot text to chocolate factory
* Add Deleting Items from AH/BZ Search Overlay History
* Increase Chat Rule Character Limit
* Set the default of hideStatusEffectOverlay to true
* Removes the Estimated Price from Bazaar Items
* Highlights items with attributes
* Recipe book search bar remember your last input
* Fix CompactorDeletorPreview related crash
* Fix Croesus Profit
* Fix jacobs event toast being too small in certain languages
* Fix wishing compass solver distance
* Fix npc price tooltip to include price * itemCount
* Improve scheduler thread safety to prevent crashes
* Fixed a bug where the fishing widget would not update
* Fix customize button not moving when recipe book is toggled + refactor
* Fixed the garden plot widget not being clickable
* Fix Inventory status effects are now hidden while the garden plot widget is active
* Fix allow numpad enter key to close signs
* Fix chest value not accounting for item count in sacks & stashes
* Fix some tabwidget icons being incorrect
* Fix Turbo books and Ultimate Jerry names in Search Overlay
* Fix update cooldown for new axe throw ability
* Fix Bobber Time widget not working after max time was exceeded
* Fix Only allow placing protected items into item frames while on Private Island or Garden
* Fix Fancy Party Finder Debug button only in debugging mode
* Fixed issues with waypoints not saving
* Fixed bugs with dungeon secret waypoints and puzzle solvers not working
* Fixed issues with the fishing helper being inaccurate
* Fixed showing profile id fallback messages

## What's Changed
* fix gradle timout by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1251
* Add basic ordered waypoint commands by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1232
* Remove Legacy Ordered Waypoints by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1242
* Confirmation Prompt Helper 2.0 by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/1245
* Add slottext for "choose pet" and "skyblock guide" by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1264
* Add /warp garden and /setspawn buttons to gardens plots widget by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1266
* Item Background Refactor + Jacob's Contest Medal Background Colors by @Aerhhh in https://github.com/SkyblockerMod/Skyblocker/pull/1262
* Fix CompactorDeletorPreview related crash by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1274
* Fix Croesus Profit by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/1290
* Epic Armor Customization GUI by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1215
* Treasure Hunter Waypoints by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/1246
* Add ingame fishing hook timer display by @RoxareX in https://github.com/SkyblockerMod/Skyblocker/pull/1269
* fix jacobs event toast being too small in certain languages by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1292
* Things by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1285
* Refresh inventory search highlight when slot changes by @Ownwn in https://github.com/SkyblockerMod/Skyblocker/pull/1259
* fix wishing compass solver distance by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1296
* Show all warp autocompletes for Bingo profiles. by @Kaluub in https://github.com/SkyblockerMod/Skyblocker/pull/1297
* Change tips to use to new armour customization gui by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1299
* more status bar anchors by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1298
* Fix npc price tooltip to include price * itemCount by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1301
* optional parse int by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1303
* un-hardcode slot ids in SkillLevelAdder by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1305
* Improve scheduler thread safety to prevent crashes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1306
* Verify Json Files by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1310
* kitty yay by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1293
* Fixed a bug where the fishing widget would not update by @Teyxos in https://github.com/SkyblockerMod/Skyblocker/pull/1294
* Item pickup Widget by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1295
* Bar changes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1307
* Remove hover text on chat waypoint suggestion message by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1314
* Fix customize button not moving when recipe book is toggled + refactor by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1316
* Clarify Search Overlay translation for Bazaar/AH by @jani270 in https://github.com/SkyblockerMod/Skyblocker/pull/1329
* space by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1332
* fix npe by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1336
* Add waypoints to forest nodes by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1325
* Add Absorb Stacking Enchant Progress by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1339
* Update EnchantmentLevelAdder.java by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1338
* Garden fixes by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1271
* One flow waterboard solver by @SpaceMonkeyy86 in https://github.com/SkyblockerMod/Skyblocker/pull/1283
* Allow numpad enter key to close signs by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1333
* Update EnchantmentLevelAdder again by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1347
* Add periods to sentences by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1348
* Add optional item name parameter to search overlay commands by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1323
* Add separate wiki lookup keybinds by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1324
* Fix chest value not accounting for item count in sacks & stashes by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1337
* Add more slot text to CF by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1342
* Increase Chat Rule Character Limit by @Bedrock-Armor in https://github.com/SkyblockerMod/Skyblocker/pull/1356
* Make custom item rename more friendly by @Ownwn in https://github.com/SkyblockerMod/Skyblocker/pull/1355
* Add Deleting Items from AH/BZ Search Overlay History by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1346
* Capitalize "buy"/"sell" in BazaarPriceTooltip by @Aerhhh in https://github.com/SkyblockerMod/Skyblocker/pull/1358
* Clean up fishing stuff by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1340
* fix: some tabwidget icons being incorrect by @j10a1n15 in https://github.com/SkyblockerMod/Skyblocker/pull/1362
* Add translatable text by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1363
* Fix Turbo- books and Ultimate Jerry names in Search Overlay by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1366
* Adds an oxygen bar by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1367
* update cooldown for new axe throw ability by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1343
* Add REI exclusion zone for Visitor Helper Gui by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1371
* Fix dungeon entrance pos detection by @GatienDoesStuff in https://github.com/SkyblockerMod/Skyblocker/pull/1374
* Set the default of hideStatusEffectOverlay to true by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1376
* Removes the Estimated Price from Bazaar Items by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1377
* Highlights items with attributes by @PeytonBrown in https://github.com/SkyblockerMod/Skyblocker/pull/1369
* Remove deprecated space assignments from build.gradle by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1386
* Fix Bobber Time widget not working after max time was exceeded by @Alex33856 in https://github.com/SkyblockerMod/Skyblocker/pull/1384
* Small Fixes and Recipe Book Search Persistence by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1276

## New Contributors
* @Aerhhh made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1262
* @RoxareX made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1269
* @Teyxos made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1294
* @Alex33856 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1314
* @jani270 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1329
* @PeytonBrown made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1325
* @Bedrock-Armor made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1339
* @SpaceMonkeyy86 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1283

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.2.0...v5.3.0
___
# Release 5.2.0

## Highlight
* 1.21.5 update
* Fishing HUD and Notifications
* Fix slayer Crash
* Fix foraging axes cooldown
* Fix visitor helper

## What's Changed
* Slayer crash fix by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1238
* 1.21.5 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1256
* Fishing HUD and Notifications by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1183
* Update chat cords parsing to support common "X Y Z" format by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/1222
* Code of conduct by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1230
* fix foraging axes cooldown by @PonomarevIK in https://github.com/SkyblockerMod/Skyblocker/pull/1254
* visitor helper: dont display "x0 stacks" text by @PonomarevIK in https://github.com/SkyblockerMod/Skyblocker/pull/1258

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.1.2...5.2.0
___
# Release 5.1.2

## Highlight
* Fix Fossil solver
* Fix Visitor Helper

## What's Changed
* Fix fossil solver again by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1224
* the final visitor fix hopefully by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1225

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.1.1...v5.1.2
___
# Release 5.1.1

## Highlight
* Fix swing animation bug
* Fix leap overlay opening outside of dungeons
* Fix fossil solver bugs
* Fix Visitor Helper

## What's Changed
* Fix swing animation causing right clicks to also send left clicks by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1217
* fix leap overlay opening outside of dungeons by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1218
* fix fossil solver bugs by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1216
* Visitor Helper fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1219

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.1.0...v5.1.1
___
# Release 5.1.0

## Highlight
* Spirit Leap Overlay
* Corpse profit tracker
* Entity health bars
* Garden Tweaks
* Fossil Solver
* Slot text stuff
    * HOTM Perk Level
    * Discrite
    * Moby-Duck
* Teleport overlay color config
* Update Ice Fill Room solver
* Swing On Abilities
* Chat rule location config overhaul
* Fixed Vampire Slayer Helper
* Fixed rooms failing to match occasionally

## What's Changed
* Fix incorrect translation for SkillLevelAdder by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1161
* Fix right icon not rendering lol by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1171
* Add seen waypoint by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1108
* Fix recipe book crashes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1121
* Formatters by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1151
* Fix the way jacob's contest widget is parsed and displayed by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1162
* Boosted Pets Background Rarity by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1168
* Fixed Vampire Features not working by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1169
* Add "Swing On Abilities" by @Manchick0 in https://github.com/SkyblockerMod/Skyblocker/pull/1127
* Move disabled slots out of the way by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1132
* Slot Text Stuff by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1134
* Chat rule location config overhaul by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1138
* Corpse profit tracker by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1152
* Fix npc price tooltip crash with cookie's mod by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1176
* Health bars by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1028
* Garden Tweaks & Features by @WannaBeIan in https://github.com/SkyblockerMod/Skyblocker/pull/1118
* Event Start Time in Calendar menu by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1147
* Fossil Solver by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1156
* Fabric updates by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1172
* Add teleport overlay color config by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1175
* Migrate to formatters by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1185
* Fix empty validLocations set failing to be decoded by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1197
* Add support for Abbreviations in health values by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1199
* Fix dungeon entrance room physical pos being detected incorrectly by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1200
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/1163
* Spirit Leap Overlay by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1202
* Update Ice Fill Room by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1203
* Render Layer Migration by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1205
* Remove Skyblock Time Logging by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1206
* Auto Pet support for the Pet Cache by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1207
* Update Ordered Waypoints Tooltip by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1208
* Fix dungeon floor ordering in pv by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1210
* Simplify hiding world loading screens by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1209
* Add Moby-Duck as an evolving item by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/1212
* Fix catacombs level adder showing incorrect levels by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1213

## New Contributors
* @WannaBeIan made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1118

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v5.0.0...v5.1.0
___
# Release 5.0.0
To avoid confusion with Minecraft's versioning system, we are transitioning from Semantic Versioning (SemVer) to a Unity like versioning scheme: 
- x.y.z
  - x: Increment by 1 every year. Since this project started in 2020, the version number 5.0.0 corresponds to the year 2025.
  - y: Major or minor increment.
  - z: Represents patches, fixes, or hotfixes.

This approach ensures that our version numbers remain distinct and are not mistaken for Minecraft's versions.

## Highlight
* Fancy Tab Hud 2.0 (back and customizable)
* Slayer Stuff
  * Slayer Bossbars
  * Slayer HUD
  * Boss slain time
  * Personal Best slain time
  * Boss and MiniBoss spawn alert
  * Mute Enderman sounds
  * Laser phase Timer
* Teleport Maze Solver
* Wardrobe helper based on hotbar keybinds
* Daedalus axe as farming tool
* Garden Plots Widget
* Speed Presets (ranchers boots)
* Floor 7 Terminal/Device Waypoints
* Powder mining tracker
* Corpse Finder
* Carnival Helpers
* Smooth AOTE
* CTRL/CMD + F to search inventory
* Estimated Diana burrow pos
* Share position and set waypoint
* Speed Status Bar
* Sack Item Autocomplete
* Viewstash Autocomplete
* Fel Head Glow
* Bits Helper
* Salvage Helper
* Math teacher helper
* More slot text (Evolving Item, New Year Cake, Wardrobe slot)
* Tweak texture positions for quick craft
* Pet rarity backgrounds in pets menu
* 1.8.9 mushroom hitbox
* Skyblock ID tooltip
* Prevent placing protected items in item frames
* Option to share fairy grottos
* Hide latency icons in the tab
* Customizable night vision strength
* Valuable Consumable Protection
* Dwarven Mines unbreakable carpet highlighter
* Dungeon Class-based player glow
* Enchantment abbreviations as slot text
* Raffle task highlighter
* Fix Skin Transparency
* Fix Nukekubi Heads
* Fix kings scent detection
* Fix BazaarPriceTooltip crash in sacks
* Fix PV failing to fetch skins
* Fix NPE
* Fix offhand slot moving around
* Fix crash on missing pet info in slayer rewards
* Fix undyed leather armour turning black

## What's Changed
* Use ASM compile-time class transformation for class init via an `@Init` annotation by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/924
* Improved vampire icon in profile viewer by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/969
* Editor Config by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/800
* Estimated diana burrow pos thing by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/714
* BazaarLookup Small Edit by @VeritasDL in https://github.com/SkyblockerMod/Skyblocker/pull/884
* [Location Share & Waypoint] Share position and set waypoint by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/916
* Added Speed Status Bar #855 by @Westsi in https://github.com/SkyblockerMod/Skyblocker/pull/945
* [Slayers] Adds Slayer Bossbars by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/940
* Add wardrobe helper based on hotbar keybinds by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/943
* Update Networth Calculator + Fix EMI Log Spam by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1001
* Various Fixes  by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1004
* Random fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1006
* Some Other fixes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1011
* fix kings scent detection for wishing compass by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1012
* More consistent wishing compass triangulation by @wahfl2 in https://github.com/SkyblockerMod/Skyblocker/pull/1003
* Dont glow f/m4 minis by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/996
* Add debug config and a keybind to dump nearby entities by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/961
* added 2 items to ItemCooldowns by @VeritasDL in https://github.com/SkyblockerMod/Skyblocker/pull/1018
* Add SalvageHelper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/999
* 1.21.2/1.21.3 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1030
* Glacite waypoints (update) by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/1008
* Add clamps to wherever they might be needed in DungeonScore by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1035
* Fix Skin Transparency Correction by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1036
* Fixed NukeKubi Heads not highlighing due to hypixel skin changes update by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1037
* Add math teacher helper by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1041
* Fix NPE when there is no intersection by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1042
* Add more slot text adders by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1025
* Egg finder fix by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/1039
* Fix offhand slot moving around by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1045
* Fix slot text not rendering when multiple adders add to same slot by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1046
* Add colored item dump output by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1048
* Fix Glow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1050
* Revert Egg finder fix (#1039) Base64 skins by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/1059
* Fix PV NPE with irregular inventory data by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1053
* Crystal Hollows chest highlighter fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1055
* Add configurable waypoints for Goldor phase on f7. by @GatienDoesStuff in https://github.com/SkyblockerMod/Skyblocker/pull/934
* Shortcuts config fix by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/973
* Added Purse API and Purse Change Event by @Westsi in https://github.com/SkyblockerMod/Skyblocker/pull/950
* CTRL + F to search inventory by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/933
* Fix slot text scaling and update essence adders by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1023
* Tweak texture positions for quick craft by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1031
* add old mushroom hitbox by @KhafraDev in https://github.com/SkyblockerMod/Skyblocker/pull/1051
* Item Stuff by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1060
* Fel Head Glow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1061
* Random status bar changes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1009
* Item DFU Unification by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1054
* Waypoints refactor by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/976
* Alternate Skyblock ID tooltip design by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1066
* Sack Item Autocomplete by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1062
* Add viewstash suggestions by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1067
* 1.21.4 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1070
* Update issue templates by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1075
* Fix crash on missing pet info in slayer rewards by @darkkeks in https://github.com/SkyblockerMod/Skyblocker/pull/1080
* Fix hiding other players rods by @darkkeks in https://github.com/SkyblockerMod/Skyblocker/pull/1074
* Prevent placing protected items in item frames by @darkkeks in https://github.com/SkyblockerMod/Skyblocker/pull/1073
* Option to share fairy grottos by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1072
* Remove Mineshaft from Commission Label by @j10a1n15 in https://github.com/SkyblockerMod/Skyblocker/pull/1049
* Update slayer icons by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/970
* Excessive hud rework by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/816
* Add Daedalus axe as farming tool + others by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1084
* Random refactors & fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1085
* Hide latency icons in the tab by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1081
* Use empty input for REI recepies intead of AIR by @darkkeks in https://github.com/SkyblockerMod/Skyblocker/pull/1076
* Add customizable night vision strength feature by @Manchick0 in https://github.com/SkyblockerMod/Skyblocker/pull/1078
* Add more detailed error messages by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1087
* Clamp between 0 and 1 by @Manchick0 in https://github.com/SkyblockerMod/Skyblocker/pull/1088
* Small Fix by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1089
* Chat Confirmation Prompt Helper by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1063
* Valuable Consumable Protection by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1090
* Fix undyed leather armour turning black by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1091
* Fix reparty command by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1092
* Fix Glowing by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1093
* Add Garden Plots Widget by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/929
* Slayer System rework by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1040
* Add player list widget by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1086
* Fix ender nodes detection by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1095
* Change election over text by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1099
* forgot the garden plots texture lol by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1097
* Add unbreakable carpet highlighter by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1034
* Fix Simon Says Solver by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1100
* Mob glow refactor by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1101
* Fix the powder widget to also display the diff by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1103
* tab hud related fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1104
* Slayer Widget Preview for Tab HUD by @7azeemm in https://github.com/SkyblockerMod/Skyblocker/pull/1105
* Bits Helper by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/939
* Accept integer names by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1110
* Title hud refactor by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/951
* Add Speed Presets for configurable speed settings by @Manchick0 in https://github.com/SkyblockerMod/Skyblocker/pull/1111
* Class-based player glow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1113
* Fix pet icon and command history by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1114
* Add powder mining tracker by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1065
* Cancel Component Update Animation by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1116
* Remove unused code and change translation by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1117
* Add feature to close sign screens with the enter key by @Ownwn in https://github.com/SkyblockerMod/Skyblocker/pull/1122
* Corpse Finder by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/960
* Per Slot Text Toggle by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1043
* Profiled data api by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1102
* ItemList Changes by @Manchick0 in https://github.com/SkyblockerMod/Skyblocker/pull/1119
* Dynamic ProgressComponent text color by @DatL4g in https://github.com/SkyblockerMod/Skyblocker/pull/1123
* Fix config not loading properly by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1129
* Random fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1120
* Carnival Helpers by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1124
* garden plots fixes by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1126
* Tab hud additions by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1128
* Smooth AOTE by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/963
* Fix dungeon score not working when fancy tab hud is disabled by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1145
* add enchantment abbreviations as slot text by @Morazzer in https://github.com/SkyblockerMod/Skyblocker/pull/1056
* Add client game test by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1106
* Add Teleport Maze Solver + small things by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/1115
* Fix JGit using insteadOfs (how?) by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/1137
* Remove unused setting by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/1144
* Fix forge HUD tooltips about locked slots 5,6,7 by @Myitian in https://github.com/SkyblockerMod/Skyblocker/pull/1146
* Add raffle task highlighter by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/1155
* Properly empty layout in AuctionViewScreen by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1150
* Pet Widget Fix by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/1149
* Update Combofilter by @AC19970 in https://github.com/SkyblockerMod/Skyblocker/pull/1148

## New Contributors
* @Westsi made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/945
* @wahfl2 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1003
* @7azeemm made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1037
* @darkkeks made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1080
* @j10a1n15 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1049
* @Manchick0 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1078
* @Ownwn made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1122
* @DatL4g made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1123
* @Morazzer made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1056
* @Myitian made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/1146

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.22.2...v5.0.0
___
# Release 1.22.2

## Highlight
* Fix Egg Finder bugs
* Backend stuff

## What's Changed
* Fix Egg Finder bugs by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/978
* Block JGit from loading the system Git config by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/980
* mod publish upload changes  by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/977
* Update NEU repo parser to 1.6.0 by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/982

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.22.1...v1.22.2
___
# Release 1.22.1

## Highlight
* Display Slot Text and Protected Items in PV
* Request Profile Id if we don't receive it
* Fix Ultrasequencer Bugs
* Fix NoSuchElementException with modelless Abicases
* Fix PV Collections Crash
* Fix WebSocket bugs

## What's Changed
* Fix Ultrasequencer Bugs by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/942
* Fix NoSuchElementException with modelless Abicases by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/953
* Slot Text and Item Protection support for the PV by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/954
* Request Profile Id if we don't receive it by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/947
* [Pv & SlayerHighlight] Fixes and improvements by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/952
* Tooltip Info Rework + Performance improvements by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/957
* Fix PV Collections Crash by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/959
* Fix WebSocket bugs by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/964

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.22.0...v1.22.1
___
# Release 1.22.0

## Highlight
- Profile Viewer (/pv or /skyblocker pv) note: You may have to delete an old default shortcut if /pv doesn't work
- Dojo helper
- Simon Says Solver & Lights On Solver
- Jerry timer
- JEI support for Item List
- Equipment in inventory
- Craft Cost Tooltip
- Special Effects for rare dye drops
- Essence Shop Price
- Complete sack bz and npc sell price
- Repeated ding when a stray rabbit appears
- Completed commission highlighter
- Crystal hollows Auto detect waypoint from chat for example when talking to king
- Bazaar Helpers (Highlights, Slot Text)
- Nucleus waypoints
- Wishing compass solver
- Correct livid highlight in m5
- Option to increase fog radius in Crimson Isles
- True HEX display for dye items
- Chest Value on minion generated stuff
- Kuudra glow
- Kuudra danger warning
- Crystal Hollows Treasure Chest Highlighter
- Quick nav tooltip
- Skyblock XP Messages
- Crystal Waypoints server-sided sharing via WebSocket
- Dungeon fairy room door highlight
- Tooltip display Estimated Item Value (chest value now uses estimated item value)
- Blaze Slayer Helper (Attunement highlighting, Fire Pillar Countdown Notifiications)
- Slayer Highlights (Hitbox Slayer Mob Highlighting, Glow Effect Slayer Mob Highlighting)
- Update Notifications by chat message and toast
- Improve location detection and reparty command with the Hypixel Mod API
- Block trading and auctioning protected items
- Make Ordered Waypoints waypoint type configurable via global setting
- Enhance shortcuts redirects
- Fix Emi and rei now displaying again
- Fix Superpairs Solver not starting properly
- Fix Nukekubi head highlight
- Fix Visitor Helper readding NPCs after you accept/deny them
- Fix a lot of config crashes because of null values
- Fix quick nav tooltip config
- Fix Farming Hud Crash
- Fix item debug crashes
- Fix slot text bugs with pets
- Fixed a memory leak
- Fix a rare crash in the Click In Order terminal
- Fixes recipe book search being case sensitive
- Fix some Egg Finder bugs
- Fix Skytils v1 waypoint importing
- Fix log spam from dungeon secrets widget

## What's Changed
* Change OptionalInt costs to OptionalLong by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/809
* Profile Viewer by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/708
* Nucleus waypoints by @UpFault in https://github.com/SkyblockerMod/Skyblocker/pull/738
* Refactor and add more tips by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/752
* Add completed commission highlight by @Vricken in https://github.com/SkyblockerMod/Skyblocker/pull/797
* Remove the development environment branch from the isInLocation methods by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/810
* Fix wrong icon being shown when the player has enough gems to instantly upgrade by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/814
* Change README.md version from 1.20.6 to 1.21 by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/819
* Dojo helper by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/747
* Jerry timer by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/748
* Migrate to setup gradle by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/768
* Equipment in inventory by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/718
* Schedule mayor cache ticking to the next year rather than every 20 mins by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/751
* Add Craft Cost Tooltip by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/781
* Multiply npc price tooltip by the amount of items in the sack by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/782
* Fix PetLevelAdder working incorrectly in the sea creatures guide by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/817
* Fix discord announcement not including minecraft version by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/821
* Make ordered waypoints' waypoint type configurable by the global waypoint config by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/825
* Same formatting in features by @Mininoob46 in https://github.com/SkyblockerMod/Skyblocker/pull/826
* Fix EggFinder highlight not being removed upon new egg spawn by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/811
* Profile Viewer some changes by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/818
* Repeated ding when a stray rabbit appears by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/828
* Fix waypoints Skytils v1 importing by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/822
* Shortcut arguments redirect by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/824
* Fix control test helper for dojo by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/831
* Locraw remover 9000 by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/829
* Simon Says Solver & Lights On Solver by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/724
* Aaron's Mod compatibility for profile viewer by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/833
* Item Protection Enhancements by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/836
* Workaround "fake" transparent pixels by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/838
* Fix recipe book search being case sensitive by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/839
* Bazaar Helper by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/728
* Change colo(u)r for max collections and skills slot text by @Vricken in https://github.com/SkyblockerMod/Skyblocker/pull/804
* Add some custom command argument types by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/834
* Fix quicknav buttons 8, 9 and 12 having empty string as ui title by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/840
* Fix result text displaying weirdly when its too long in the recipe book by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/842
* Fix dungeon secret widget spamming logs by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/843
* Some fixes and some opinionated changes for the en_us lang file by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/841
* EssenceShopPrice feature by @UpFault in https://github.com/SkyblockerMod/Skyblocker/pull/737
* make all formatting use static instances of numberformat using US locale by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/765
* Update Attribute Short Names by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/844
* Fix Memory Leak by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/853
* Profileviewer Copy Instead of Mutating ItemRepo Itemstack map by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/857
* Fix rare npe in OrderTerminal by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/848
* Fix inconsistency with Hypixel's inconsistencies by @IllagerCaptain in https://github.com/SkyblockerMod/Skyblocker/pull/852
* Refactor container matcher implementations into interfaces by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/788
* Improve mining waypoint by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/791
* Make ChocolateFactorySolver a singleton to fix tooltip not working by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/863
* use bounding box instead of block size by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/726
* emi/rei, Quicknav, livid and nukekubi head (eman boss head) fix by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/812
* Fix empty categories being checked by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/851
* Move to Mod API for isOnSkyblock detection by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/854
* Bazaar Lookup/Misc Options by @VeritasDL in https://github.com/SkyblockerMod/Skyblocker/pull/792
* Option to increase fog radius when in the Crimson Isles by @IBeHunting in https://github.com/SkyblockerMod/Skyblocker/pull/856
* Fix slot text not working on favorited pets by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/868
* Center quick nav buttons in bigger UIs by @nea89o in https://github.com/SkyblockerMod/Skyblocker/pull/871
* Add slot text to Rabbit levels in the Chocolate Factory by @aiden-powers in https://github.com/SkyblockerMod/Skyblocker/pull/827
* Tooltip Tweaks by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/835
* Clean up id mess and add tests by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/867
* Fix Roman Numeral parsing crash by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/882
* Fix Farming Hud Crash by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/883
* Fix item debug crashes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/886
* Add raytracing to the egg finder to make it fairer by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/845
* Chest Value: Only show minion's generated stuff and visual upgrade by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/861
* Kuudra Part 2 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/873
* Profile Viewer Use Taming Levels Added to API. Maybe fix wardrobe + inv. by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/880
* Treasure Chest Highlighter for crystal hollows by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/849
* Quick nav tooltip by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/865
* Skyblock XP Messages by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/872
* Added description to hideEmptyTooltips option. by @aiden-powers in https://github.com/SkyblockerMod/Skyblocker/pull/893
* Crystal Waypoints server-sided sharing via WebSocket by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/895
* PV Tweaks by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/874
* Better dungeon door detection/overlay by @GatienDoesStuff in https://github.com/SkyblockerMod/Skyblocker/pull/879
* Fix Croesus profit estimator on master mode chests by @GatienDoesStuff in https://github.com/SkyblockerMod/Skyblocker/pull/900
* Fix clean pickonimbuses showing diamond pickaxe durability by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/906
* Fix visitor helper readding visitors after you accept/deny them by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/907
* True Hex Display for Vincent & Rare Dye Drop Special Effects by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/885
* Fix a lot of config crashes because of null values by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/902
* Fix quick nav tooltip config by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/909
* 1.21.1 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/898
* Networth by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/806
* Fast util refactor by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/896
* Slayer Helpers Slayer Highlights, Blaze Helpers and Glow Caching by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/888
* Crystals Waypoint WebSocket Enhancements by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/917
* Fix SuperpairsSolver not starting properly by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/918
* Chat rules thingamabobs by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/897
* Fix pet neu id crash by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/921
* Update Networth Calculator to fix NPE by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/928
* Fix paul's minister perk not being accounted for by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/923
* Always load NEU repo by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/920
* Make enums translatable and fix line break issue by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/932
* Make Warp Autocomplete adapt to the player's rank by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/930
* Call ExperimentSolver reset method by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/937
* Mixins Review by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/936
* Change Rarity Background Default Settings by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/935
* Update Notifications by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/877
* Mark all secrets missing in subcommand by @btwonion in https://github.com/SkyblockerMod/Skyblocker/pull/927
* Add JEI integration by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/448
* Proper Item DFU for PV by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/913

## New Contributors
* @Vricken made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/797
* @Mininoob46 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/826
* @IllagerCaptain made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/852
* @IBeHunting made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/856
* @nea89o made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/871
* @aiden-powers made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/827
* @GatienDoesStuff made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/879

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.21.1...v1.22.0
___
# Release 1.21.1

## Highlight
- Fix Museum donating Crash
- Fix EventNotification Crash
- Fix Golden Stray Rabbits not getting highlighted

## What's Changed
* Fix Golden Stray Rabbits not getting highlighted by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/790
* Fix museum cache by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/commit/9a59ee74d4e61aa2d31076a587fbf9ed2d6c6a64
* Fix EventNotification NullPointerException by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/commit/1884bdf9e879d009e09cfd7b5b5123691ea81856
* Fix Skyblocker Api Auth No Chat report Compatibility by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/commit/4064dec28cea7a4d47140e08a5c1df097d891563


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.21.0...v1.21.0+1.21.0
___
# Release 1.21.0 for 1.21

## Highlight
- Updated to mc 1.21.0

## What's Changed
* 1.21 by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/769
* Api changes the Aaron of the Azure color made by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/783


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.21.0...v1.21.0+1.21.0
___
# Release 1.21.0 for 1.20.6
mc version 1.20.6

## Highlight
* Chocolate factory helper
* Calendar Event Notifications
* Glacite Tunnels Cold Overlay
* Add onscreen info for specific items and menus like pet level (slot text)
* Config reordering
* Waypoints for commissions in dwarven mines and glacite
* Sign calculator
* Block Incorrect Terminal Clicks
* Hide Soulweaver Skulls
* Compact damage
* 2 Extra Tabs in Quick Nav
* Vanilla health/xp and fancy bar shown in parallel now possible
* Highlight chest in three weirdos
* Visitor helper copy amount to clipboard
* Search overlay improvement (better pet search, dungeon stars)
* Farming hud improvement (coins per hour)
* Waypoints UI config

## What's Changed
* Fixes and things by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/675
* Fixes to Garden UI by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/682
* 1.20.5 & 1.20.6 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/669
* Ultimate config reconfiguration by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/697
* Nothing to see here, part 2 by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/698
* ??? by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/699
* Add a way to show all ordered waypoints at once by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/688
* Adds Mines Slayer starter commission and deprecates the classic hud for removal by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/692
* Fix accessories helper not working with only 1 accessory bag page by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/693
* Config Data Fixer by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/701
* Fix quite important AH bug by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/689
* add waypoints for commissions in dwarven mines and glacite. by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/690
* Add line smoothener by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/711
* Sign calculator by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/686
* Block Incorrect Terminal Clicks by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/710
* Hide Soulweaver Skulls by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/702
* Add compact damage by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/696
* Clarify the regex in CompactDamage by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/712
* Internal Staging by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/715
* Add LOCATION_CHANGE event, fired upon parsing /locraw by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/716
* Quick Nav Refactor and Clean Up, 2 Extra Tabs, Config Version 3, Config Data Fixer Refactor, Debug Dump Hovered Item Tool by @VeritasDL in https://github.com/SkyblockerMod/Skyblocker/pull/643
* Fancy status bars bits and pieces by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/704
* Migrate ThreeWeirdos to DungeonPuzzle and highlight chest by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/705
* fix bugs by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/720
* Make TerminalSolver interface & ExperimentSolver class sealed by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/722
* Add chocolate factory helper by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/683
* Glacite Overlay (Oops) by @f3shqt in https://github.com/SkyblockerMod/Skyblocker/pull/703
* chat rules - fix bugs + refactor  by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/719
* Remove extended quicknav string by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/725
* Debug class? More like Rebug class lmao gottem by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/730
* Update chocolate factory for chocolate factory 2 by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/734
* Fix egg found message being sent twice by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/729
* Fix off-by-one on cf by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/741
* Fix entrance (0) not being in the map by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/732
* VisitorHelper Tweak by @UpFault in https://github.com/SkyblockerMod/Skyblocker/pull/736
* Improve search overlay by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/739
* Calendar Event Notifications by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/691
* add locations to egg hunt by @BigloBot in https://github.com/SkyblockerMod/Skyblocker/pull/746
* Farming hud improvements by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/685
* Tooltip refactors by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/735
* Misc Changes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/755
* Refactor Tooltips and Slot Texts by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/750
* Update jar name and add build type by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/757
* Fix CatacombsLevelAdder not working at max class levels by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/756
* A couple of chocolate factory fixes by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/749
* Waypoints by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/713
* Add event notifications criterion by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/763
* Fix egg finder sharing nonsense by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/771
* Switch metal detector regex from matches to find by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/767
* Add docs to ItemTooltip#getNeuName and ItemRepository#getItemStack and fix farming hud icon stack id by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/772
* Switch colour check for exotic tooltip by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/773
* YetAnotherChocoFactoFix by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/774
* Use NPC price if its higher by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/775
* Fix Search Overlay NPE by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/778

## New Contributors
* @BigloBot made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/682
* @f3shqt made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/703
* @UpFault made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/736

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.20.2...v1.21.0
___
# Release 1.20.2

## Highlight
* fix item repo

## What's Changed
* Fix item repo NPE by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/673

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.20.1...v1.20.2
___
# Release 1.20.1

## Highlight
* vic (the cat) made two fixes
  * fix end hud
  * added missing farming tool for detection in garden hud

## What's Changed
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/666
* fix garden icons and clamp the progress bar by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/668
* fix and things for end hud by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/667


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.20.0...v1.20.1

___
# Release 1.20.0

## Highlight
* Glacite Mining Updates 
* Fancy Crafting Table
* Fancy Auctions Browser
* Fancier Fancy Bars
* Ordered Waypoints 
* Accessories Helper 
* Metal Detector Helper
* Share crystal waypoint locations 
* Info Screen /skyblocker
* Custom Animated Dyes 
* Warp Command Auto-complete 
* Ender Nodes Helper
* Dungeon Crypts Message
* Fishing rod timer
* Hide other rods
* Prevent teammates glow during Livid

## What's Changed
* Make the crafting UI look like the vanilla crafting table by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/599
* Accessories Helper by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/613
* Ordered Waypoints by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/625
* Instanced Utils by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/632
* fix translate workflow by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/639
* Warp command auto-complete by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/630
* Custom Animated Dyes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/634
* add ability to share crystal waypoint locations by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/642
* Add Ender Nodes Helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/629
* Info Screen by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/638
* Glacite Mining Updates & Fixes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/645
* Fancy Auctions Browser: The Sequel by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/614
* Allow drop in dungeon option for locked slots by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/624
* Add fishing fetures by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/646
* Fix highlighting empty slot by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/648
* Dungeon Crypts Message by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/640
* Add color interpolation for Dwarven Hud by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/649
* Fix has highest tier by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/650
* Metal detector helper by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/653
* Update ItemCooldowns.java by @VeritasDL in https://github.com/SkyblockerMod/Skyblocker/pull/636
* Prevent teammates glow during Livid by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/652
* Starred Mob Boxes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/647
* Java 21 CI by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/661
* Fix item repository update by @TheDearbear in https://github.com/SkyblockerMod/Skyblocker/pull/662
* Fancier bars by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/654
* Fix delete shortcut by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/660
* Fix update repository by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/663

## New Contributors
* @VeritasDL made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/636
* @TheDearbear made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/662

## New Translators
* @Vricken (Italian)
* @MrBiscuit921 (Turkish)
* @Kolobok125040 (Russian)

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.19.1...v1.20.0

___

# Release 1.19.1

## Highlight
* Fix Croesus Solver crash
* Basic garden mouse locking feature (set sensitivity to 0)
* New Year Cakes Helper
* add Zodd room (Dungeon Secrets)

## What's Changed
* Add New Year Cakes Helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/603
* Basic garden mouse locking feature by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/607
* Fix Commissions Hud & Wiki Lookup by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/616
* Redraw square rarity background by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/619
* Update IF conflict by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/620
* Croesus Solver crash fix by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/621
* Fix Dwarven Hud by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/617
* Update Dungeon Secrets (Zodd Room) by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/618
* Remove Visitor from Visitor Helper when you refuse their offer by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/626
* Fix labeler by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/604

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.19.0...v1.19.1
___
# Release 1.19.0

## Highlight
* Fix dungeon detection when holding bow
* Farming HUD: shows counter, crops/min, blocks/s, farming level, farming xp/h, and yaw and pitch
* Custom Chat Rules: create custom filters for certain chat messages and then hide, announce, play sound or change the output
* Croesus profit calculator: highlights the chest with the highest outcome

## What's Changed
* Custom Chat Rules by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/560
* Automatic Labeling by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/574
* Remove no longer used Fetchur riddles by @alexiayaa in https://github.com/SkyblockerMod/Skyblocker/pull/571
* Tweak particle direction detection by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/573
* Croesus profit calculator by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/565
* Fix chat spam by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/576
* Image Repo Loader by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/578
* Fix VisitorHelper crash by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/579
* One more creeper beam by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/583
* 32 TAPs for kuudra default by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/591
* Fixes error when the directory doesn't exist by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/593
* Add breaks for force close world loading screen mod by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/587
* Farming HUD & HUD Refactor by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/589
* Fix potential stack overflow with chat rules by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/592
* Add Yang Glyph Notification by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/594
* Dungeonmap fix + rewrite by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/595
* Fix fairy and enigma souls profile loading and add chat profile detection by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/596
* Fix bugs with secret detection by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/597
* Refactor Dwarven, Crystals, and Backpack Preview by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/601
* Tab hud quick fix by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/608
* Fix #609 by viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/610

## Translation update
* https://github.com/SkyblockerMod/Skyblocker/pull/582
* Chinese (Simplified) by AC19970 and PumpkinXD
* French by maDU59
* Russian by wilson-wtf, Ghost-3 and R2kip

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.18.1...v1.19.0
___
# Release 1.18.1

## Highlight
* Fix Ultrasequencer not clickable by @kevinthegreat1

## What's Changed
* Fix clicking in Ultrasequencer by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/567
* Fix workflow by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/568

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.18.0...v1.18.1
___
# Release 1.18.0

## Highlight
* **New Dungeon Solvers**:
  * Silverfish Solvers by @kevinthegreat1
  * Ice Fill Solvers by @kevinthegreat1
  * Boulder Solver by @LifeIsAParadox
* **Crystal Hollows Feature**:
  * Crystal Hollows Map by @olim88 and @AzureAaron
  * Waypoints for special locations by @olim88 and @AzureAaron
  * Powder HUD by @olim88 and @AzureAaron
    * Mithril
    * Gemstone
* **Kuudra Features** by @AzureAaron
  * Kuudra waypoints
  * No arrow poison warning
  * Low arrow poison warning
* **Search overlays for bz and ah** by @olim88
* **End HUD Widget** by @viciscat
  * Zealots
    * *Since last eye*
    * *Total zealots kills*
    * *Avg kills per eye*
  * Endstone Protector
    * *stage*
    * *Location*
* **Garden Features**:
  * Visitor helper by @esteban4567890
    * easy way to buy items that visitors require from bazaar by clicking the text
  * Disable title and chat messages for Melon/Pumpkin Dicer by @Ghost-3
* **Improve Item Protection feature** by @LifeIsAParadox
  * protect item with shortcut "v"
  * indicator in form of a star

## What's Changed
* Nothing to see here by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/526
* Crystal hollows fetures by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/523
* Beacon Highlighter performance fix + Fix fire sales widget by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/521
* Fix chest value not getting price data under certain circumstances by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/522
* Update mayor cache every 20 minutes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/525
* Update IF conflict by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/529
* Remove 1.20.2 from version selection menu in issue templates by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/530
* Add the missing starter commission to the Dwarven HUD. by @Kaluub in https://github.com/SkyblockerMod/Skyblocker/pull/532
* Kuudra Features by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/519
* Disable title and chat messages for Melon/Pumpkin Dicer by @Ghost-3 in https://github.com/SkyblockerMod/Skyblocker/pull/534
* Add Visitor helper by @esteban4567890 in https://github.com/SkyblockerMod/Skyblocker/pull/535
* Search overlays for bz and ah by @olim88 in https://github.com/SkyblockerMod/Skyblocker/pull/537
* Add End HUD Widget by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/524
* Boulder Solver by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/540
* Item Quality (dungeon drops) by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/541
* Treasure Hoarder Puncher Commission fix by @Ghost-3 in https://github.com/SkyblockerMod/Skyblocker/pull/542
* center table components in tabhud by @btwonion in https://github.com/SkyblockerMod/Skyblocker/pull/543
* Check all door blocks and fix fairy room door by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/536
* Show the diff in the Powders widget by @Ghost-3 in https://github.com/SkyblockerMod/Skyblocker/pull/544
* Add Item Floor Tier to tooltip by @Fluboxer in https://github.com/SkyblockerMod/Skyblocker/pull/546
* Better location management by @Ghost-3 in https://github.com/SkyblockerMod/Skyblocker/pull/547
* Small search overlay changes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/548
* Fix powder hud not updating when commissions hud is disabled by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/550
* Improve secrets caching behaviour by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/545
* Spider's Den Server Widget by @Ghost-3 in https://github.com/SkyblockerMod/Skyblocker/pull/553
* Fix beacon highlights persisting after the boss dies by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/554
* use mod-publish-plugin by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/556
* Add Silverfish and Ice Fill Solvers by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/533
* Fix discoveries index by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/557
* Support the local memory cache for the API by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/558
* 4 small changes by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/561
* Improve Item Protection feature by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/562

## New Contributors
* @olim88 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/523
* @Ghost-3 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/534
* @esteban4567890 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/535
* @Fluboxer made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/541

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.17.0...v1.18.0
___
# Release 1.17.0

## Highlight
* Enderman Slayer Helper by @akarahdev
* fancy Party Finder GUI by @viciscat
* dungeon puzzle Waterboard Solver by @kevinthegreat1
* f3/m3 fire freeze staff timer by @KhafraDev
* f3/m3 guardian health display by @KhafraDev
* f5/m5 livid color title by @kevinthegreat1
* remove screens when switching island by @LifeIsAParadox
* Dungeon Score by @kevinthegreat1
* greatly enhanced dungeon score by @Emirlol
* Toggle Sky Mall Filter by @AzureAaron
* tips by @kevinthegreat1
* resource pack: recolored textures in dungeons (tripwire for now) by @btwonion
* Hypixels colouring to Dwarven Mines HUD by @Kaluub
* dungeon score below map by @Emirlol
* fancy_slot_lock.png by @Thsgun
* Correct Transparent Skin Pixels by @AzureAaron

## What's Changed
* Gift Giving Emblem by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/438
* Add f3/m3 fire freeze staff timer by @KhafraDev in https://github.com/SkyblockerMod/Skyblocker/pull/436
* Fix Integer Overflow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/439
* 1.20.3 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/443
* add f3/m3 guardian health display by @KhafraDev in https://github.com/SkyblockerMod/Skyblocker/pull/442
* Update Exeriment Solvers for 1.20.3/1.20.4 by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/437
* YACL 1.20.4 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/445
* Update mod to 1.16.0+1.20.3 by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/444
* Update Debug Mode by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/446
* Migrate to upstreamed EnumDropdownController by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/447
* Ignore invalid entity data exceptions & broken quiz question by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/449
* Ultimate rarity by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/450
* Increase shortcuts character limit & Reset griffin burrows on world change by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/451
* Update fabric.mod.json access widener by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/455
* Update Dungeon Puzzles by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/454
* Item Utils & Random Tests by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/456
* Suppress unknown scoreboard objective warnings by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/457
* remove screens when switching island by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/458
* Suppress badlion packet warnings by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/460
* Fix Fire Sales Widget by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/461
* More Compatible Colour Parsing by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/463
* Improve occlusion culling accuracy by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/464
* Durability Fix by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/465
* Migrate to Fabric Api ClientPlayerBlockBreakEvents by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/466
* Waterboard Solver by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/467
* Correct Transparent Skin Pixels by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/468
* Add Dungeon Score by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/469
* Two fixes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/472
* Audit Mixins by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/473
* Fix broken quiz question by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/474
* Toggle Sky Mall Filter by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/475
* Add Waterboard toggle by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/476
* Use vanilla translations by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/479
* Add tips by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/481
* Add dungeon score title and sound by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/480
* Add livid color title by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/482
* Fix Skin Transparency applying to player skins by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/477
* Support new epoch milli obtained timestamps by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/483
* Add sync when clearing matchState by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/471
* Loom 1.5 & JGit 6.8.0 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/484
* Fix tips triggering too much by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/485
* add new built-in texture pack for recolored textures in dungeons by @btwonion in https://github.com/SkyblockerMod/Skyblocker/pull/452
* Add Hypixels colouring to Dwarven Mines HUD. by @Kaluub in https://github.com/SkyblockerMod/Skyblocker/pull/488
* 1.20.4 & 1.20.2 only issues by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/490
* Update top aligned pack.mcmeta by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/492
* More tips by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/496
* Add a custom GUI for the Party Finder in dungeons by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/487
* Dungeons improvements. by @Kaluub in https://github.com/SkyblockerMod/Skyblocker/pull/493
* Changed tips from true random to non-repeating random by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/501
* Tic Tac Toe Refactor by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/504
* YACL 3.3.2 (Critical update) by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/506
* Handle rate limits by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/507
* Fix fishing timer appearing outside Skyblock. by @Kaluub in https://github.com/SkyblockerMod/Skyblocker/pull/508
* Add dungeon score calculation on client-side by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/500
* Texture size, draw and transparency by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/509
* Fix Active Effects widget by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/510
* Make fancy_slot_lock.png by @Thsgun in https://github.com/SkyblockerMod/Skyblocker/pull/505
* Lowercase party and search strings to ignore case by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/513
* Enderman Slayer Utilities by @akarahdev in https://github.com/SkyblockerMod/Skyblocker/pull/502
* Add anitas talisman fortune boost indicator next to the relevant crop by @Emirlol in https://github.com/SkyblockerMod/Skyblocker/pull/512

## New Contributors
* @KhafraDev made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/436
* @btwonion made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/452
* @Kaluub made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/488
* @Emirlol made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/501
* @akarahdev made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/502
* @Thsgun made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/505

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.16.0...v1.17.0
___

# Release 1.16.0 (1.20.3 & 1.20.4)

## Highlight
* Mythological Ritual Helper by @kevinthegreat1
* Wither & Blood Door Highlight by @kevinthegreat1
* Enigma soul waypoint by @AzureAaron
* Player Secrets Tracker by @AzureAaron
* ChestValue by @kevinthegreat1
* Waypoints API & Custom Dungeon Secrets by @kevinthegreat1
* Exotic Tooltip by @kevinthegreat1 and @StyStatic
* F3/M3 Fire Freeze Staff Timer by @KhafraDev
* F3/M3 Guardian Health Display by @KhafraDev
* Livid Color Highlight by @kevinthegreat1
* Fix unnoticed rooms in Secret Waypoints by @kevinthegreat1
* Fix minors bugs with Experiment Solvers by @kevinthegreat1
* Blobbercysts Glow by @AzureAaron
* Museum Item Obtained Tooltips (shows on item if already donated to museum) by @AzureAaron
* Add Config Button in Skyblock Menu by @kevinthegreat1
* Backpack Preview support Custom texture packs by @kevinthegreat1
* Fix Combo Filter by @AzureAaron

## What's Changed
* Mythological Ritual Helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/330
* AOTV & Pearl Secret Waypoints by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/381
* Update README.md by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/382
* Enigma Soul Waypoints by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/383
* Item Rarity Backgrounds compatibility with Backpack Preview by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/384
* Fix echo detection activating by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/385
* Refactor Backpack Preview by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/387
* Hypixel Api Proxy + Profile Id Caching by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/386
* Use Api Redirect by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/388
* Museum Item Cache by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/389
* Waypoints API & Custom Dungeon Secrets by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/390
* Fix #353 by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/391
* Exotic Tooltip & PriceInfoTooltip Cleanup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/393
* Player Secrets Tracker by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/394
* More cleanup by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/396
* Improve Diana Solver Trigger Accuracy by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/399
* Great Spook Emblem by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/400
* Issue template fixes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/402
* Prevent exception in fairy souls by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/403
* NIO Refactor by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/404
* The lost translation string by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/405
* Livid Color Highlight by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/406
* Square Item Rarity Background by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/407
* Fix fairy soul solver NPE if we can't connect to NEU repo by @alexiayaa in https://github.com/SkyblockerMod/Skyblocker/pull/409
* Update yacl to 3.3.0-beta.1 by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/410
* Shortcuts fix by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/411
* Fix Item Nbt Matching by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/412
* Fix Secret Waypoints by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/413
* Blobbercyst Glow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/414
* Fix Combo Filter by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/416
* Improve Obtained & Museum Item Tooltips by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/417
* Batched Rendering + Future Sodium Compat by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/415
* Hypixel API v2 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/419
* Workflow fixes + fix #401 by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/421
* Waypoint API by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/418
* trigger modpack by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/424
* Enhanced Museum Cache Error Handling by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/422
* Fix Garden Tab + Small Things by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/423
* Improve & Fix Compactor Preview by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/397
* Update ChestValue by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/428
* Add Wither & Blood Door Highlight by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/429
* Add Config Button in Skyblock Menu by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/430
* Update DiscordRPCManager by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/426
* Update MythologicalRitual by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/427
* Gift Giving Emblem by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/438
* Add f3/m3 fire freeze staff timer by @KhafraDev in https://github.com/SkyblockerMod/Skyblocker/pull/436
* Fix Integer Overflow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/439
* 1.20.3 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/443
* add f3/m3 guardian health display by @KhafraDev in https://github.com/SkyblockerMod/Skyblocker/pull/442
* Update Exeriment Solvers for 1.20.3/1.20.4 by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/437
* YACL 1.20.4 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/445

## New Contributors
* @KhafraDev made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/436

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.15.0...v1.16.0+1.20.4

___

# Release 1.16.0

## Highlight
* Mythological Ritual Helper by @kevinthegreat1
* Wither & Blood Door Highlight by @kevinthegreat1
* Enigma soul waypoint by @AzureAaron
* Player Secrets Tracker by @AzureAaron
* ChestValue by @kevinthegreat1
* Waypoints API & Custom Dungeon Secrets by @kevinthegreat1
* Exotic Tooltip by @kevinthegreat1 and @StyStatic
* Livid Color Highlight by @kevinthegreat1
* Fix unnoticed rooms in Secret Waypoints by @kevinthegreat1
* Blobbercysts Glow by @AzureAaron
* Museum Item Obtained Tooltips (shows on item if already donated to museum) by @AzureAaron
* Add Config Button in Skyblock Menu by @kevinthegreat1
* Backpack Preview support Custom texture packs by @kevinthegreat1
* Fix Combo Filter by @AzureAaron

## What's Changed
* Mythological Ritual Helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/330
* AOTV & Pearl Secret Waypoints by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/381
* Update README.md by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/382
* Enigma Soul Waypoints by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/383
* Item Rarity Backgrounds compatibility with Backpack Preview by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/384
* Fix echo detection activating by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/385
* Refactor Backpack Preview by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/387
* Hypixel Api Proxy + Profile Id Caching by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/386
* Use Api Redirect by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/388
* Museum Item Cache by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/389
* Waypoints API & Custom Dungeon Secrets by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/390
* Fix #353 by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/391
* Exotic Tooltip & PriceInfoTooltip Cleanup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/393
* Player Secrets Tracker by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/394
* More cleanup by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/396
* Improve Diana Solver Trigger Accuracy by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/399
* Great Spook Emblem by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/400
* Issue template fixes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/402
* Prevent exception in fairy souls by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/403
* NIO Refactor by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/404
* The lost translation string by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/405
* Livid Color Highlight by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/406
* Square Item Rarity Background by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/407
* Fix fairy soul solver NPE if we can't connect to NEU repo by @alexiayaa in https://github.com/SkyblockerMod/Skyblocker/pull/409
* Update yacl to 3.3.0-beta.1 by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/410
* Shortcuts fix by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/411
* Fix Item Nbt Matching by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/412
* Fix Secret Waypoints by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/413
* Blobbercyst Glow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/414
* Fix Combo Filter by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/416
* Improve Obtained & Museum Item Tooltips by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/417
* Batched Rendering + Future Sodium Compat by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/415
* Hypixel API v2 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/419
* Workflow fixes + fix #401 by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/421
* Waypoint API by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/418
* trigger modpack by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/424
* Enhanced Museum Cache Error Handling by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/422
* Fix Garden Tab + Small Things by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/423
* Improve & Fix Compactor Preview by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/397
* Update ChestValue by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/428
* Add Wither & Blood Door Highlight by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/429
* Add Config Button in Skyblock Menu by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/430
* Update DiscordRPCManager by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/426
* Update MythologicalRitual by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/427

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.15.0...v1.16.0

___

# Release 1.15.0

## Highlight
* New configuration frontend (YACL) by @AzureAaron
* Item Protection (`/skyblocker protectItem`) by @AzureAaron
* Item Rarity Backgrounds by @AzureAaron
* Item cooldown display by @Grayray75
* Creeper beam puzzle solver by @msg-programs
* Configure Flame height by @LifeIsAParadox
* Secret Waypoint Rendering Customization by @AzureAaron
* Optimize Drill Fuel and Picko Durability with Caching by @kevinthegreat1

## What's Changed
* 1.20.2 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/324
* YACL Config by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/328
* Config Tweaks by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/334
* Item Protection by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/335
* Use standardised license identifier by @Grayray75 in https://github.com/SkyblockerMod/Skyblocker/pull/320
* Update shortcuts description by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/342
* Item Rarity Backgrounds by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/340
* sync MRREADME.md with modrinth description by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/338
* Fix recipe book slot textures by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/343
* Add Support for Custom toString Function for Enum Dropdowns by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/344
* Item cooldown display by @Grayray75 in https://github.com/SkyblockerMod/Skyblocker/pull/332
* Update Loom and Gradle by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/345
* Hook actual durability for Pickonimbus/Drills by @alexiayaa in https://github.com/SkyblockerMod/Skyblocker/pull/341
* Optimize Scoreboard Stuff by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/346
* me.xrmvizzy -> de.hysky by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/348
* Fix potential NPE by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/352
* fix blaze by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/356
* Fix Golden Goblin Slayer showing up as Goblin Slayer on commission HUD by @alexiayaa in https://github.com/SkyblockerMod/Skyblocker/pull/347
* Refactor Utils by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/354
* Refactor NBT Parsing by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/350
* fix quick nav background texture by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/359
* update issue template by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/360
* Creeper beam puzzle solver by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/355
* Scheduler Multithreaded Support + Refactor by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/361
* Update Fetchur solver by @alexiayaa in https://github.com/SkyblockerMod/Skyblocker/pull/363
* Codec-based Test by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/367
* Optimize Drill Fuel and Picko Durability with Caching by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/366
* fix issue_template by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/369
* Refactor NEU Repo by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/364
* change flame height by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/370
* Secret Waypoint Rendering Customization by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/371
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/325
* New Message Feedback Prefix by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/373
* Remove unused quicknav translation strings by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/374
* Fix some HUD options resetting sometimes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/337
* Patch Float/Double Field Controller Bug by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/377

## New Contributors
* @alexiayaa made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/341

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.14.0...v1.15.0
___

# Release 1.14.0

## Highlight
* Dungeon Chest Profit Calculator!
* Emi integration
* Rare Drop Special Effects! Dungeon chest
* Reduce Network Bandwidth
* Hide Status Effect Overlay
* Personal Compactor/Deletor preview
* Add new dungeon rooms secret waypoints
* hidden relic helper
* Hide fake players in social interactions screen

## What's Changed
* Fix Place Stage figure by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/272
* Utils cleanup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/274
* Update webhook_translate.yml by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/275
* OptiFabric Compatibility by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/277
* Emi integration by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/278
* Readme fixes by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/276
* Dungeon bat by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/281
* Fix croesus helper by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/285
* change lbin to hysky.de api by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/286
* create the base64 fixer by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/283
* Fix RenderHelper#renderOutline color by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/288
* Rare Drop Special Effects! by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/289
* Cleanup by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/290
* Dev mode and refactor BackpackPreview by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/291
* lbin add shiny items by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/292
* Optimize Scheduler by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/295
* Update Quicknav pet button by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/296
* Reduce Network Bandwidth by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/297
* Dungeon Chest Profit Calculator! by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/294
* Century Emblem + Smol Refactor by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/299
* Hide Status Effect Overlay by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/298
* Modrinth Link by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/309
* fix the regexes for quicknav and add a fail-safe by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/301
* Personal Compactor/Deletor preview by @viciscat in https://github.com/SkyblockerMod/Skyblocker/pull/302
* Update Dungeon Secrets by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/306
* Improve fairy soul helper by @Grayray75 in https://github.com/SkyblockerMod/Skyblocker/pull/307
* Reduce SchedulerTest by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/308
* Optimize Base64 Replacer by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/311
* Hide fake players in social interactions screen by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/312
* Update beta.yml by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/313
* Locraw filter fix by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/314
* Fix Jolly Pink Rocks by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/315
* Update webhook_translate.yml by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/318
* Add hidden relic helper by @Grayray75 in https://github.com/SkyblockerMod/Skyblocker/pull/316
* Add profit calculator options and test by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/319
* Update rei and emi by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/293
* Translations update from hysky translate by @Weblate-LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/280

## New Contributors
* @viciscat made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/302
* @Grayray75 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/307

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.13.0...v1.14.0
___
# Release 1.13.0 (Dungeon Update)

## Highlight
* Dungeon Secrets by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/246
* Tic Tac Toe Solver by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/253
* Starred Mob Glow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/260
* Blaze Solver draws a line to the next blaze by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/248
* durability bar for Pickonimbus by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/259
* Fully configureable Fancy Tab HUD with ressourcepack by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/230
* Attribute Shard Info Display by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/263

## What's Changed
* Blaze Solver Enhancements by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/248
* add issue templates by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/251
* small quicknav storage cause work in rift now by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/252
* Add alternate hypixel address argument by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/255
* Fix Croesus Helper by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/257
* Tic Tac Toe Solver! by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/253
* Very important fix by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/261
* Starred Mob Glow by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/260
* improve DungeonBlaze.java by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/254
* fix 258 and add durability bar for Pickonimbus by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/259
* Catch exceptions in CustomArmorTrims#initializeTrimCache by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/262
* Fully configureable Fancy Tab HUD by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/230
* Dungeon Secrets by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/246
* Attribute Shard Info Display by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/263
* Translations update from hysky translate by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/245
* Create webhook_translate.yml by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/264
* Update webhook_translate.yml by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/265
* Fix minion widget displaying wrong info when player has 11/12 minions by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/267


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.12.0...v1.13.0
___
# Release 1.12.0

## Highlight
* Item and Armour customisation, see [#commands](https://github.com/SkyblockerMod/Skyblocker#commands) for more details by @AzureAaron

## What's Changed
* Add Item Renaming & Custom Armour Dye Colours by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/234
* Separate commands sent by skyblocker from the chat history by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/235
* Make IF a conflict by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/237
* Custom Armour Trims by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/238
* Lowercased server ip by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/244


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.11.1...v1.12.0
___
# Release 1.11.1

## Highlight
* Fixes made to the mod to ensure it works with the latest Hypixel changes by @AzureAaron
* Overlay for all TP items by @Julienraptor01 and @kevinthegreat1

## What's Changed
* Update buildrelease.yml by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/223
* Mixins refactor by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/213
* add cache for beta builds by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/224
* Add Overlays for ALL forms of TP by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/220
* Fix Croesus Helper by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/226
* Fix broken Hypixel detection by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/231
* Random refactors by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/229
* Fix dungeons death counter in the tab hud by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/233


**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.11.0...v1.11.1
___
# Release 1.11.0

## Highlight
* Crimson Isle, Rift, Garden visitor Tab Hud Improvements by @AzureAaron
* Fairy Souls Helper by @kevinthegreat1
* Experiments Solvers by @kevinthegreat1
* Mirrorverse Waypoints by @AzureAaron
* Implement Vampire Slayer Features by @Futuremappermydud

## What's Changed
* Rename zh_Hant.json to zh_tw.json by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/178
* Add sound notification to fishing helper by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/179
* 1.20 Port by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/150
* Crimson Isle Tab Hud Improvements by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/183
* DiscordRPC bug fixes and improvements by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/184
* Fairy Souls Helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/167
* Added Rift Tab Hud + 1 Rift related fix by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/185
* Fix recipe book search field not being selectable by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/187
* Fix chat ad filter by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/188
* Workflow fix discord character limit by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/180
* Experiments Solvers by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/186
* Add Mirrorverse Waypoints + Rift Fixes by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/189
* Implement Vampire Slayer Features by @Futuremappermydud in https://github.com/SkyblockerMod/Skyblocker/pull/191
* Add Reparty Auto Rejoin by @koloiyolo in https://github.com/SkyblockerMod/Skyblocker/pull/176
* Add Motes Price Tooltip by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/192
* Fix dragged items not rendering by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/193
* Add Vampire Minion by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/194
* Title container by @Futuremappermydud in https://github.com/SkyblockerMod/Skyblocker/pull/196
* Loom 1.3 by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/197
* Clean up by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/151
* Truncate text in the recipe book by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/198
* Sort + Colourize Blessings by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/200
* Skyblock Levels fixes + Tab Hud improvements by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/201
* Rendering Improvements, Fixes + Occlusion Culling by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/204
* Item fixer upper rewrite by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/203
* Shortcuts by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/195
* Add Dark Auction Tab Hud by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/205
* Fix ads filter triggering when it shouldn't by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/206
* Add show off message filter by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/207
* Garden Tab Hud Improvements by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/208
* Hide spammed warnings by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/209
* Fix hotbar lock rendering mixin by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/211
* Add new trophy fishing emblem by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/212

## New Contributors
* @Futuremappermydud made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/191
* @koloiyolo made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/176

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.10.0...v1.11.0

___
# Release 1.10.0

## Highlight
* Custom Tab HUD by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/137
* Fishing Helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/157
* REI Compatibility by @lantice3720 in https://github.com/SkyblockerMod/Skyblocker/pull/148
* Barn solvers by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/134

## What's Changed
* Translations update from hysky translate by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/142
* Barn solvers by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/134
* Dungeon map scale adjustment customization  by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/127
* Add option to hide empty tooltips in inventories. by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/135
* Translations update from hysky translate by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/144
* There is now 240 fairy souls! by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/138
* Translations update from hysky translate by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/149
* minor updates by @Fix3dll in https://github.com/SkyblockerMod/Skyblocker/pull/122
* Migrated to ClientReceiveMessageEvents and some fixes by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/131
* Renamed container package to gui and added docs by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/145
* Translations update from hysky translate by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/153
* REI Compatibility by @lantice3720 in https://github.com/SkyblockerMod/Skyblocker/pull/148
* Api migration, config command, and cleanup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/154
* Translations update from hysky translate by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/155
* Refactors & docs by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/156
* return instead of assign by @Fix3dll in https://github.com/SkyblockerMod/Skyblocker/pull/158
* Translations update from hysky translate by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/159
* Add Fishing Helper by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/157
* Update Loom and Gradle by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/163
* Livid color by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/162
* fix repository update by @Fix3dll in https://github.com/SkyblockerMod/Skyblocker/pull/165
* remove backup LBIN server because it desn't exist anymore by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/168
* fixing missing strings by @PumpkinXD in https://github.com/SkyblockerMod/Skyblocker/pull/170
* Translations update from hysky translate by @LifeIsAParadox in https://github.com/SkyblockerMod/Skyblocker/pull/166
* Replace tab/playerlist HUD with a more fancy version by @msg-programs in https://github.com/SkyblockerMod/Skyblocker/pull/137
* Add Dungeon Map Placement Screen by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/169

## New Contributors
* @msg-programs made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/135
* @lantice3720 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/148
* @PumpkinXD made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/170

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.9.0...v1.10.0
___
# Release 1.9.0

Supports 1.19.4

## What's Changed
* Fix trivia solver glitch by @TheColdPot in https://github.com/SkyblockerMod/Skyblocker/pull/89
* optimize Dwarven HUD & add draggable config by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/93
* Use official hypixel wiki for WikiLookup by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/94
* Corrections + Update by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/99
* Fix Fetchur solver not working by adding typo'ed variant by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/100
* Update GSON and remove old adapter by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/95
* Adding QuickNav Customization by @MiraculixxT in https://github.com/SkyblockerMod/Skyblocker/pull/111
* Fix multiple README badges by @triphora in https://github.com/SkyblockerMod/Skyblocker/pull/110
* Add Chinese translation by @catandA in https://github.com/SkyblockerMod/Skyblocker/pull/113
* Fixes crash with WikiLookup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/114
* Fixed IndexOutOfBoundsException in WikiLookup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/118
* fix LBIN by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/119
* Update to 1.19.3 by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/109
* Support for 1.19.4 & Cleanup by @kevinthegreat1 in https://github.com/SkyblockerMod/Skyblocker/pull/123
* account for the easter name change and refactor slightly by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/125
* Update gradle & mr version by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/126
* fix msg filter by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/128
* Fix config loading by @AzureAaron in https://github.com/SkyblockerMod/Skyblocker/pull/124
* port UpdateChecker to java.net.http by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/129
* Move Discord RPC connection to JOIN event + refactor by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/130
* Changes to quicknav tabs (Fixes and Additions) by @Julienraptor01 in https://github.com/SkyblockerMod/Skyblocker/pull/132
* More I18n for config by @catandA in https://github.com/SkyblockerMod/Skyblocker/pull/115
* Add Japanese by @hirochisan in https://github.com/SkyblockerMod/Skyblocker/pull/139

## New Contributors
* @TheColdPot made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/89
* @Julienraptor01 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/99
* @MiraculixxT made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/111
* @triphora made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/110
* @catandA made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/113
* @kevinthegreat1 made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/114
* @AzureAaron made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/124

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.8.2...v1.9.0

___
# Release 1.8.2

## Fixes
* Fix status bars not working after new Skyblock update by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/b3a7de41788209dab1d1f453e8b8630169096018
* Fix backpack preview not updating preview content after new Skyblock update by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/f681ad65e73b12ccd01d1fa8184a4b0abc3ee3c2
* Fix the url of the meteordev repository by @Username404-59 in https://github.com/SkyblockerMod/Skyblocker/pull/84
* Update PriceInfoTooltip.java by @Fix3dll in https://github.com/SkyblockerMod/Skyblocker/pull/86
* Fix update notification not showing on first start-up by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/26e6a755c002a56db415d9b219ffafefbe384537

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.8.1...v1.8.2
___
# Release 1.8.1

Fixes
* Fix crash on disconnect by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/7a8ad1e4f6a7cc3e685a5199a5dd0ca0049c61ff
* Fix item price tooltip not working with some languages by @Fix3dll in https://github.com/SkyblockerMod/Skyblocker/pull/74
* Fix spirit sceptre and other flower items having the wrong texture in the item list by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/84097869dc18443660511e656885498beb3c6bc9
* Fix "Team Treasurite Member Slayer" not showing up in commissions HUD by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/55524d92f3a15b68a52a0ea5edc9ba3765a781bb

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.8.0...v1.8.1
___
# Release 1.8.0

New Feature
* Added support for moving fancy bars by @ADON15c in https://github.com/SkyblockerMod/Skyblocker/pull/72
* Add option to use 1.8 farmland hitbox by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/678025b21af4d45518a382b546c14fb12f131114
* multi-profile support for backpack preview by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/75918834349f1068557716142e342a7d01356040

Fixes
* Fix some items having the wrong texture by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/pull/71
* reparty one at a time by @KonaeAkira in https://github.com/SkyblockerMod/Skyblocker/commit/aa5cf6bb18e84d604880ef37f2bda7250feaad2e

New Contributors
* @ADON15c made their first contribution in https://github.com/SkyblockerMod/Skyblocker/pull/72

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.7.0...v1.8.0
___
# Release 1.7.0

New Feature
* Commission HUD by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/55
* Rewrote status bars again by @ExternalTime in https://github.com/SkyblockerMod/Skyblocker/pull/68

Fixes
* Replace bootleg events with fabric api events by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/66
* Replace DiscordIPC library with a more modern one by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/69
* fixed crash on itemtooltip on legacy timestamps by @LifeIsAParadox
* Updated Trivia @LifeIsAParadox

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.6.3...v1.7.0
___
# Release 1.6.3

Fixes
* fix crash when not hovering over a slot while trying to use wikilookup by @TacoMonkey11 in https://github.com/SkyblockerMod/Skyblocker/pull/64
* Quick fix for fancybar and skyblock check for price info fetcher by @Fix3dll in https://github.com/SkyblockerMod/Skyblocker/pull/63
* Replaced most assertions with proper error handling by @ExternalTime in https://github.com/SkyblockerMod/Skyblocker/pull/65
* Fix crash when recipe in neurepo is wrong formated @LifeIsAParadox
* Use config path provided by Fabric API @KonaeAkira

**Full Changelog**: https://github.com/SkyblockerMod/Skyblocker/compare/v1.6.2...v1.6.3
___
# Release 1.6.2

Fixes
* filter for mana consumption message from action bar by @Fix3dll in https://github.com/LifeIsAParadox/Skyblocker/pull/61
* lowestbin

added french translate by @edgarogh

**Full Changelog**: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.6.1...v1.6.2
___
# Release 1.6.1

Fixes
* PriceInfoTooltip fixes by @Fix3dll in https://github.com/LifeIsAParadox/Skyblocker/pull/56
* quick and small change by @Fix3dll in https://github.com/LifeIsAParadox/Skyblocker/pull/57
* backpack preview without shift by @Fix3dll in https://github.com/LifeIsAParadox/Skyblocker/pull/60


**Full Changelog**: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.6.0...v1.6.1
___
# Release 1.6.0

This release only support 1.18.x

Skyblocker now supports 1.18.2 but requires minimum **fabricloader** version of 0.13.11

New Features
* Add backpack preview by @KonaeAkira in https://github.com/LifeIsAParadox/Skyblocker/pull/40
* Added Update Notification by @TacoMonkey11 in https://github.com/LifeIsAParadox/Skyblocker/pull/36

Fixes
* Fix item search not including lore by @KonaeAkira in https://github.com/LifeIsAParadox/Skyblocker/pull/37
* Updated fetchur solver by @ExternalTime in https://github.com/LifeIsAParadox/Skyblocker/pull/41
* customizable and improved item tooltip by @Fix3dll in https://github.com/LifeIsAParadox/Skyblocker/pull/44
* Added simple scheduler for recurring and delayed tasks by @ExternalTime in https://github.com/LifeIsAParadox/Skyblocker/pull/39
* Fix RPC crash by @TacoMonkey11 in https://github.com/LifeIsAParadox/Skyblocker/pull/45
* Use the new scheduler and use fabricLoader to get config dir by @KonaeAkira in https://github.com/LifeIsAParadox/Skyblocker/pull/49
* little fix for other items, change TimerTask to Scheduler by @Fix3dll in https://github.com/LifeIsAParadox/Skyblocker/pull/46
* Rewrote chat listener interface to use fabric events api by @ExternalTime in https://github.com/LifeIsAParadox/Skyblocker/pull/53
* migrate from log4j to slf4j by @Lifeisaparadox
* Fix RPC crash by @Lifeisaparadox
* Fix Backpack preview crash by @Lifeisaparadox

added Indonesian translate by @null2264
added russian translate by @HyperSoop

New Contributor
* @Fix3dll made their first contribution in https://github.com/LifeIsAParadox/Skyblocker/pull/44

**Full Changelog**: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.5.0...v1.6.0
___
# Release 1.5.0

New Features
* Added Wiki Lookup by @TacoMonkey11 in https://github.com/LifeIsAParadox/Skyblocker/pull/30
* Discord Rich Presence by @TacoMonkey11
* Quicknavigation by @KonaeAkira
* Recepe book by @KonaeAkira

Fixes
* Simplified drawing of status bars by @ExternalTime in https://github.com/LifeIsAParadox/Skyblocker/pull/29
* Added Discord Rich Presence with a few other small fixes by @TacoMonkey11 in https://github.com/LifeIsAParadox/Skyblocker/pull/31
* Make the item list display in the recipe book by @KonaeAkira in https://github.com/LifeIsAParadox/Skyblocker/pull/33
* Add recipe view to item list by @KonaeAkira in https://github.com/LifeIsAParadox/Skyblocker/pull/35
* Added inventory wiki lookup + small bug fixes + DiscordRPC cycle option by @TacoMonkey11 in https://github.com/LifeIsAParadox/Skyblocker/pull/34

New Contributors
* @TacoMonkey11 made their first contribution in https://github.com/LifeIsAParadox/Skyblocker/pull/30
* @KonaeAkira made their first contribution in https://github.com/LifeIsAParadox/Skyblocker/pull/32

**Full Changelog**: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.4.3...v1.5.0
___
# Release 1.4.3

changed dependency Skyblocker requires minimum **fabricloader** 0.12.11

Fixes
* security fix 

Full Changelog: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.4.1...v1.4.2
___
# Release 1.4.2

supporting 1.18.x

Fixes
* Simplified ad filter implementation by @ExternalTime in #28

Full Changelog: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.4.1...v1.4.2
___
# Release 1.4.1

Fixes
* Fixed color terminal solver not working for light blue color by @ExternalTime in #27
* Cleaning in PriceInfoTooltip by @Zailer43 in #26

New Contributor
* @Zailer43 made their first contribution in #26

Full Changelog: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.4.0...v1.4.1
___
# Release 1.4.0

New features
* Added npc, lbin price into tooltip by @LifeIsAParadox
* Added museum info into tooltip by @LifeIsAParadox

Full Changelog: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.3.0...v1.4.0
___
# Release 1.3.0

New features
* Added feature changing lever hitboxes to ones from 1.8 by @ExternalTime in https://github.com/LifeIsAParadox/Skyblocker/pull/23

Full Changelog: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.2.2...v1.3.0
___
# Release 1.2.2

Fixes
* Small status bar changes by @ExternalTime in #21
* Fixed crash on opening color terminal with unknown color by @ExternalTime in #22

Full Changelog: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.2.1...v1.2.2
___
# Release 1.2.1

Fixes
* Various fixes by @ExternalTime in #20

**Full Changelog**: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.2.0...v1.2.1
___
# Release 1.2.0

New features
* F7 Terminal Solver: Order, Color, Name by @ExternalTime in #19
* Auto highlight Blaze puzzle by @LifeIsAParadox
* Added bazaar price to tooltip by @LifeIsAParadox

Fixes
* Small fixes to solvers by @ExternalTime in #16
* Fixed status bar parsing when using healing wands by @ExternalTime in #18
* Blaze outline off center fix @LifeIsAParadox

added German language

**Full Changelog**: https://github.com/LifeIsAParadox/Skyblocker/compare/v1.1.0...v1.2.0
___
# Release 1.1.0
Now using semantic Versioning \
thanks to @ExternalTime for the fixes and for implementing the new feature

New features
* added reparty /rp #14
* Added absorption bar on top of health bar (currently the bar length for absorption is really tiny, if you have an idea how to implement it better post a suggestion here or in the skyblocker discord). #9


Fixes
* fixed health bar always full visual bug #9
* fixed lag when opening inventory for the first time #12
* and other fixes #

___
# Release 1.0.7.1

* small fix
* fixed bug in health and map inside dungeon

___
# Release 1.0.7

* bugfixes
* add spam filter [thanks to Dessahw aka  ExternalTime] #5
* add Blaze Solver

___
# Skyblocker Fabric 1.17.1

This release updates the skyblocker mod to mc version 1.17.
This is the first time I created/edited a mod.
