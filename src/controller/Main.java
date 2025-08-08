package controller;

import java.util.Scanner;
import model.Player;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlayerController controller = new PlayerController();

        while (true) {
            System.out.println("\n--- IPL Player Management ---");
            System.out.println("1. Add Player");
            System.out.println("2. Update Player Stats");
            System.out.println("3. Display All Players");
            System.out.println("4. Display Top Scorer");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Player ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Team: ");
                    String team = sc.nextLine();
                    System.out.print("Enter Role: ");
                    String role = sc.nextLine();
                    System.out.print("Enter Runs: ");
                    int runs = sc.nextInt();
                    System.out.print("Enter Wickets: ");
                    int wickets = sc.nextInt();

                    Player player = new Player(id, name, team, role, runs, wickets);
                    controller.addPlayer(player);
                    break;

                case 2:
                    System.out.print("Enter Player ID to update: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter New Runs: ");
                    int nruns = sc.nextInt();
                    System.out.print("Enter New Wickets: ");
                    int nwickets = sc.nextInt();
                    controller.updatePlayerStats(uid, nruns, nwickets);
                    break;

                case 3:
                    controller.displayAllPlayers();
                    break;

                case 4:
                    controller.displayTopScorer();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
