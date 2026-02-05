package view;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * A simple text-based menu for the View.
 * Uses the Command Pattern.
 */
public class TextMenu {
    private final Map<String, Command> commands;

    public TextMenu() {
        this.commands = new HashMap<>();
    }

    public void addCommand(Command c) {
        commands.put(c.getKey(), c);
    }

    private void printMenu() {
        System.out.println("\n--- Toy Language Interpreter Menu ---");
        for (Command com : commands.values()) {
            String line = String.format("%4s : %s", com.getKey(), com.getDescription());
            System.out.println(line);
        }
        System.out.println("-------------------------------------");
    }

    public void show() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            printMenu();
            System.out.print("Enter an option: ");
            String key = scanner.nextLine();
            Command com = commands.get(key);
            if (com == null) {
                System.out.println("Invalid Option. Please try again.");
                continue;
            }
            com.execute();
        }
    }
}
