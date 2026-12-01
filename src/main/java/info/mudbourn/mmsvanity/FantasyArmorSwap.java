package info.mudbourn.mmsvanity;

import info.mudbourn.mmsvanity.FantasyArmorVanity.Part;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Turns a real Fantasy Armor piece into its vanity skin as the stack is decoded.
 *
 * <p>{@code ItemStackCodecMixin} runs every decoded stack through {@link #convert}, so
 * inventories, containers, item entities, equipment, shop listings and anything else saved
 * as an item stack come back as skins. Stacks built in code are not touched.
 */
public final class FantasyArmorSwap {

    private static final Logger LOG = LoggerFactory.getLogger("mms_vanity");

    private static final Set<String> UNKNOWN = ConcurrentHashMap.newKeySet();

    /** The skin for a Fantasy Armor piece keeping its count, dye and custom name, or the stack itself otherwise. */
    public static ItemStack convert(ItemStack stack) {
        if (stack.isEmpty()) {
            return stack;
        }
        Identifier id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (!FantasyArmorVanity.NAMESPACE.equals(id.getNamespace())) {
            return stack;
        }
        String path = id.getPath();
        for (Part part : FantasyArmorVanity.PARTS) {
            String ending = "_" + part.suffix();
            if (!path.endsWith(ending)) {
                continue;
            }
            String set = path.substring(0, path.length() - ending.length());
            if (!FantasyArmorVanity.SETS.containsKey(set)) {
                if (UNKNOWN.add(path)) {
                    LOG.warn("Fantasy Armor piece {} matches no known set, left as is", id);
                }
                return stack;
            }
            return skin(stack, FantasyArmorVanity.piece(set, part));
        }
        return stack;
    }

    private static ItemStack skin(ItemStack old, VanityKits.Piece piece) {
        ItemStack clone = new ItemStack(
            BuiltInRegistries.ITEM.getValue(Identifier.parse(piece.itemId())),
            old.getCount()
        );
        VanityKits.applySkin(clone, piece);
        VanityUtil.applyVanity(clone);
        DyedItemColor dye = old.get(DataComponents.DYED_COLOR);
        if (dye != null) {
            clone.set(DataComponents.DYED_COLOR, dye);
        }
        Component name = old.get(DataComponents.CUSTOM_NAME);
        if (name != null) {
            clone.set(DataComponents.CUSTOM_NAME, name);
        }
        return clone;
    }

    private FantasyArmorSwap() {}
}
