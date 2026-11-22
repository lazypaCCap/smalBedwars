//Copyright (C) 2026 lazypaCCap
//smalBedwars
//This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
//This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
//You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
package io.github.lazyapccap.smalbedwars.spigot.game;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.entity.Player;
public class Main{
    private Map<Player,Map<String,String>> bigmap =new HashMap<>();
    private int players=0;
    public void join(Player player){
        bigmap.putIfAbsent(player, new HashMap<>());
        bigmap.get(player).put("where","127");
        bigmap.get(player).put("group","127");
        bigmap.get(player).put("kills","0");
        bigmap.get(player).put("name",player.getName());
        players++;
    }
    public void exit(Player player){
        bigmap.remove(player);
        players--;
    }
}
