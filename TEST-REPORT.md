# Xcrate 0.2.0 test report

Target: Paper 1.21.11 / Java 21

## Passed

- `RewardOddsSelfTest`: 10 deterministic checks passed.
- Seeded distribution smoke test: 200,000 rolls passed expected 4%, 76%, and 20% no-reward frequency tolerances.
- `plugin.yml` and `config.yml` parse as valid YAML.
- ZIP archive integrity and expected source/resource files are checked before delivery.
- Paper's official 1.21.11 API documentation confirms the referenced API version line, particle constants, inventory creation overload, and configuration ItemStack accessor exist.

## Not passed / not run

- Full Java plugin compilation was not run: Gradle is not installed in this environment, and network access is unavailable to download Gradle or the Paper API dependency.
- Plugin enable/startup, GUI interaction, reward storage round-trip, opening animations, and key/block interaction were not run on a live Paper 1.21.11 server.
- ItemsAdder/Oraxen adapters are not present, and rarity threshold editing is not implemented.

Do not treat this report as a live-server certification. Build with Gradle and test on Paper 1.21.11 before production use.
