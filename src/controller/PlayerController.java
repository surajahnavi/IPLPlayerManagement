package controller;

import java.util.ArrayList;
import java.util.List;
import model.Player;
import view.PlayerView;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();

    public void addPlayer(Player player) {
        players.add(player);
        System.out.println(player.getName() + " added successfully!");
    }

    public void updatePlayerStats(int id, int runs, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(runs);
                p.setWickets(wickets);
                System.out.println("Updated stats for " + p.getName());
                return;
            }
        }
        System.out.println("Player not found!");
    }

    public void displayAllPlayers() {
        if (players.isEmpty()) {
            System.out.println("No players available.");
            return;
        }
        for (Player p : players) {
            view.displayPlayerDetails(p);
        }
    }

    public void displayTopScorer() {
        if (players.isEmpty()) {
            System.out.println("No players to display.");
            return;
        }
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getRuns() > top.getRuns()) {
                top = p;
            }
        }
        System.out.println("Top Scorer: " + top.getName() + " (" + top.getRuns() + " runs)");
    }
}
