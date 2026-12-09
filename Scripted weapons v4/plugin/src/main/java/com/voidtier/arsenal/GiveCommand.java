package com.voidtier.arsenal;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** /vta give <weapon> [player] */
public final class GiveCommand implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 2 || !args[0].equalsIgnoreCase("give")) {
            sender.sendMessage("Usage: /vta give <weapon> [player]");
            return true;
        }

        WeaponType type = WeaponType.byId(args[1]);
        if (type == null) {
            sender.sendMessage("Unknown weapon id: " + args[1] + ". Use tab-completion to see valid ids.");
            return true;
        }

        Player target;
        if (args.length >= 3) {
            target = Bukkit.getPlayerExact(args[2]);
            if (target == null) {
                sender.sendMessage("Player not found: " + args[2]);
                return true;
            }
        } else if (sender instanceof Player p) {
            target = p;
        } else {
            sender.sendMessage("Console must specify a player: /vta give <weapon> <player>");
            return true;
        }

        ItemStack item = ItemFactory.build(type);
        target.getInventory().addItem(item);
        sender.sendMessage("Gave " + type.displayName + " to " + target.getName() + ".");
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return filter(List.of("give"), args[0]);
        }
        if (args.length == 2) {
            List<String> ids = Arrays.stream(WeaponType.values()).map(w -> w.id).collect(Collectors.toList());
            return filter(ids, args[1]);
        }
        if (args.length == 3) {
            List<String> names = Bukkit.getOnlinePlayers().stream().map(Player::getName).collect(Collectors.toList());
            return filter(names, args[2]);
        }
        return new ArrayList<>();
    }

    private List<String> filter(List<String> options, String prefix) {
        String lower = prefix.toLowerCase();
        return options.stream().filter(o -> o.toLowerCase().startsWith(lower)).collect(Collectors.toList());
    }
}
