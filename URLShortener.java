import java.util.HashMap;
import java.util.Scanner;

public class URLShortener {

    static HashMap<String, String> urlMap = new HashMap<>();
    static int counter = 1;

    public static void main(String[] args) {

        System.out.println("ALOK SHUKLA");

        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {

            System.out.println("\n===== URL SHORTENER =====");
            System.out.println("1. Shorten URL");
            System.out.println("2. Retrieve Original URL");
            System.out.println("3. Display All URLs");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter long URL: ");
                    String longUrl = sc.nextLine();

                    String shortCode = "u" + counter;
                    counter++;

                    urlMap.put(shortCode, longUrl);

                    System.out.println("Short URL: short.ly/" + shortCode);
                    break;

                case 2:
                    System.out.print("Enter short code: ");
                    String code = sc.nextLine();

                    if (urlMap.containsKey(code)) {
                        System.out.println("Original URL: " + urlMap.get(code));
                    } else {
                        System.out.println("URL not found.");
                    }
                    break;

                case 3:
                    System.out.println("\nStored URLs:");
                    for (String key : urlMap.keySet()) {
                        System.out.println("short.ly/" + key + " -> " + urlMap.get(key));
                    }
                    break;

                case 4:
                    System.out.println("Program Ended");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}