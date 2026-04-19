# Belt Swap

Client-side Mindustry mod: hold a key + left-click a belt to replace the entire directional belt chain with the belt type you currently have selected.

Works on vanilla servers — the server just sees ordinary place/break build commands.

## Features

- Default key: **C** (rebindable in `Settings > Controls > Belt Swap`)
- Walks only the directional chain:
  - forward via the tile's output rotation
  - backward via neighbors whose output points at the current tile
- Parallel belts next to the chain are **not** touched.
- Uses normal `BuildPlan`s, so it's fully multiplayer-safe.

## Install

Grab `belt-swap.jar` from the [latest release](../../releases/latest) and drop it into your Mindustry `mods/` folder.

| Platform | Path |
|---|---|
| Steam (Linux) | `~/.local/share/Steam/steamapps/common/Mindustry/saves/mods/` |
| Steam (Windows) | `%APPDATA%\Mindustry\mods\` |
| Steam (macOS) | `~/Library/Application Support/Mindustry/mods/` |
| Standalone (Linux) | `~/.local/share/Mindustry/mods/` |
| Standalone (Windows) | `%APPDATA%\Mindustry\mods\` |

Or open Mindustry → Mods, click the folder icon — it opens the right directory.

Restart Mindustry after dropping the jar in.

## Requirements

- Mindustry v7, build ≥ 157
- Java-enabled desktop build (the slim mobile builds without a Java runtime will not load this)

## Build from source

```sh
./gradlew jar
```

Output: `build/libs/belt-swap.jar`

## License

MIT
