package io.github.addoncommunity.galactifun.core.commands;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.annotation.Nonnull;

import io.github.addoncommunity.galactifun.Galactifun;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import io.github.addoncommunity.galactifun.util.Util;
import io.github.mooy1.infinitylib.commands.SubCommand;
import io.github.thebusybiscuit.slimefun4.libraries.dough.blocks.BlockPosition;

public final class SealedCommand extends SubCommand {

    public SealedCommand() {
        super("sealed", "检查区域是否密闭", false);
    }

    @Override
    public void execute(@Nonnull CommandSender commandSender, @Nonnull String[] strings) {
        if (!(commandSender instanceof Player p)) return;
        if (strings.length != 1) {
            p.sendMessage(ChatColor.RED + "用法：/galactifun sealed <范围>");
            return;
        }

        int range;

        try {
            range = Integer.parseInt(strings[0]);
        } catch (NumberFormatException e) {
            p.sendMessage(ChatColor.RED + "范围必须是 1 到 " + Galactifun.instance().getConfig().getInt("other.sealed-command-max-range") + " 之间的整数");
            return;
        }

        if (range < 1 || range > Galactifun.instance().getConfig().getInt("other.sealed-command-max-range")) {
            p.sendMessage(ChatColor.RED + "范围必须是 1 到 " + Galactifun.instance().getConfig().getInt("other.sealed-command-max-range") + " 之间的整数");
            return;
        }

        double time = System.nanoTime();
        Optional<Set<BlockPosition>> filled = Util.floodFill(p.getLocation(), range);

        if (filled.isPresent()) {
            p.sendMessage("区域已密闭");
        } else {
            p.sendMessage("区域未密闭");
        }

        p.sendMessage(Util.timeSince(time));
    }

    @Override
    public void complete(@Nonnull CommandSender commandSender, @Nonnull String[] strings, @Nonnull List<String> list) {

    }

}
