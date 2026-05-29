import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
    private Player player;
    private List<Room> rooms = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int roomIndex = 0;

    public void start() {
        player = new Player("Held", 100);

        Room r1 = new Room("Dunkler Kerker");
        r1.setMonster(new Monster("Goblin", 30, 8, "klein"));
        r1.setItem(new Item("Heiltrank", 25));

        Room r2 = new Room("Alte Hoehle");
        r2.setMonster(new Monster("Skelett", 45, 12, "untot"));
        r2.setItem(new Item("Starker Heiltrank", 35));

        Room r3 = new Room("Thronsaal");
        r3.setMonster(new Monster("Ork", 70, 16, "boss"));

        rooms.add(r1);
        rooms.add(r2);
        rooms.add(r3);

        System.out.println("Spiel startet.");
        System.out.println("Befehle: attack, use, next, exit");

        manageTurns();
    }

    private void manageTurns() {
        while (player.isAlive()) {
            Room room = rooms.get(roomIndex);
            Monster monster = room.getMonster();

            System.out.println("\nRaum: " + room.getDescription());
            System.out.println("Dein Leben: " + player.getHealth());

            if (monster != null && monster.isAlive()) {
                System.out.println("Monster: " + monster.getName() + " (" + monster.getHealth() + " HP)");
            }

            if (room.getItem() != null) {
                System.out.println("Item: " + room.getItem().getName());
            }

            System.out.print("> ");
            String input = scanner.nextLine();

            if (input.equals("exit")) {
                break;
            }

            if (input.equals("attack")) {
                if (monster == null || !monster.isAlive()) {
                    System.out.println("Kein Monster hier.");
                } else {
                    player.attack(monster);
                    System.out.println("Du greifst an.");

                    if (monster.isAlive()) {
                        monster.attack(player);
                        System.out.println("Das Monster greift zurueck.");
                    } else {
                        System.out.println("Monster besiegt.");
                    }
                }
            } else if (input.equals("use")) {
                if (room.getItem() == null) {
                    System.out.println("Kein Item da.");
                } else {
                    player.useItem(room.getItem());
                    room.takeItem();
                    System.out.println("Item benutzt.");
                }
            } else if (input.equals("next")) {
                if (monster != null && monster.isAlive()) {
                    System.out.println("Du musst zuerst das Monster besiegen.");
                } else if (roomIndex == rooms.size() - 1) {
                    System.out.println("Du hast gewonnen.");
                    break;
                } else {
                    roomIndex++;
                }
            } else {
                System.out.println("Unbekannter Befehl.");
            }
        }

        if (!player.isAlive()) {
            System.out.println("Du bist gestorben.");
        }

        scanner.close();
        System.out.println("Spiel beendet.");
    }

    public static void main(String[] args) {
        new Game().start();
    }
}