package info.mudbourn.mmsvanity.mixin.fantasyarmor;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.MapCodec;
import info.mudbourn.mmsvanity.FantasyArmorSwap;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Function;

/** Runs every decoded item stack through the Fantasy Armor swap. */
@Mixin(ItemStack.class)
public abstract class ItemStackCodecMixin {

    @ModifyExpressionValue(
        method = "<clinit>",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/serialization/MapCodec;recursive(Ljava/lang/String;Ljava/util/function/Function;)Lcom/mojang/serialization/MapCodec;",
            remap = false
        )
    )
    private static MapCodec<ItemStack> mmsVanity$swapFantasyArmor(MapCodec<ItemStack> codec) {
        return codec.xmap(FantasyArmorSwap::convert, Function.identity());
    }
}
