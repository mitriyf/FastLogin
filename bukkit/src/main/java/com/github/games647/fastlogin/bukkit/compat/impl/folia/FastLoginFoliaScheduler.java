package com.github.games647.fastlogin.bukkit.compat.impl.folia;

import com.github.games647.fastlogin.bukkit.FastLoginBukkit;
import com.github.games647.fastlogin.bukkit.compat.abstraction.FastLoginScheduler;
import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

public class FastLoginFoliaScheduler implements FastLoginScheduler {
    private final FastLoginBukkit plugin;
    private final AsyncScheduler asyncScheduler;
    private final GlobalRegionScheduler globalScheduler;

    public FastLoginFoliaScheduler(FastLoginBukkit plugin) {
        this.plugin = plugin;
        asyncScheduler = Bukkit.getAsyncScheduler();
        globalScheduler = Bukkit.getGlobalRegionScheduler();
    }

    @Override
    public void runTask(Runnable runnable) {
        globalScheduler.run(plugin, task -> runnable.run());
    }

    @Override
    public void runTaskAsync(Runnable runnable) {
        asyncScheduler.runNow(plugin, task -> runnable.run());
    }

    @Override
    public void runTaskLater(Player player, Runnable runnable, long ticks) {
        if (player == null) {
            globalScheduler.runDelayed(plugin, task -> runnable.run(), ticks);
        } else {
            player.getScheduler().runDelayed(plugin, task -> runnable.run(), null, ticks);
        }
    }

    @Override
    public <T> Future<T> callSyncMethod(Player player, Callable<T> callable) {
        return callSyncMethod(plugin, player, callable);
    }

    @Override
    public <T> Future<T> callSyncMethod(Plugin plugin, Player player, Callable<T> callable) {
        CompletableFuture<T> future = new CompletableFuture<>();
        player.getScheduler().run(plugin, task -> {
            try {
                future.complete(callable.call());
            } catch (Exception e) {
                future.completeExceptionally(e);
            }
        }, () -> future.cancel(false));
        return future;
    }
}
