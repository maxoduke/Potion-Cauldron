# NeoForge 1.21 port referencing Fabric 1.21 Stable

1.21/fabric/stable -> 1.21/neoforge

## Porting status

- [x] Block implementation
  - Potion cauldron block
  - Block entity
  - Block entity renderer
  - Cauldron interactions
  - Persistence
  - Multiplayer synchronization

- [x] Commands
  - Config reload command

- [x] Configuration
  - Config loading/saving
  - Client/server config synchronization

- [x] Mixins
  - Fabric mixins migrated to NeoForge equivalent

- [x] Networking
  - Payload registration
  - Config synchronization
  - Particle synchronization

- [x] Utilities
  - Particle helpers
  - Shared utilities

- [x] FabricInitializer.java
  - Replaced with NeoForge mod entrypoint

- [x] PotionCauldron.java
  - Deferred registers
  - Block/entity/sound registration
  - Bootstrap initialization

## Verification

- [x] Normal potions
- [x] Splash potions
- [x] Lingering potions
- [x] Potion extraction
- [x] Tipped arrows
- [x] Colored fluid rendering
- [x] Potion particles
- [x] Block entity persistence
- [x] Chunk unload/reload
- [x] Multiplayer synchronization
- [x] Handle entity on fire
