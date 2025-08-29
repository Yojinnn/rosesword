package camoweed.rosesword.mixin;

import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogic;
import net.minecraft.core.block.entity.TileEntity;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.enums.EnumDropCause;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.tool.ItemTool;
import net.minecraft.core.world.World;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import camoweed.rosesword.ModMain;
import camoweed.rosesword.ModBlocks;
import camoweed.rosesword.ModItems;

@Mixin(
        value = {BlockLogic.class},
        remap = false
)
public abstract class BlockLogicMixin {
    @Shadow
    @Final
    public @NotNull Block<?> block;

    @Shadow
    public abstract void dropBlockWithCause(World var1, EnumDropCause var2, int var3, int var4, int var5, int var6, TileEntity var7, Player var8);

    @Inject(
            method = {"harvestBlock(Lnet/minecraft/core/world/World;Lnet/minecraft/core/entity/player/Player;IIIILnet/minecraft/core/block/entity/TileEntity;)V"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/block/BlockLogic;dropBlockWithCause(Lnet/minecraft/core/world/World;Lnet/minecraft/core/enums/EnumDropCause;IIIILnet/minecraft/core/block/entity/TileEntity;Lnet/minecraft/core/entity/player/Player;)V",
                    shift = Shift.AFTER
            )}
    )
    private void multiplyHarvest(World world, Player entityplayer, int x, int y, int z, int meta, TileEntity tileEntity, CallbackInfo ci) {
        ItemStack heldItemStack = entityplayer.inventory.getCurrentItem();
        if (heldItemStack != null && heldItemStack.getItem() instanceof ItemTool && ((ItemTool)heldItemStack.getItem()).getMaterial() == ModItems.roseToolMaterial && ModBlocks.canBeFortuned(this.block)) {
            for(int i = 0; i < world.rand.nextInt(ModMain.FORTUNE_AMOUNT); ++i) {
                this.dropBlockWithCause(world, EnumDropCause.PROPER_TOOL, x, y, z, meta, tileEntity, entityplayer);
            }
        }

    }
}
