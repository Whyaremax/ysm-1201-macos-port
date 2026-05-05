# 1201 MacOS Port

Independent Forge `1.20.1` compatibility overlay for `Yes Steve Model 2.6.2`.

This project is **not affiliated with, endorsed by, or related to the CFPA Team YSM project**. It is a separate compatibility effort focused on letting a macOS client join an unchanged Forge `1.20.1` server without the original native `ysm-core` macOS gap hard-failing the mod at startup.

## What This Repo Is

- A small Java overlay that repackages the official `ysm-2.6.2-forge+mc1.20.1-release.jar`
- A macOS compatibility bootstrap that replaces the original native loader gate
- A fail-soft client packet bridge for the native `ByteBuffer` sync path
- A first playable milestone aimed at **joinability and safe degradation first**

## What This Repo Is Not

- Not an official YSM release
- Not a full renderer parity port
- Not a redistribution of the original proprietary YSM jar or its bundled native libraries
- Not a server rewrite

## Current Behavior

The current overlay keeps the official mod identity and channel/version behavior, but changes the client-side startup/runtime boundary:

- macOS can enter a Java compatibility mode instead of failing the native load gate
- the client-side native `ByteBuffer` sync path is intercepted and fail-softed
- unsupported live payloads are classified and logged as:
  - raw pack/container shaped
  - cache-derived state
  - opaque sync
- the first milestone prioritizes:
  - launching on macOS
  - joining an unchanged Forge `1.20.1` server
  - not crashing on YSM sync traffic

It does **not** yet claim full YSM visual parity.

## Support
Discord: https://discord.gg/h6Gy9EgcWj

## Build

This repo expects the official jar to exist one directory up at:

`../ysm-2.6.2-forge+mc1.20.1-release.jar`

That jar is used as a local build input and is intentionally **not** stored in this repo.

Build with:

```bash
GRADLE_USER_HOME=.gradle-user-home ./gradlew build
```

Output:

`build/libs/ysm-2.6.2-forge+mc1.20.1-macos-compat-2.6.2-forge+mc1.20.1-macos-compat1.jar`

## Credit

- Thanks to [OpenYSM/YSMParser](https://github.com/OpenYSM/YSMParser) for public parser work that helped inform the asset/runtime direction around YSM compatibility.

## License

This overlay repo is released under the MIT License.

That license applies to the code and docs in this repo only. Rights for the original YSM jar, assets, bundled natives, and any other upstream materials remain with their respective authors.
