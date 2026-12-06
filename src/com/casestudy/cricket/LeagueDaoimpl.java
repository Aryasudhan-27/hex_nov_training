package com.casestudy.cricket;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class LeagueDaoimpl implements  LeagueDao{
    @Override
    public List<Player> getPlayersByTeam(List<Player> pList, long teamId) {
        List<Player> result= new ArrayList<>();

        for(Player p: pList){
            if(p.getTeam().getId()== teamId){
                result.add(p);
            }
        }
        return result;
    }

    @Override
    public Map<Long, List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList) {
        Map<Long,List<Player>> map= new HashMap<>();
        for (Team team : tList) {
            map.put(team.getId(), new ArrayList<>());
        }

        for (Player player : pList) {
            long teamId = player.getTeam().getId();
            map.get(teamId).add(player);
        }
        return map;
    }

    @Override
    public Map<String, Integer> totalRunsByTeam(List<Team> tList, List<Player> pList) {
        Map<String,Integer> truns= new HashMap<>();

        for(Team t:tList){
            truns.put(t.getName(),0);
        }
        for (Player player : pList) {

            String teamName = player.getTeam().getName();
            int currentTotal = truns.get(teamName);
            truns.put(teamName, currentTotal + player.getRuns());
        }

        return truns;

    }

    @Override
    public Player getTopScorer(List<Player> pList) {
        Player topscorer= pList.get(0);

        for(Player player: pList){
            if(player.getRuns()>topscorer.getRuns()){
                topscorer=player;
            }
        }
        return topscorer;
    }

    @Override
    public String getWinningTeam(Map<String, Integer> totals) {

            String winningTeam = "";
            int highestRuns = -1;
            for (String teamName : totals.keySet()) {

                int runs = totals.get(teamName);

                if (runs > highestRuns) {
                    highestRuns = runs;
                    winningTeam = teamName;
                }
            }

            return winningTeam;
        }
    }
