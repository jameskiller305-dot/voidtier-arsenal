package com.voidtier.arsenal;

import org.bukkit.Material;
import org.bukkit.Particle;

/** Weapon id, display name, category, backing vanilla material, and charge-ability particles. */
public enum WeaponType {

    ASTRAL_VERDICT("astral_verdict", "Astral Verdict", Category.SWORD, Material.NETHERITE_SWORD, Particle.END_ROD, Particle.ENCHANT),
    WRAITHBORN("wraithborn", "Wraithborn", Category.SWORD, Material.NETHERITE_SWORD, Particle.SOUL, Particle.SOUL_FIRE_FLAME),
    THUNDERSTRIKE("thunderstrike", "Thunderstrike", Category.SWORD, Material.NETHERITE_SWORD, Particle.ELECTRIC_SPARK, Particle.ELECTRIC_SPARK),
    INFERNAL_TWINS("infernal_twins", "Infernal Twins", Category.SWORD, Material.NETHERITE_SWORD, Particle.CRIT, Particle.ENCHANT),
    TEMPEST("tempest", "Tempest", Category.SWORD, Material.NETHERITE_SWORD, Particle.ELECTRIC_SPARK, Particle.ELECTRIC_SPARK),
    VOID_REAPER("void_reaper", "Void Reaper", Category.SWORD, Material.NETHERITE_SWORD, Particle.SOUL, Particle.SOUL_FIRE_FLAME),
    VENOMFANG("venomfang", "Venomfang", Category.SWORD, Material.NETHERITE_SWORD, Particle.ITEM_SLIME, Particle.HAPPY_VILLAGER),
    STATIC("static", "Static", Category.SWORD, Material.NETHERITE_SWORD, Particle.ELECTRIC_SPARK, Particle.ELECTRIC_SPARK),
    BLOOD_OATH("blood_oath", "Blood Oath", Category.SWORD, Material.NETHERITE_SWORD, Particle.DUST, Particle.DAMAGE_INDICATOR),
    BLOODFANG("bloodfang", "Bloodfang", Category.SWORD, Material.NETHERITE_SWORD, Particle.DUST, Particle.DAMAGE_INDICATOR),
    OBLIVION_SCYTHE("oblivion_scythe", "Oblivion Scythe", Category.SWORD, Material.NETHERITE_SWORD, Particle.SOUL, Particle.SOUL_FIRE_FLAME),
    HELLFIRE("hellfire", "Hellfire", Category.SWORD, Material.NETHERITE_SWORD, Particle.FLAME, Particle.LAVA),
    REQUIEM("requiem", "Requiem", Category.SWORD, Material.NETHERITE_SWORD, Particle.SOUL, Particle.SOUL_FIRE_FLAME),
    DAWNBRINGER("dawnbringer", "Dawnbringer", Category.SWORD, Material.NETHERITE_SWORD, Particle.FLAME, Particle.LAVA),
    SERAPHIM("seraphim", "Seraphim", Category.SWORD, Material.NETHERITE_SWORD, Particle.END_ROD, Particle.ENCHANT),
    GLACIAL_LANCE("glacial_lance", "Glacial Lance", Category.SWORD, Material.NETHERITE_SWORD, Particle.SNOWFLAKE, Particle.ITEM_SNOWBALL),
    ABSOLUTE_ZERO("absolute_zero", "Absolute Zero", Category.SWORD, Material.NETHERITE_SWORD, Particle.SNOWFLAKE, Particle.ITEM_SNOWBALL),
    MAGMA_BREAKER("magma_breaker", "Magma Breaker", Category.MACE, Material.MACE, Particle.FLAME, Particle.LAVA),
    EARTHSHAKER("earthshaker", "Earthshaker", Category.MACE, Material.MACE, Particle.CRIT, Particle.BLOCK_CRACK),
    DREADMAUL("dreadmaul", "Dreadmaul", Category.MACE, Material.MACE, Particle.CRIT, Particle.ENCHANT),
    SUNBREAKER("sunbreaker", "Sunbreaker", Category.AXE, Material.NETHERITE_AXE, Particle.FLAME, Particle.LAVA),
    HEAVENS_JUDGMENT("heavens_judgment", "Heaven's Judgment", Category.AXE, Material.NETHERITE_AXE, Particle.END_ROD, Particle.ENCHANT),
    RIFT_GLAIVE("rift_glaive", "Rift Glaive", Category.AXE, Material.NETHERITE_AXE, Particle.END_ROD, Particle.ENCHANT),
    WINTERS_END("winters_end", "Winter's End", Category.AXE, Material.NETHERITE_AXE, Particle.SNOWFLAKE, Particle.ITEM_SNOWBALL),
    SKYFALL("skyfall", "Skyfall", Category.AXE, Material.NETHERITE_AXE, Particle.END_ROD, Particle.ENCHANT),
    WILDHEART("wildheart", "Wildheart", Category.AXE, Material.NETHERITE_AXE, Particle.ITEM_SLIME, Particle.HAPPY_VILLAGER),
    FROSTBITE("frostbite", "Frostbite", Category.SPEAR, Material.NETHERITE_SPEAR, Particle.SNOWFLAKE, Particle.ITEM_SNOWBALL),
    STARLESS_BOW("starless_bow", "Starless Bow", Category.BOW, Material.BOW, Particle.END_ROD, Particle.ENCHANT),
    PERMAFROST("permafrost", "Permafrost", Category.NEUTRAL, Material.STICK, Particle.SNOWFLAKE, Particle.ITEM_SNOWBALL),
    STORMCALLER("stormcaller", "Stormcaller", Category.NEUTRAL, Material.STICK, Particle.ELECTRIC_SPARK, Particle.ELECTRIC_SPARK),
    SOUL_COLLECTOR("soul_collector", "Soul Collector", Category.NEUTRAL, Material.STICK, Particle.SOUL, Particle.SOUL_FIRE_FLAME),
    SOULFLAME("soulflame", "Soulflame", Category.NEUTRAL, Material.STICK, Particle.FLAME, Particle.LAVA),
    SINGULARITY("singularity", "Singularity", Category.NEUTRAL, Material.STICK, Particle.END_ROD, Particle.ENCHANT),
    WORLDROOT("worldroot", "Worldroot", Category.NEUTRAL, Material.STICK, Particle.ITEM_SLIME, Particle.HAPPY_VILLAGER),
    THORNVEIL("thornveil", "Thornveil", Category.NEUTRAL, Material.STICK, Particle.ITEM_SLIME, Particle.HAPPY_VILLAGER);

    public enum Category { SWORD, AXE, MACE, SPEAR, BOW, NEUTRAL }

    public final String id;
    public final String displayName;
    public final Category category;
    public final Material material;
    public final Particle auraParticle;
    public final Particle burstParticle;

    WeaponType(String id, String displayName, Category category, Material material,
               Particle auraParticle, Particle burstParticle) {
        this.id = id;
        this.displayName = displayName;
        this.category = category;
        this.material = material;
        this.auraParticle = auraParticle;
        this.burstParticle = burstParticle;
    }

    public static WeaponType byId(String id) {
        for (WeaponType w : values()) if (w.id.equalsIgnoreCase(id)) return w;
        return null;
    }
}
