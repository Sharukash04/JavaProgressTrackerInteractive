import java.io.*;
import java.util.*;

public class JavaProgressTrackerInteractive {
    private static final String FILE = "java_progress.csv";

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> map = load();

        while (true) {
            System.out.println("\n--- Java Progress Tracker ---");
            System.out.println("1. Add completed programs");
            System.out.println("2. Set count directly");
            System.out.println("3. Alter count (+ or -)");
            System.out.println("4. Show progress");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 5) {
                System.out.println("Exiting...");
                break;
            }

            String platform = "";
            if (choice == 1 || choice == 2 || choice == 3) {
                while (true) {
                    System.out.print("Enter platform (leetcode/hackerrank): ");
                    platform = sc.nextLine().trim().toLowerCase();
                    if (platform.equals("leetcode") || platform.equals("hackerrank")) break;
                    System.out.println("Invalid platform. Try again.");
                }
            }

            switch (choice) {
                case 1: // Add programs
                    System.out.print("Enter number of completed programs to add: ");
                    int add = sc.nextInt();
                    sc.nextLine();
                    map.put(platform, map.getOrDefault(platform, 0) + add);
                    save(map);
                    System.out.println("Added successfully.");
                    break;

                case 2: // Set programs count
                    System.out.print("Enter total count to set: ");
                    int set = sc.nextInt();
                    sc.nextLine();
                    map.put(platform, Math.max(0, set));
                    save(map);
                    System.out.println("Count set successfully.");
                    break;

                case 3: // Alter (increase or decrease)
                    System.out.print("Enter change value (+/-): ");
                    int change = sc.nextInt();
                    sc.nextLine();
                    int current = map.getOrDefault(platform, 0);
                    int newCount = Math.max(0, current + change);
                    map.put(platform, newCount);
                    save(map);
                    System.out.println("Count updated successfully. New total: " + newCount);
                    break;

                case 4: // Show progress
                    printAll(map);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    private static Map<String, Integer> load() throws IOException {
        Map<String, Integer> map = new HashMap<>();
        File f = new File(FILE);
        if (!f.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(f))) {
                pw.println("platform,count");
            }
            return map;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",", -1);
                if (parts.length < 2) continue;
                try {
                    map.put(parts[0].toLowerCase(), Integer.parseInt(parts[1].trim()));
                } catch (NumberFormatException ignored) {}
            }
        }
        return map;
    }

    private static void save(Map<String, Integer> map) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            pw.println("platform,count");
            for (Map.Entry<String, Integer> e : map.entrySet()) {
                pw.printf("%s,%d%n", e.getKey(), e.getValue());
            }
        }
    }

    private static void printAll(Map<String, Integer> map) {
        if (map.isEmpty()) {
            System.out.println("No records yet.");
            return;
        }
        System.out.println("\nPlatform    | Java Programs Solved");
        System.out.println("-------------------------------");
        map.forEach((platform, count) -> System.out.printf("%-10s | %d%n", platform, count));
    }
}
