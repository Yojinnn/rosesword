package camoweed.rosesword;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogic;
import net.minecraft.core.block.BlockLogicLeavesBase;
import net.minecraft.core.block.BlockLogicOreCoal;
import net.minecraft.core.block.BlockLogicOreDiamond;
import net.minecraft.core.block.BlockLogicOreGold;
import net.minecraft.core.block.BlockLogicOreIron;
import net.minecraft.core.block.BlockLogicOreLapis;
import net.minecraft.core.block.BlockLogicOreNetherCoal;
import net.minecraft.core.block.BlockLogicOreRedstone;
import net.minecraft.core.block.BlockLogicTallGrass;
import net.minecraft.core.block.material.Material;
import net.minecraft.core.block.tag.BlockTags;
import net.minecraft.core.data.tag.Tag;
import turniplabs.halplibe.helper.BlockBuilder;
import net.minecraft.core.data.tag.ITaggable;



public class ModBlocks {
    public static Tag<Block<?>> FORCE_FORTUNE;
    public static Tag<Block<?>> FORCE_NO_FORTUNE;   
    public static boolean canBeFortuned(Block block) {
        if (block.hasTag(FORCE_FORTUNE)) {
            return true;
        } else if (block.hasTag(FORCE_NO_FORTUNE)) {
            return false;
        } else if (Block.hasLogicClass(block, BlockLogicLeavesBase.class)) {
            return true;
        } else if (Block.hasLogicClass(block, BlockLogicOreCoal.class)) {
            return true;
        } else if (Block.hasLogicClass(block, BlockLogicOreDiamond.class)) {
            return true;
        } else if (Block.hasLogicClass(block, BlockLogicOreGold.class)) {
            return true;
        } else if (Block.hasLogicClass(block, BlockLogicOreIron.class)) {
            return true;
        } else if (Block.hasLogicClass(block, BlockLogicOreLapis.class)) {
            return true;
        } else if (Block.hasLogicClass(block, BlockLogicOreNetherCoal.class)) {
            return true;
        } else if (Block.hasLogicClass(block, BlockLogicOreRedstone.class)) {
            return true;
        } else {
            return Block.hasLogicClass(block, BlockLogicTallGrass.class);
        }
    }










}

