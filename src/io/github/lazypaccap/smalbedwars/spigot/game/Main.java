//Copyright (C) 2026-2027 lazypaCCap
//smalBedwars
//This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
//This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
//You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
package io.github.lazypaccap.smalbedwars.spigot.game;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.block.Block;
import io.github.lazypaccap.smalbedwars.spigot.WorldSenter;
public class Main{
    private Map<Player,Map<String,String>> bigmap =new HashMap<>();
    private Map<Integer,Map<String,String>> teammap=new HashMap<>();
    private int players=0;
    public byte status=0;//<lazypaCCap>当前0是未开局，1是正在玩，2是不可用
    String[] teamtobed={"RED","BLUE","YELLOW","GREEN"};

    void trystart() {
        if (players > 3) {
            int[] playerinteam = {0, 0, 0, 0};
            for (int teamplayer = players; teamplayer > 3; teamplayer = teamplayer - 4) {
                for (int i = 0; i < 3; i++) {
                    playerinteam[i]++;
                }
            }
        }
    }
    public void start(List play){

    }
    public void join(Player player){
        bigmap.putIfAbsent(player, new HashMap<>());
        bigmap.get(player).put("where","127");
        bigmap.get(player).put("group","127");
        bigmap.get(player).put("kills","0");
        bigmap.get(player).put("killd","0");
        bigmap.get(player).put("name",player.getName());
        players++;
    }
    public void gameexit(Player player){
        bigmap.remove(player);
        players--;
    }
    public void kill(Player killer,Player killed){
        if (!(status==1)){
            String name = killed.getName();
            World world = killed.getWorld();
            if (killed == null){
                WorldSenter.sent(world,name+"不知为何的死了。");
                int number = Integer.parseInt(bigmap.get(killed).get("killd"));
                number++;
                bigmap.get(killed).put("killd",""+number);
            }else{
                String kname = killer.getName();
                WorldSenter.sent(world,name+"被"+kname+"弄死了。");
                int numberd = Integer.parseInt(bigmap.get(killed).get("killd"));
                numberd++;
                bigmap.get(killed).put("killd",""+numberd);
                int numbers = Integer.parseInt(bigmap.get(killer).get("kills"));
                numbers++;
                bigmap.get(killer).put("killd",""+numbers);
            }
        }
    }
    public void bedbreak(Player player, Block bed){
        if (status==1){
            String color=bed.getType().name().replace("_BED", "");
            for(byte i=1;i<=teamtobed.length;i++){
                String colorname=teamtobed[i-1];
                if (colorname==color){
                    bigmap.get(i).put("bed","false");
                    io.github.lazypaccap.smalbedwars.spigot.WorldSenter.sent(bed.getWorld(),color+"的床被"+player.getName()+"挖了！"+color+"队不能再复活。");
                }
            }
        }
    }
}
