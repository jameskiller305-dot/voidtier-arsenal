package com.voidtier.arsenal;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Hold-right-click charge ability: particle aura while charging, particle burst on
 * completion. Not applied to BOW or SPEAR, since both already use right-click for their
 * native drawing/charge mechanics.
 */
public final class ChargeAbilityListener implements Listener {

    private static final int CHARGE_TICKS = 15;
    private static final int COOLDOWN_TICKS = 40;
    private static final Map<UUID, BukkitTask> ACTIVE = new HashMap<>();

    private final VTAPlugin plugin;

    public ChargeAbilityListener(VTAPlugin plugin) {
        this.plugin = plugin;
    }

    public static void cancelAll() {
        ACTIVE.values().forEach(BukkitTask::cancel);
        ACTIVE.clear();
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR) return;

        Player player = event.getPlayer();
        ItemStack held = event.getItem();
        if (held == null) return;

        WeaponType type = idOf(held);
        if (type == null) return;
        if (type.category == WeaponType.Category.BOW || type.category == WeaponType.Category.SPEAR) return;

        if (ACTIVE.containsKey(player.getUniqueId())) return;
        if (player.hasCooldown(type.material)) return;

        startCharge(player, type);
    }

    private void startCharge(Player player, WeaponType type) {
        BukkitTask task = new BukkitRunnable() {
            int elapsed = 0;

            @Override
            public void run() {
                if (!player.isOnline() || !player.isValid()) {
                    cancel();
                    ACTIVE.remove(player.getUniqueId());
                    return;
                }

                if (elapsed < CHARGE_TICKS) {
                    Location hand = handLocation(player);
                    player.getWorld().spawnParticle(type.auraParticle, hand, 4, 0.15, 0.15, 0.15, 0.0);
                    elapsed++;
                } else {
                    Location hand = handLocation(player);
                    player.getWorld().spawnParticle(type.burstParticle, hand, 28, 0.35, 0.35, 0.35, 0.02);
                    player.getWorld().playSound(hand, Sound.ENTITY_PLAYER_ATTACK_STRONG, 1.0f, 1.3f);
                    player.setCooldown(type.material, COOLDOWN_TICKS);
                    cancel();
                    ACTIVE.remove(player.getUniqueId());
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);

        ACTIVE.put(player.getUniqueId(), task);
    }

    private Location handLocation(Player player) {
        Vector dir = player.getEyeLocation().getDirection().normalize().multiply(0.6);
        return player.getEyeLocation().subtract(0, 0.3, 0).add(dir);
    }

    private WeaponType idOf(ItemStack item) {
        var meta = item.getItemMeta();
        if (meta == null) return null;
        String id = meta.getPersistentDataContainer().get(ItemFactory.WEAPON_ID_KEY, PersistentDataType.STRING);
        return id == null ? null : WeaponType.byId(id);
    }

    @EventHandler
    public void onHeldChange(PlayerItemHeldEvent event) {
        BukkitTask task = ACTIVE.remove(event.getPlayer().getUniqueId());
        if (task != null) task.cancel();
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        BukkitTask task = ACTIVE.remove(event.getPlayer().getUniqueId());
        if (task != null) task.cancel();
    }
}
