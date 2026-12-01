package info.mudbourn.mmsvanity;

import static info.mudbourn.mmsvanity.VanityKits.add;
import info.mudbourn.mmsvanity.VanityKits.Kit;
import info.mudbourn.mmsvanity.VanityKits.Piece;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Fantasy Armor sets as vanity skins.
 *
 * <p>Fantasy Armor is all rights reserved, so nothing of it is repacked: the mod stays
 * installed and its assets are referenced by id. Each piece is a vanilla leather base carrying
 * {@code equippable.asset_id} and {@code item_model}. The item model is the mod's own
 * {@code fantasy_armor:<set>_<piece>}, and the asset names a {@code geo_armor/} definition
 * in this mod that points mms-render-common at the mod's GeckoLib geo and textures. The mod's
 * real items are converted into these skins on load by {@link FantasyArmorSwap}.
 */
final class FantasyArmorVanity {

    static final String NAMESPACE = "fantasy_armor";

    /** One armour slot of a set and the item id suffix the mod gives it. */
    record Part(EquipmentSlot slot, String suffix, String base) {}

    static final List<Part> PARTS = List.of(
        new Part(EquipmentSlot.HEAD, "helmet", "minecraft:leather_helmet"),
        new Part(EquipmentSlot.CHEST, "chestplate", "minecraft:leather_chestplate"),
        new Part(EquipmentSlot.LEGS, "leggings", "minecraft:leather_leggings"),
        new Part(EquipmentSlot.FEET, "boots", "minecraft:leather_boots")
    );

    /** Set id to display name, in kit order. */
    static final Map<String, String> SETS = new LinkedHashMap<>();

    static {
        SETS.put("eclipse_soldier", "Eclipse Soldier");
        SETS.put("golden_horns", "Golden Horns");
        SETS.put("dragonslayer", "Dragonslayer");
        SETS.put("hero", "Hero");
        SETS.put("thief", "Thief");
        SETS.put("wandering_wizard", "Wandering Wizard");
        SETS.put("sunset_wings", "Sunset Wings");
        SETS.put("chess_board_knight", "Chess Board Knight");
        SETS.put("dark_lord", "Dark Lord");
        SETS.put("fog_guard", "Fog Guard");
        SETS.put("dark_cover", "Dark Cover");
        SETS.put("spark_of_dawn", "Spark of Dawn");
        SETS.put("golden_execution", "Golden Execution");
        SETS.put("forgotten_trace", "Forgotten Trace");
        SETS.put("redeemer", "Redeemer");
        SETS.put("twinned", "Twinned");
        SETS.put("gilded_hunt", "Gilded Hunt");
        SETS.put("lady_maria", "Lady Maria");
        SETS.put("crucible_knight", "Crucible Knight");
        SETS.put("evening_ghost", "Evening Ghost");
        SETS.put("ronin", "Ronin");
        SETS.put("malenia", "Malenia");
        SETS.put("old_knight", "Old Knight");
        SETS.put("silver_knight", "Silver Knight");
        SETS.put("dead_gladiator", "Dead Gladiator");
        SETS.put("flesh_of_the_feaster", "Flesh of the Feaster");
        SETS.put("wind_worshipper", "Wind Worshipper");
        SETS.put("grave_sentinel", "Grave Sentinel");
        SETS.put("ornstein", "Ornstein");
        SETS.put("dawncrest", "Dawncrest");
    }

    static void register() {
        SETS.forEach((id, display) -> {
            List<Piece> pieces = PARTS.stream().map(part -> piece(id, part)).toList();
            add(new Kit(id, display, pieces));
        });
    }

    /** The skin piece for one slot of a set. */
    static Piece piece(String set, Part part) {
        String item = set + "_" + part.suffix();
        return new Piece(
            part.slot(),
            part.base(),
            "mms_vanity:fa_" + set,
            NAMESPACE + ":" + item,
            "item." + NAMESPACE + "." + item
        );
    }

    private FantasyArmorVanity() {}
}
