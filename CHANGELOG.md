# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Changed

- Updated to OneConfig 1.12.1
- Raised the minimum Fabric Loader version to 0.19.5
- Improved performance while rain or snow is visible, mainly with IRL weather
- Settings that do nothing because PolyWeather is off, or because IRL weather sets them, are grayed out, and so is Enable Sounds while the chosen weather is Clear or Snow

### Fixed

- Fixed rain having no splashes or sounds in dry and snowy biomes on 1.8.9 and 1.21.1
- Fixed IRL weather only working after a restart when it was turned on in the settings
- Fixed your approximate location ending up in the log if the location service returned an unreadable one

## [1.3.5] - 2026-12-19

### Added

- Added support for Minecraft 26.4.1

### Fixed

- Fixed custom skies and shaders ignoring the chosen weather on 1.8.9 and 1.21.1
- Weather intensity changes now apply right away on 1.8.9 and 1.21.1

## [1.3.4] - 2026-12-09

### Added

- Added support for Minecraft 26.4

### Changed

- Updated to OneConfig 1.11.2

### Removed

- Dropped support for Minecraft 1.21.4–1.21.10

## [1.3.3] - 2026-11-23

### Fixed

- Fixed PolyWeather weather being ignored by Cera's custom sky, light maps and shaders on 1.8.9

## [1.3.2] - 2026-11-17

### Changed

- Updated to OneConfig 1.8.0

## [1.3.1] - 2026-11-02

### Changed

- Updated to OneConfig 1.2.10

### Fixed

- Fixed snow not always being snow on 1.8.9 when paired with Argentum
- Fixed snow showers showing as rain with IRL weather
- Fixed the mod icon missing in Prism Launcher and Mod Menu (#15)

## [1.3.0] - 2026-09-15

### Added

- Added support for Minecraft 26.3
- Added support for Minecraft 1.8.9

### Changed

- Updated to OneConfig 1.2.0

## [1.2.3] - 2026-07-26

### Changed

- Updated to OneConfig 1.0.7

### Fixed

- Fixed the game crashing on launch if you live in a timezone with a fractional UTC offset (e.g. UTC+05:30)
- Fixed some invalid API responses causing the game to crash
- Fixed IRL weather being shifted by the local UTC offset

## [1.2.2] - 2026-07-24

### Fixed

- Fixed a generally harmless invalid mixin on 1.21.1–1.21.5 and 1.21.11–26.2

## [1.2.1] - 2026-07-19

### Changed

- Disabled PolyWeather by default (#14)

## [1.2.0] - 2026-07-16

### Added

- Initial stable release for 1.21.1–26.2
- Added weather sounds

### Changed

- Updated to OneConfig 1.0.0-beta.7

### Removed

- Removed the `/polyweather` command
- Dropped support for Forge 1.8.9 and 1.12.2

### Fixed

- Fixed storm weather allowing sleeping in beds in singleplayer

## [1.0.0] - 2023-11-24

### Added

- Initial release
