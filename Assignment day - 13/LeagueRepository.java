package com.casestudy.cricket;

import java.util.ArrayList;
import java.util.List;

public class LeagueRepository {

    public List<Team> getTeams() {
        List<Team> tList = new ArrayList<>();
        tList.add(new Team(1, "Mumbai Strikers"));
        tList.add(new Team(2, "Chennai Kings"));
        tList.add(new Team(3, "Bengaluru Blasters"));
        tList.add(new Team(4, "Delhi Dynamos"));
        return tList;
    }

    public List<Player> getPlayers(List<Team> tList) {
        Team mumbai = tList.get(0);
        Team chennai = tList.get(1);
        Team bengaluru = tList.get(2);

        List<Player> pList = new ArrayList<>();
        pList.add(new Player(1, "Rohan", 420, mumbai));
        pList.add(new Player(2, "Aman", 310, mumbai));
        pList.add(new Player(3, "Vikram", 530, chennai));
        pList.add(new Player(4, "Sanjay", 290, chennai));
        pList.add(new Player(5, "Farhan", 610, bengaluru));
        pList.add(new Player(6, "Dev", 180, bengaluru));
        pList.add(new Player(7, "Nikhil", 240, mumbai));
        return pList;
    }
}
