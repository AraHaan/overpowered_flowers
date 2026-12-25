# Changelog

1.0.1:
- Fixed issue where Recipes would fail to work in Minecraft 1.21.x and 26.x.
  - In 26.x this was making it to where any world would fail to load properly as well.
  - In 1.21.2 Mojang did a war crime by changing the way recipes should be structured in the json which is a problem as it means doing a separate 1.21 branch for >= 1.21.2 which is a pain to keep all java code in sync with all Minecraft versions the mod supports...
- Fixed an issue in 26.3+ where the loot tables were having issues do to a minor breaking change Mojang did.

1.0.0:
- Initial Release.
