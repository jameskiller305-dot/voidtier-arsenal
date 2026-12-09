package com.voidtier.arsenal;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemLore;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.UUID;

/**
 * Builds ItemStacks for VoidTier Arsenal weapons.
 *
 * Sword/axe/mace/spear/bow categories are backed by the matching vanilla material
 * (NETHERITE_SWORD, NETHERITE_AXE, MACE, NETHERITE_SPEAR, BOW), so combat behavior is
 * native. The neutral/staff category carries no vanilla weapon type and is backed by a
 * plain stick with its own attack-damage modifier and durability.
 */
public final class ItemFactory {

    public static final NamespacedKey WEAPON_ID_KEY = new NamespacedKey("voidtier", "weapon_id");

    private static final double NEUTRAL_DAMAGE = 7.0;
    private static final int NEUTRAL_DURABILITY = 1800;

    private ItemFactory() {}

    public static ItemStack build(WeaponType type) {
        ItemStack item = new ItemStack(type.material);
        ItemMeta meta = item.getItemMeta();

        if (meta != null) {
            meta.getPersistentDataContainer().set(WEAPON_ID_KEY, PersistentDataType.STRING, type.id);
            item.setItemMeta(meta);
        }

        item.setData(DataComponentTypes.ITEM_MODEL, Key.key("vta", type.id));

        item.setData(DataComponentTypes.CUSTOM_NAME,
                Component.text(type.displayName, NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false));

        item.setData(DataComponentTypes.LORE, ItemLore.lore(List.of(
                Component.text("VoidTier Arsenal", NamedTextColor.DARK_PURPLE).decoration(TextDecoration.ITALIC, false),
                Component.text(categoryLabel(type.category), NamedTextColor.GRAY).decoration(TextDecoration.ITALIC, false)
        )));

        if (type.category == WeaponType.Category.NEUTRAL) {
            applyNeutralStats(item);
        }

        return item;
    }

    private static void applyNeutralStats(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        AttributeModifier dmgMod = new AttributeModifier(
                UUID.nameUUIDFromBytes("voidtier:neutral_damage".getBytes()),
                "voidtier_neutral_damage",
                NEUTRAL_DAMAGE,
                AttributeModifier.Operation.ADD_NUMBER,
                EquipmentSlotGroup.MAINHAND
        );
        meta.removeAttributeModifier(Attribute.GENERIC_ATTACK_DAMAGE);
        meta.addAttributeModifier(Attribute.GENERIC_ATTACK_DAMAGE, dmgMod);
        item.setItemMeta(meta);

        item.setData(DataComponentTypes.MAX_DAMAGE, NEUTRAL_DURABILITY);
        item.setData(DataComponentTypes.DAMAGE, 0);
    }

    private static String categoryLabel(WeaponType.Category c) {
        return switch (c) {
            case SWORD -> "Sword";
            case AXE -> "Axe";
            case MACE -> "Mace";
            case SPEAR -> "Spear";
            case BOW -> "Bow";
            case NEUTRAL -> "Arcane Staff";
        };
    }
}
