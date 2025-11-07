import java.util.*;

public class Game {
    private List<Player> players = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private String currentQuestion;

    public void start() {
        System.out.println("=== Welcome to the Ito Game ===");
        setupPlayers();
        chooseCategory();
        assignNumbers();
        discussionPhase();
        sortingPhase();
        showResult();
    }

    private void setupPlayers() {
        System.out.print("Enter number of players (2 to 8): ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter name of Player " + i + ": ");
            String name = scanner.nextLine();
            players.add(new Player(name));
        }
    }

    private void chooseCategory() {
        System.out.println("\nChoose a category:");
        List<String> cats = new ArrayList<>(QuestionBank.getCategories());
        for (int i = 0; i < cats.size(); i++) {
            System.out.println((i + 1) + ". " + cats.get(i));
        }

        int choice;
        while (true) {
            System.out.print("Enter your choice (1 to " + cats.size() + "): ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice >= 1 && choice <= cats.size()) break;
            } catch (Exception ignored) {}
            System.out.println("Invalid choice, try again!");
        }

        String category = cats.get(choice - 1);
        currentQuestion = QuestionBank.getRandomQuestion(category);
        System.out.println("\nCategory: " + category);
        System.out.println("Question: " + currentQuestion);
    }

    private void assignNumbers() {
        List<Integer> nums = Utils.generateUniqueNumbers(players.size());
        for (int i = 0; i < players.size(); i++) {
            players.get(i).setNumber(nums.get(i));
        }

        System.out.println("\nEach player will now see their number secretly!");
        for (Player p : players) {
            System.out.println("\n" + p.getName() + ", press Enter when ready to see your card...");
            scanner.nextLine();
            System.out.println("Your number is: " + p.getNumber());
            System.out.println("Press Enter to hide...");
            scanner.nextLine();
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

    private void discussionPhase() {
        System.out.println("\nDiscuss your answers! (press Enter when ready to sort)");
        scanner.nextLine();
    }

    private void sortingPhase() {
        System.out.println("\nNow enter players in the order from smallest to largest number:");
        List<Player> sorted = new ArrayList<>();

        for (int i = 1; i <= players.size(); i++) {
            System.out.print("Enter name for position " + i + ": ");
            String name = scanner.nextLine();
            Player found = players.stream()
                    .filter(p -> p.getName().equalsIgnoreCase(name))
                    .findFirst()
                    .orElse(null);
            if (found != null) sorted.add(found);
            else {
                System.out.println("No player named " + name + ", try again.");
                i--; // retry same position
            }
        }
        players = sorted;
    }

    private void showResult() {
        boolean correct = true;
        for (int i = 1; i < players.size(); i++) {
            if (players.get(i).getNumber() < players.get(i - 1).getNumber()) {
                correct = false;
                break;
            }
        }

        if (correct)
            System.out.println("\n Great job! You sorted correctly!");
        else
            System.out.println("\n Almost there! Friendship always wins in Ito!");
    }
}
