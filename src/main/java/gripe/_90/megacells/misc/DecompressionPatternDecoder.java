package gripe._90.megacells.misc;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetailsDecoder;
import appeng.api.stacks.AEItemKey;

import gripe._90.megacells.definition.MEGAComponents;

public enum DecompressionPatternDecoder implements IPatternDetailsDecoder {
    INSTANCE;

    @Override
    public boolean isEncodedPattern(ItemStack stack) {
        return stack.has(MEGAComponents.ENCODED_DECOMPRESSION_PATTERN);
    }

    @Nullable
    @Override
    public IPatternDetails decodePattern(AEItemKey definition, Level level) {
        var encoded = definition.getReadOnlyStack().get(MEGAComponents.ENCODED_DECOMPRESSION_PATTERN);
        return encoded != null ? DecompressionPattern.decode(definition, encoded) : null;
    }
}
