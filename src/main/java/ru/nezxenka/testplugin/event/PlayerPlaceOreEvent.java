package ru.nezxenka.testplugin.event;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jetbrains.annotations.NotNull;

public class PlayerPlaceOreEvent extends PlayerEvent {
    private static final HandlerList handlers = new HandlerList();
    private final Block block;

    public PlayerPlaceOreEvent(Player who, Block block) {
        super(who);
        this.block = block;
    }

    public Block getBlock() {
        return block;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

}
