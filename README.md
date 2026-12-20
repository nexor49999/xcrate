# Xcrate 0.2.0 — Paper 1.21.11

Target server: **Paper 1.21.11**  
Required Java: **21**

## Build
Install JDK 21 and Gradle 8.7 or newer, then run:

```bash
gradle build
```

The JAR is created at `build/libs/Xcrate-0.2.0.jar`.

## Admin commands

- `/ccr` — Open the administration menu.
- `/ccr create <id>` — Create a crate.
- `/ccr addreward <id> <chance>` — Add the item in your main hand with the given percent chance.
- `/ccr setchance <id> <index> <chance>` — Change a reward chance (indexes start at 1).
- `/ccr delreward <id> <index>` — Remove a reward.
- `/ccr key <id>` — Give yourself a key for that crate.
- `/ccr delete <id>` — Delete a crate and its configuration.

The reward menu also allows adding the held item at 1%, changing a selected reward's chance, and deleting it. Click the crate block after binding it in the manager menu.

## Implemented in this build

- Multi-crate administration GUI with paging for more than 45 crates.
- Reward list and per-reward chance editor.
- Chance validation: total configured reward chances cannot exceed 100%.
- Actual weighted percentage roll. Any unused part of the 100% range is an explicit no-reward outcome.
- Keys are marked with PersistentDataContainer and only open their matching crate.
- One key is consumed per valid opening; a key is not consumed if the crate has no valid rewards.
- Protected GUI clicks and drags, including the opening animation inventory.
- Opening animation with a selected visual effect and reward reveal.
- Decorative glass layout editor with independently placed/removed pane slots and selectable colors.
- Block binding by clicking a block, duplicate binding prevention, and protection against non-admin breaking.
- Config persistence and backwards reading of the first starter's reward-list and comma-separated block-location formats.
- ItemStack cloning and Bukkit serialization are used so standard Bukkit item metadata is retained.

## Important compatibility notes

- Each crate supports up to 21 rewards in this build. The crate list itself is paginated and supports more than 45 crates.
- Custom ItemsAdder/Oraxen furniture/block recognition is not implemented in this version. A block can be bound by its clicked block location, but vendor-specific furniture/block APIs still need dedicated adapters.
- Rarity names use the default fixed thresholds (Legendary below 5%, Mythic below 10%, Rare below 20%, Uncommon below 40%, then Common). Editing those thresholds in-game is not included yet.
- Standard Bukkit item metadata is cloned and persisted. Third-party item plugins may store additional data in ways that require their own tested adapter; do not assume every custom item format has been verified.
- This project has not been run inside a live Paper server here, and a full Paper API compile could not be run because the build environment has no Gradle installation or network access to download Gradle/Paper dependencies. Run `gradle build`, then test on a Paper 1.21.11 server before production use.
- The chance values are literal percentages. For example, a reward at 4% has a 4% roll chance. If all rewards add up to 80%, the remaining 20% means no reward is awarded.

## Local smoke test

The pure percentage-selection code can be tested without Paper using:

```bash
./scripts/test-odds.sh
```

This compiles the standalone odds helper with Java 21 and performs deterministic boundary and 200,000-roll distribution checks.

## Build a JAR using GitHub Actions (no local Gradle required)

1. Create a new empty repository on GitHub.
2. Upload the contents of this project folder, including the hidden `.github` folder.
3. Open the repository's Actions tab and select "Build Xcrate".
4. Wait for the workflow to finish successfully.
5. Open the completed workflow run and download the artifact named `Xcrate-Paper-1.21.11`.
6. Extract the downloaded artifact ZIP. Put the `.jar` inside your server's `plugins` folder, then restart the server.

The workflow compiles against Paper API 1.21.11 using Java 21 and uploads the plugin JAR. A successful build does not replace testing on a live Paper 1.21.11 server.
