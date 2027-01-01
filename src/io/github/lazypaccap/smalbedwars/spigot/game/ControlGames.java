//Copyright (C) 2026-2027 lazypaCCap
//smalBedwars
//This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
//This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
//You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
package io.github.lazypaccap.smalbedwars.spigot.game;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ControlGames {

    static int players=0;
    static List<Player> playerList=new ArrayList<>();
    static Map<Player,Main> playerToGame=new HashMap<>();
    static byte waittime=0;
    static boolean isstart=false;

    static public Main getGame(Player p){
        return playerToGame.get(p);
    }
    static public void join(Player player){
        players++;
        playerList.add(player);
        if(waittime<=-1){
            waittime=30;
        }
        trystart();
    }
    static public void exit(Player player){
        players--;
    }
    static void trystart(){
        if(isstart){
            return;
        }else{
            isstart=true;
        }
        new BukkitRunnable(){
            @Override
            public void run(){
                if(players>=1){
                    if(waittime==0){
                        Main game=new Main();
                        game.start(playerList);
                        for(Player p:playerList){
                            playerToGame.put(p,game);
                        }
                        cancel();
                    }else{
                        waittime--;
                    }
                }else{
                    waittime=-1;
                    cancel();
                }
            }
        }.runTaskTimer(io.github.lazypaccap.smalbedwars.spigot.Main.plugin,0L,20L);
    }
}
