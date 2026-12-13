package org.niki3.wce.HardCraft;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class HardCraftItemManager {
    public static final List<TagKey<Block>> BLOCKED_TAGS = List.of(
            BlockTags.STAIRS,
            BlockTags.SLABS,
            BlockTags.FENCES,
            BlockTags.WALLS
    );

    private static final List<Item> BLOCKED_ITEMS = List.of(
            // 今後アイテムをここに追加していく
    );

    public static boolean isBlocked(ItemStack stack){
        if(stack.isEmpty()) return false;

        Block block = Block.byItem(stack.getItem());

        for(TagKey<Block> tag: BLOCKED_TAGS){
            if(block.defaultBlockState().is(tag)) return true;
        }

        for(Item item : BLOCKED_ITEMS){
            if(stack.is(item)) return true;
        }

        return false;
    }
}
