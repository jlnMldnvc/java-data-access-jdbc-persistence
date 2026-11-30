package console;

import dao.DataAccessException;

import java.util.List;

public final class Menu {

    public record Item(String label, Runnable action) {
    }

    public static Item item(String label, Runnable action) {
        return new Item(label, action);
    }

    private final String title;
    private final String backLabel;
    private final ConsoleIO consoleIO;
    private final List<Item> items;

    public Menu(String title, String backLabel, ConsoleIO consoleIO, Item... items) {
        this.title = title;
        this.backLabel = backLabel;
        this.consoleIO = consoleIO;
        this.items = List.of(items);
    }

    public Menu(String title, ConsoleIO consoleIO, Item... items) {
        this(title, "Back", consoleIO, items);
    }

    public void run() {
        while (true) {
            System.out.println();
            System.out.println(title);
            System.out.println();
            for (int i = 0; i < items.size(); i++)
                System.out.println((i + 1) + ". " + items.get(i).label());
            System.out.println("0. " + backLabel);

            int choice = consoleIO.readIntInRange("Choose option 0-" + items.size() + ":", 0, items.size());
            if (choice == 0)
                return;

            try {
                items.get(choice - 1).action().run();
            } catch (DataAccessException e) {
                System.out.println("Database error: " + e.getMessage());
                if (e.getCause() != null)
                    System.err.println("Details: " + e.getCause().getMessage());
            }
        }
    }
}