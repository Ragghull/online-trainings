package com.casestudy.cricket;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        LeagueRepository repo = new LeagueRepository();
        LeagueDao dao = new LeagueDaoImpl();

        List<Team> tList = repo.getTeams();
        List<Player> pList = repo.getPlayers(tList);

        System.out.println("1. Players of each team");
        Map<Long, List<Player>> grouped = dao.groupPlayersByTeam(tList, pList);
        for (Long id : grouped.keySet()) {
            System.out.println("Team id " + id + " -> " + grouped.get(id));
        }

        System.out.println();
        System.out.println("2. Total runs of each team");
        Map<String, Integer> totals = dao.totalRunsByTeam(tList, pList);
        System.out.println(totals);

        System.out.println();
        System.out.println("3. Top scorer of the league");
        System.out.println(dao.getTopScorer(pList));

        System.out.println();
        System.out.println("4. Winning team");
        System.out.println(dao.getWinningTeam(totals));

        System.out.println();
        System.out.println("5. Teams with no players");
        for (Team t : tList) {
            if (grouped.get(t.getId()).isEmpty()) {
                System.out.println(t.getName());
            }
        }

        System.out.println();
        System.out.println("6. Top scorer of each team");
        for (Team t : tList) {
            List<Player> teamPlayers = grouped.get(t.getId());
            if (!teamPlayers.isEmpty()) {
                System.out.println(t.getName() + " -> " + dao.getTopScorer(teamPlayers).getName());
            }
        }
    }
}
