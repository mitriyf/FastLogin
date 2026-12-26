package com.github.games647.fastlogin.bukkit.compat.abstraction;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public interface FastLoginScheduler {
    void runTask(Runnable runnable);

    void runTaskAsync(Runnable runnable);

    void runTaskLater(Player player, Runnable runnable, long ticks);

    <T> Future<T> callSyncMethod(Player player, Callable<T> callable);

    <T> Future<T> callSyncMethod(Plugin plugin, Player player, Callable<T> callable);
}
