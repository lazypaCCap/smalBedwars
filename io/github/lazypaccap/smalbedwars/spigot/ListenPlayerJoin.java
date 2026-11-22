//Copyright (C) 2026 lazypaCCap
//smalBedwars
//This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
//This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
//You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.

package io.github.lazypaccap.smalbedwars.spigot;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.entity.Player;
public class ListenPlayerJoin implements Listener{
    @EventHandler
    public void whenJoin(PlayerJoinEvent playerinfo){
        Player player = playerinfo.getPlayer();
        player.sendMessage("§7[进服提示] §f欢迎进入起床战争子服。");
        player.sendMessage("§7[进服提示] §f指令：");
        player.sendMessage("§7[进服提示] §f列出可用房间 §l/sbw list §r 加入可用房间 §l/sbw join <房间ID>");
        player.sendMessage("§7[进服提示] §f获取指令帮助和关于 §l/sbw help");
        io.github.lazypaccap.smalbedwars.spigot.game.Main.join(player);
    }
}
        
