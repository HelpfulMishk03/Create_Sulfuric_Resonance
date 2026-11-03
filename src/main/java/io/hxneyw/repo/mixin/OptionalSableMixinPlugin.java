package io.hxneyw.repo.mixin;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

@SuppressWarnings("unused")
public final class OptionalSableMixinPlugin implements IMixinConfigPlugin {
    private static final String SABLE_ACTOR =
            "dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor";
    private static final String SABLE_COLLISION =
            "dev.ryanhcode.sable.api.block.BlockSubLevelCollisionShape";
    private static final String CARRY_ON_PICKUP_HANDLER =
            "tschipp.carryon.common.carry.PickupHandler";

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.endsWith("CarryOnPickupHandlerMixin")) {
            return getClass().getClassLoader().getResource(
                    CARRY_ON_PICKUP_HANDLER.replace('.', '/') + ".class") != null;
        }
        if (!mixinClassName.substring(mixinClassName.lastIndexOf('.') + 1).startsWith("Sable")) {
            return true;
        }
        String api = mixinClassName.endsWith("SableCaddyCollisionMixin")
                ? SABLE_COLLISION
                : SABLE_ACTOR;
        return getClass().getClassLoader().getResource(api.replace('.', '/') + ".class") != null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(
            String targetClassName,
            ClassNode targetClass,
            String mixinClassName,
            IMixinInfo mixinInfo
    ) {
    }

    @Override
    public void postApply(
            String targetClassName,
            ClassNode targetClass,
            String mixinClassName,
            IMixinInfo mixinInfo
    ) {
    }
}
