package com.casestudy.cricket;
import java.util.List;
import java.util.Map;

public class Main {
        public static void main(String[] args) {

            // Step 1: Repository object create panrom
            LeagueRepo repository = new LeagueRepo();

            // Step 2: Teams and players data get panrom
            List<Team> teams = repository.getTeams();

            List<Player> players = repository.getPlayers();

            // Step 3: DAO implementation object create panrom
            LeagueDao dao = new LeagueDaoimpl();

            // TASK 1: Team ID to Players map
            System.out.println("===== PLAYERS BY TEAM =====");

            Map<Long, List<Player>> groupedPlayers =
                    dao.groupPlayersByTeam(teams, players);

            for (Long teamId : groupedPlayers.keySet()) {

                System.out.println("Team ID: " + teamId);

                List<Player> teamPlayers = groupedPlayers.get(teamId);

                for (Player player : teamPlayers) {
                    System.out.println(player);
                }
            }

            // TASK 2: Total runs by team
            System.out.println("\n===== TOTAL RUNS BY TEAM =====");

            Map<String, Integer> totals =
                    dao.totalRunsByTeam(teams, players);

            for (String teamName : totals.keySet()) {
                System.out.println(teamName + " : " + totals.get(teamName));
            }

            // TASK 3: Top scorer
            System.out.println("\n===== TOP SCORER =====");

            Player topScorer = dao.getTopScorer(players);

            System.out.println(topScorer);

            // TASK 4: Winning team
            System.out.println("\n===== WINNING TEAM =====");

            String winner = dao.getWinningTeam(totals);

            System.out.println(winner);

            // TASK 5: Teams with no players
            System.out.println("\n===== TEAMS WITH NO PLAYERS =====");

            for (Team team : teams) {

                List<Player> teamPlayers =
                        dao.getPlayersByTeam(players, team.getId());

                if (teamPlayers.isEmpty()) {
                    System.out.println(team.getName());
                }
            }

            // TASK 6: Bonus - Top scorer of each team
            System.out.println("\n===== TOP SCORER OF EACH TEAM =====");

            for (Team team : teams) {

                List<Player> teamPlayers =
                        dao.getPlayersByTeam(players, team.getId());

                if (!teamPlayers.isEmpty()) {

                    Player topPlayer = dao.getTopScorer(teamPlayers);

                    System.out.println(
                            team.getName() + " : " + topPlayer.getName()
                                    + " - " + topPlayer.getRuns() + " runs"
                    );
                }
            }
        }
    }
