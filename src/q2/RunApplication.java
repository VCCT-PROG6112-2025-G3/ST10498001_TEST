package q2;

import java.util.Scanner;

interface ICricket {
    String getBatsman();
    String getStadium();
    int getRunsScored();
}

/**
 * Abstract class Cricket implements ICricket.
 * Stores batsman name, stadium name, and runs scored.
 */
abstract class Cricket implements ICricket {
    protected String batsman;
    protected String stadium;
    protected int runs;

    /**
     * Constructor to set up the cricket data.
     */
    public Cricket(String batsman, String stadium, int runs) {
        this.batsman = batsman;
        this.stadium = stadium;
        this.runs = runs;
    }

    // Implement interface getters
    @Override
    public String getBatsman() { return batsman; }

    @Override
    public String getStadium() { return stadium; }

    @Override
    public int getRunsScored() { return runs; }
}

/**
 * Subclass that extends Cricket and provides a printReport method.
 */
class CricketRunsScored extends Cricket {
    public CricketRunsScored(String batsman, String stadium, int runs) {
        super(batsman, stadium, runs);
    }

    /**
     * Prints a simple report of the batsman, stadium, and runs.
     */
    public void printReport() {
        System.out.println("=== Batsman Career Runs at Stadium ===");
        System.out.println("Batsman : " + getBatsman());
        System.out.println("Stadium : " + getStadium());
        System.out.println("Runs    : " + getRunsScored());
    }
}

/**
 * Public runner class for Question 2.
 * This class provides a console interface for the user to enter values,
 * and then it constructs CricketRunsScored and prints the report.
 */
public class RunApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read batsman name
        System.out.print("Enter Batsman Name (press Enter to use sample 'Jacques Kallis'): ");
        String batsman = scanner.nextLine().trim();
        if (batsman.isEmpty()) batsman = "Jacques Kallis";

        // Read stadium name
        System.out.print("Enter Stadium Name (press Enter to use sample 'Wanderers'): ");
        String stadium = scanner.nextLine().trim();
        if (stadium.isEmpty()) stadium = "Wanderers";

        // Read runs scored: if invalid input, use sample value
        System.out.print("Enter Runs Scored (press Enter to use sample 6200): ");
        String runsInput = scanner.nextLine().trim();
        int runs;
        if (runsInput.isEmpty()) {
            runs = 6200;
        } else {
            try {
                runs = Integer.parseInt(runsInput);
                if (runs < 0) {
                    System.out.println("Negative runs entered; using sample value 6200.");
                    runs = 6200;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number; using sample value 6200.");
                runs = 6200;
            }
        }

        // Create the CricketRunsScored instance and print the report
        CricketRunsScored record = new CricketRunsScored(batsman, stadium, runs);
        System.out.println(); // blank line before report
        record.printReport();

        scanner.close();
    }
}

