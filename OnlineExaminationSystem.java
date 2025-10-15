import java.util.*;

public class OnlineExaminationSystem {
    static Scanner scanner = new Scanner(System.in);
    static Map<String, String> userDatabase = new HashMap<>();
    static String currentUser = "";
    static int score = 0;

    public static void main(String[] args) {
        userDatabase.put("user1", "pass1"); // Default user

        while (true) {
            System.out.println("\n--- Online Examination System ---");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                if (login()) {
                    mainMenu();
                }
            } else {
                System.out.println("Exiting the system. Goodbye!");
                break;
            }
        }
    }

    static boolean login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (userDatabase.containsKey(username) && userDatabase.get(username).equals(password)) {
            currentUser = username;
            System.out.println("Login successful. Welcome, " + username + "!");
            return true;
        } else {
            System.out.println("Invalid credentials.");
            return false;
        }
    }

    static void mainMenu() {
        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Update Profile (Change Password)");
            System.out.println("2. Start Exam");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1 -> updateProfile();
                case 2 -> startExam();
                case 3 -> {
                    System.out.println("Logging out...");
                    currentUser = "";
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void updateProfile() {
        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();
        userDatabase.put(currentUser, newPassword);
        System.out.println("Password updated successfully.");
    }

    static void startExam() {
        System.out.println("\n Starting Exam. You have 60 seconds to complete it.");
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            public void run() {
                System.out.println("\n Time’s up! Auto-submitting your exam...");
                System.out.println("Your Score: " + score + " out of 5");
                timer.cancel();
                mainMenu();
            }
        };
        timer.schedule(task, 60000); // 60 seconds

        score = 0;

        // Simple MCQ questions
        String[] questions = {
                "1. What is the capital of France?\nA. London\nB. Paris\nC. Rome\nD. Berlin",
                "2. What is 5 + 3?\nA. 5\nB. 8\nC. 10\nD. 15",
                "3. Which language is used for Android development?\nA. Swift\nB. Kotlin\nC. JavaScript\nD. Ruby",
                "4. Who wrote 'Romeo and Juliet'?\nA. Shakespeare\nB. Dickens\nC. Orwell\nD. Poe",
                "5. What color do you get when you mix red and white?\nA. Purple\nB. Pink\nC. Orange\nD. Brown"
        };

        char[] answers = {'B', 'B', 'B', 'A', 'B'};

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);
            System.out.print("Your answer (A/B/C/D): ");
            char userAnswer = scanner.next().toUpperCase().charAt(0);

            if (userAnswer == answers[i]) {
                score++;
            }
        }

        timer.cancel(); // Cancel timer if user finishes early
        System.out.println("\n Exam submitted successfully.");
        System.out.println(" Your Score: " + score + " out of " + questions.length);
    }
}
