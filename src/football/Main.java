package football;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PlayerData player1 = new PlayerData();
        System.out.print("Enter the name of the first astronaut: ");
        player1.name = scanner.nextLine();
        System.out.print("Enter seconds spent on the field by " + player1.name + ": ");
        player1.secondsOnField = scanner.nextInt();

        scanner.nextLine();

        PlayerData player2 = new PlayerData();
        System.out.print("Enter the name of the second astronaut: ");
        player2.name = scanner.nextLine();
        System.out.print("Enter seconds spent on the field by " + player2.name + ": ");
        player2.secondsOnField = scanner.nextInt();

        System.out.println("\n--- Who Is The Best ---");
        if (player1.secondsOnField > player2.secondsOnField) {
            System.out.println(player1.name);
        } else if (player2.secondsOnField > player1.secondsOnField) {
            System.out.println(player2.name);
        } else {
            System.out.println(player1.name + " and " + player2.name);
        }

        scanner.close();
    }
}
