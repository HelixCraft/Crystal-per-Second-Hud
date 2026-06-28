# Crystal per Second HUD

A modern Fabric mod that displays End Crystals destroyed per second (CPS) as an in-game HUD overlay. Supports Minecraft **1.21 – 1.21.11** and **26.1** via Stonecutter multi-version builds.

## Features

- **CPS Tracker** — Tracks End Crystal destructions in real-time
- **Instant & Smoothed Modes** — Switch between reactive (last 3 intervals averaged) and window-based (count over 1s) CPS calculation
- **Editable HUD** — Drag, resize, and reposition the HUD in-game via the editor screen (press **H**)
- **Configurable** — Toggle background, borders, text shadow, CPS label, green highlight, and smoothing from the editor popup
- **Persistent Settings** — All preferences saved to `config/crystal-per-second-hud.json`

## Requirements

- Minecraft 1.21 – 1.21.11 or 26.1
- Fabric Loader ≥0.19.3
- Fabric API

## Usage

1. Install the mod in your `mods` folder along with Fabric API
2. Join a world — the HUD appears in the top-right corner by default
3. Press **H** to open the editor, then drag the HUD or click the gear icon (⚛) to configure options

### Crystal Optimizer Compatibility

This mod is compatible with most crystal optimizer mods (Marlow's Crystal Optimizer, Walksy Crystal Optimizer, CrystalAccelerator, G1ax Tweak Mode). It counts crystal destructions via `Player.attack()` — as long as the optimizer does not bypass that method, CPS displays correctly. Known limitation: **G1ax Crystal Optimizer (Default Mode)** bypasses vanilla attack paths and may result in lower CPS readings.

### Editor Options

| Option | Description |
|---|---|
| Background | Toggle dark background box |
| Borders | Toggle white border around the HUD |
| Text Shadow | Toggle text shadow rendering |
| Show "CPS" | Show/hide the "CPS" label suffix |
| Green When Active | Color text green when CPS > 0 |
| Smooth CPS | Switch to window-based CPS (count over 1s) |

## Building

```bash
./gradlew build
```

Builds for all supported versions. Output jars are in each version's `build/libs/` directory.

To build for a specific version:

```bash
./gradlew :1.21.4:build
```

## Development

This project uses [Stonecutter](https://github.com/kikugie/stonecutter) for multi-version support. Version-conditional code is handled via Stonecutter preprocessor comments (`//? if`, `//? else`).

Active development version: `1.21.4`

## License

CC0 1.0 Universal — feel free to use, modify, and distribute.
