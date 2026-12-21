# Changelog

## 2.0.0 - 2026-12-21

- Fork renamed from EasyCommandBlocker to CommandBlockerZ.
- Java package moved from `ecb.ajneb97` to `com.zhamty.commandblockerz`.
- Main classes renamed to `CommandBlockerZ` on Spigot, Velocity and Waterfall.
- Main command is now `/commandblockerz` (alias `/cbz`); `/easycommandblocker` and `/ecb` are kept as legacy aliases.
- Permissions renamed to `commandblockerz.*`; the old `easycommandblocker.*` permissions are still accepted.
- Tab group permissions are now `commandblockerz.tab.<group>`; `easycommandblocker.tab.<group>` is still accepted.
- Default action messages now use the `[CBZ]` prefix instead of `[ECB]`.
- Automatic update checking disabled until the plugin is published on a platform; no requests are made to the SpigotMC update API.
- Build updated to Java 21 and maven-shade-plugin 3.6.0.

### Migration notes

- API users must replace imports of `ecb.ajneb97.*.api.CommandBlockedEvent` with `com.zhamty.commandblockerz.*.api.CommandBlockedEvent`. This is a breaking change.
- Config files do not need to be changed: old commands, permissions and the plugin messaging channel (`ecb:channel`) remain compatible.
- Server owners using a custom `main` entry in another tool must update it to `com.zhamty.commandblockerz.spigot.CommandBlockerZ` (or the Velocity/Waterfall equivalent).
