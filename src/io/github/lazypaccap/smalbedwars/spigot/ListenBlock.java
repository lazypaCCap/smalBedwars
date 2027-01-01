//Copyright (C) 2026-2027 lazypaCCap
//smalBedwars
//This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
//This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
//You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
package io.github.lazypaccap.smalbedwars.spigot;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
public class ListenBlock implements Listener{
    @EventHandler
    public void whenBlock(BlockBreakEvent event){
        var block=event.getBlock();
        var breaker = event.getPlayer();
        if (block.getType().name().endsWith("_BED")){
            io.github.lazypaccap.smalbedwars.spigot.game.Main game=io.github.lazypaccap.smalbedwars.spigot.game.ControlGames.getGame(breaker);
            game.bedbreak(breaker,block);
        }
    }
}
        
