package io.hxneyw.repo.mixin;

import java.util.function.BiFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Prevents Carry On's shift-right-click pickup from bypassing CSR block interactions. */
@Pseudo
@Mixin(targets = "tschipp.carryon.common.carry.PickupHandler", remap = false)
public abstract class CarryOnPickupHandlerMixin {
    @Inject(method = "tryPickUpBlock", at = @At("HEAD"), cancellable = true, remap = false)
    private static void sulfuricresonance$denyPickupOfOwnBlocks(
            ServerPlayer player,
            BlockPos pos,
            Level level,
            BiFunction<BlockState, BlockPos, Boolean> pickupCallback,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if ("sulfuricresonance".equals(
                BuiltInRegistries.BLOCK.getKey(level.getBlockState(pos).getBlock()).getNamespace())) {
            cir.setReturnValue(false);
        }
    }
}
