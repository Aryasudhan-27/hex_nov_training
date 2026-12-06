package com.casestudy.cricket;
import java.util.List;
import java.util.ArrayList;

public class LeagueRepo {
    public List<Team> getTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team(1, "Mumbai Strikers"));
        teams.add(new Team(2, "Chennai Kings"));
        teams.add(new Team(3, "Bengaluru Blasters"));
        teams.add(new Team(4, "Delhi Dynamos"));

        return teams;
    }

    public List<Player> getPlayers() {
        List<Player> players = new ArrayList<>();

        Team t1 = new Team(1, "Mumbai Strikers");
        Team t2 = new Team(2, "Chennai Kings");
        Team t3 = new Team(3, "Bengaluru Blasters");

        players.add(new Player(1, "arya", 420, t1));
        players.add(new Player(2, "deepak", 310, t1));

        players.add(new Player(3, "akash", 530, t2));
        players.add(new Player(4, "mey", 290, t2));

        players.add(new Player(5, "arun", 610, t3));
        players.add(new Player(6, "vijay", 180, t3));

        players.add(new Player(7, "ashwanth", 240, t1));

        return players;
    }
}
