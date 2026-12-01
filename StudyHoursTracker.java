import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import java.time.LocalDate;
import java.time.DayOfWeek;

public class StudyHoursTracker {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nStudy Hours Tracker");
            System.out.println("1. Log study session");
            System.out.println("2. View weekly statistics");
            System.out.println("3. Check weekly study goal");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                logSession();
            } else if (choice.equals("2")) {
                weeklyStats();
            } else if (choice.equals("3")) {
                checkGoal();
            } else if (choice.equals("4")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }

    public static void logSession() {
        while (true) {
            System.out.print("Enter subject: ");
            String subject = scanner.nextLine().trim();
            if (subject.isEmpty() || subject.contains(",")) {
                System.out.println("Enter a nonempty subject without commas.");
                continue;
            }
            try {
                System.out.print("Enter date (YYYY-MM-DD): ");
                LocalDate date = LocalDate.parse(scanner.nextLine());
                System.out.print("Enter minutes studied: ");
                int minutes = Integer.parseInt(scanner.nextLine());
                if (minutes <= 0 || date.isAfter(LocalDate.now())) {
                    System.out.println("Invalid duration or date. Try again.");
                    continue;
                }
                // Append so earlier sessions survive each new entry.
                try (FileWriter writer = new FileWriter("sessions.csv", true)) {
                    writer.write(subject + "," + date + "," + minutes + "\n");
                }
                System.out.println("Session saved!");
                return;
            } catch (IOException e) {
                System.out.println("Could not save session.");
                return;
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    public static int weeklyStats() {
        LocalDate today = LocalDate.now();
        LocalDate monday = today.with(DayOfWeek.MONDAY);
        ArrayList<String> subjects = new ArrayList<>();
        ArrayList<Integer> durations = new ArrayList<>();
        int total = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("sessions.csv"))) {
            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    try {
                        String subject = parts[0];
                        LocalDate date = LocalDate.parse(parts[1]);
                        int minutes = Integer.parseInt(parts[2]);
                        if (minutes > 0 && !date.isBefore(monday) && !date.isAfter(today)) {
                            total += minutes;
                            int index = subjects.indexOf(subject);
                            // Matching indexes keep each subject paired with its total.
                            if (index == -1) {
                                subjects.add(subject);
                                durations.add(minutes);
                            } else {
                                durations.set(index, durations.get(index) + minutes);
                            }
                        }
                    } catch (RuntimeException e) {
                        System.out.println("Skipping invalid session.");
                    }
                }
                line = reader.readLine();
            }
        } catch (FileNotFoundException e) {
            System.out.println("No sessions recorded yet.");
        } catch (IOException e) {
            System.out.println("Could not read sessions.");
            return -1;
        }
        System.out.println("\nWeekly Statistics");
        for (int i = 0; i < subjects.size(); i++) {
            System.out.printf("%s: %.2f hours%n", subjects.get(i), durations.get(i) / 60.0);
        }
        System.out.printf("Total: %.2f hours%n", total / 60.0);
        return total;
    }
    public static void checkGoal() {
        System.out.print("Enter weekly goal in hours: ");
        try {
            int goal = Integer.parseInt(scanner.nextLine());
            if (goal <= 0) {
                System.out.println("Goal must be positive.");
                return;
            }
            int total = weeklyStats();
            if (total < 0) {
                return;
            }
            double remaining = goal - total / 60.0;
            if (remaining <= 0) {
                System.out.println("Weekly goal reached!");
            } else {
                System.out.printf("%.2f hours left to reach your goal.%n", remaining);
            }
        } catch (NumberFormatException e) {
            System.out.println("Enter a whole number.");
        }
    }
}
