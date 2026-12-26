package com.github.games647.fastlogin.bukkit.event;

import com.github.games647.fastlogin.core.PremiumStatus;
import com.github.games647.fastlogin.core.shared.event.FastLoginEvent;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerLoginEvent;
import org.jetbrains.annotations.NotNull;

public class BukkitFastLoginEvent extends Event implements FastLoginEvent, Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();
    private final PremiumStatus status;
    private final String username;
    private boolean cancelled = false;
    @Getter
    @Setter
    private String kickReason = "";
    @Getter
    @Setter
    private PlayerLoginEvent.Result result = PlayerLoginEvent.Result.KICK_OTHER;

    public BukkitFastLoginEvent(String username, PremiumStatus status) {
        super(false);

        this.username = username;
        this.status = status;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public PremiumStatus getStatus() {
        return status;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean b) {
        cancelled = b;
    }
}