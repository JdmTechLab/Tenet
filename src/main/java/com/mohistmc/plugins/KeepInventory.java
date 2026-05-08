package com.mohistmc.plugins;

import com.mohistmc.MohistConfig;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;
import org.bukkit.entity.Player;

/**
 * @author Mgazul by MohistMC
 * @date 2023/7/24 2:54:00
 */
public class KeepInventory {

    public static boolean inventory(net.minecraft.world.entity.player.Player player) {
        if (player instanceof ServerPlayer nmsPlayer) {
            return inventory(nmsPlayer);
        }
        return false;
    }

    public static boolean inventory(ServerPlayer player) {
        if (player.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY)) {
            return true;
        }
        Player bukkit_player = player.getBukkitEntity();
        if (hasPermission(bukkit_player, Type.INVENTORY)) {
            return true;
        }
        String world = bukkit_player.getWorld().getName();
        return MohistConfig.keepinventory_global ? MohistConfig.keepinventory_inventory : MohistConfig.yml.getBoolean("keepinventory." + world + ".inventory");
    }

    public static boolean exp(net.minecraft.world.entity.player.Player player) {
        if (player instanceof ServerPlayer nmsPlayer) {
            return exp(nmsPlayer);
        }
        return false;
    }


    public static boolean exp(ServerPlayer player) {
        if (player.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY)) {
            return true;
        }
        Player bukkit_player = player.getBukkitEntity();
        if (hasPermission(bukkit_player, Type.EXP)) {
            return true;
        }
        String world = bukkit_player.getWorld().getName();
        boolean i = MohistConfig.keepinventory_global ? MohistConfig.keepinventory_exp : MohistConfig.yml.getBoolean("keepinventory." + world + ".exp");
        player.keepLevel = i;
        return i;
    }

    private static boolean hasPermission(Player bukkit_player, Type type) {
        if (!MohistConfig.keepinventory_permission_enable) return false;
        return bukkit_player.hasPermission(type.permission());
    }

    enum Type {
        INVENTORY,
        EXP;

        String permission() {
            return switch (this) {
                case INVENTORY -> MohistConfig.keepinventory_inventory_permission;
                case EXP -> MohistConfig.keepinventory_exp_permission;
            };
        }
    }
}
