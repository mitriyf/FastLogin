package com.github.games647.fastlogin.bukkit.compat.impl.bukkit;

import com.github.games647.fastlogin.bukkit.FastLoginBukkit;
import com.github.games647.fastlogin.bukkit.compat.abstraction.FastLoginScheduler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public class FastLoginBukkitScheduler implements FastLoginScheduler {
    private final FastLoginBukkit plugin;
    private final BukkitScheduler scheduler;

    public FastLoginBukkitScheduler(FastLoginBukkit plugin) {
        this.plugin = plugin;
        scheduler = Bukkit.getScheduler();
    }

    @Override
    public void runTask(Runnable runnable) {
        scheduler.runTask(plugin, runnable);
    }

    @Override
    public void runTaskAsync(Runnable runnable) {
        scheduler.runTaskAsynchronously(plugin, runnable);
    }

    @Override
    public void runTaskLater(Player player, Runnable runnable, long ticks) {
        scheduler.runTaskLater(plugin, runnable, ticks);
    }

    @Override
    public <T> Future<T> callSyncMethod(Player player, Callable<T> callable) {
        return callSyncMethod(plugin, player, callable);
    }

    @Override
    public <T> Future<T> callSyncMethod(Plugin plugin, Player player, Callable<T> callable) {
        return scheduler.callSyncMethod(plugin, callable);
    }
}
