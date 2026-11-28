package dev.maxoduke.mods.potioncauldron;

import dev.maxoduke.mods.potioncauldron.block.PotionCauldronBlock;
import dev.maxoduke.mods.potioncauldron.block.PotionCauldronBlockEntity;
import dev.maxoduke.mods.potioncauldron.block.PotionCauldronBlockInteraction;
import dev.maxoduke.mods.potioncauldron.config.ConfigManager;
import dev.maxoduke.mods.potioncauldron.config.ServerConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(PotionCauldron.MOD_ID)
@SuppressWarnings("SpellCheckingInspection")
public class PotionCauldron {
    public static final String MOD_ID = "potioncauldron";
    public static final String MOD_NAME = "Potion Cauldron";

    public static final Logger LOG = LogManager.getLogger(MOD_NAME);

    public static final String BLOCK_NAME = "potion_cauldron";
    public static final String BLOCK_ENTITY_NAME = "potion_cauldron_block_entity";
    public static final String POTION_EVAPORATES_SOUND_NAME = "potion_evaporates";

    public static final ResourceLocation POTION_EVAPORATES_SOUND_ID = ResourceLocation.fromNamespaceAndPath(MOD_ID,
            POTION_EVAPORATES_SOUND_NAME);

    public static final ResourceLocation CONFIG_CHANNEL = ResourceLocation.fromNamespaceAndPath(MOD_ID,
            "config_channel");

    public static final ResourceLocation PARTICLES_CHANNEL = ResourceLocation.fromNamespaceAndPath(MOD_ID,
            "particles_channel");

    public static final ConfigManager CONFIG_MANAGER = new ConfigManager();

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister
            .create(Registries.BLOCK_ENTITY_TYPE, MOD_ID);

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister
            .create(net.minecraft.core.registries.Registries.SOUND_EVENT, MOD_ID);

    public static final DeferredBlock<Block> BLOCK = BLOCKS.register(BLOCK_NAME,
            () -> new PotionCauldronBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON),
                    PotionCauldronBlockInteraction.INTERACTION_MAP));

    public static final DeferredHolder<SoundEvent, SoundEvent> POTION_EVAPORATES_SOUND_EVENT = SOUND_EVENTS.register(
            POTION_EVAPORATES_SOUND_NAME,
            () -> SoundEvent.createVariableRangeEvent(POTION_EVAPORATES_SOUND_ID));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PotionCauldronBlockEntity>> BLOCK_ENTITY = BLOCK_ENTITIES
            .register(
                    BLOCK_ENTITY_NAME,
                    () -> BlockEntityType.Builder.of(PotionCauldronBlockEntity::new, BLOCK.get()).build(null));

    public PotionCauldron(IEventBus modBus) {
        PotionCauldronBlockInteraction.bootstrap();

        CONFIG_MANAGER.setServerConfig(ServerConfig.load());

        BLOCKS.register(modBus);
        BLOCK_ENTITIES.register(modBus);
        SOUND_EVENTS.register(modBus);
    }
}
