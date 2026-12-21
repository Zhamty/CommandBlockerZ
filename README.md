# CommandBlockerZ

CommandBlockerZ is a fork of [EasyCommandBlocker](https://github.com/Ajneb97/EasyCommandBlocker) by Ajneb97. It blocks commands on Minecraft servers and proxies, hides commands from tab completion, and keeps the old commands and permissions working so existing setups can migrate without rewriting their config.

Supported platforms: **Spigot / Paper, Velocity and Waterfall / BungeeCord**.

## Features

- Block commands globally or by group, with configurable actions (message, sound, title).
- Hide commands from tab completion, including on proxy networks with ViaVersion.
- Whitelist mode: allow only the commands you explicitly define.
- Works on backend servers and proxies, with plugin messaging support between them.
- Legacy-compatible: `/easycommandblocker` and `/ecb` are aliases of `/commandblockerz`, and `easycommandblocker.*` permissions are still accepted.

## Commands and permissions

| Command | Description |
| --- | --- |
| `/commandblockerz reload` | Reloads the configuration. Aliases: `/cbz`, `/easycommandblocker`, `/ecb`. |

| Permission | Description |
| --- | --- |
| `commandblockerz.admin` | Allows using the admin command. |
| `commandblockerz.bypass.commands` | Allows using blocked commands. |
| `commandblockerz.bypass.tab` | Shows all commands in tab completion. |
| `commandblockerz.tab.<group>` | Shows the commands assigned to that tab group. |

The equivalent `easycommandblocker.*` permissions are also accepted. See `config.yml` for all options.

## Building from source

Requires **JDK 21 or newer** and Maven.

```bash
git clone https://github.com/zhamty/CommandBlockerZ.git
cd CommandBlockerZ
mvn clean package
```

The jar is written to `target/CommandBlockerZ-<version>.jar`. Drop it into the `plugins` folder of your Spigot/Paper server, Velocity proxy or Waterfall/BungeeCord proxy. ProtocolLib and ViaVersion are optional soft dependencies.

## Update notifications

Automatic update checking is currently disabled because CommandBlockerZ is not published on a plugin platform yet. No update requests are sent.

## Credits and license

This is a fork of EasyCommandBlocker, created by **Ajneb97**, and is distributed under the **MIT License**. The original copyright notice is preserved in `LICENSE`; see `NOTICE` for attribution details.

If you want to support development, use the Sponsors button on the [GitHub repository](https://github.com/zhamty/CommandBlockerZ).
