package q1;

public class RunsReport {
    public static void main(String[] args) {

        // batsmen and stadium names
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        // runs[stadiumIndex][batsmanIndex]
        int[][] runs = {
            {5000, 3800, 4200}, // Kingsmead
            {3500, 3700, 3900}, // St Georges
            {6200, 5000, 5200}  // Wanderers
        };

        // 1) total runs per batsman using a single-dimensional array
        int[] batsmanTotals = new int[batsmen.length]; // holds totals for each batsman
        for (int s = 0; s < stadiums.length; s++) {
            for (int b = 0; b < batsmen.length; b++) {
                batsmanTotals[b] += runs[s][b];
            }
        }

        System.out.println("=== Total Runs by Each Batsman ===");
        for (int b = 0; b < batsmen.length; b++) {
            System.out.printf("%-20s : %d%n", batsmen[b], batsmanTotals[b]);
        }

        // 2) highest runs per stadium (who scored the most at each stadium)
        System.out.println("\n=== Highest Runs per Stadium ===");
        for (int s = 0; s < stadiums.length; s++) {
            int bestIndex = 0;
            int maxRuns = runs[s][0];
            for (int b = 1; b < batsmen.length; b++) {
                if (runs[s][b] > maxRuns) {
                    maxRuns = runs[s][b];
                    bestIndex = b;
                }
            }
            System.out.printf("%-12s : %s (%d)%n", stadiums[s], batsmen[bestIndex], maxRuns);
        }

        // 3) stadium with the most total runs (sum across batsmen for each stadium)
        int bestStadiumIndex = 0;
        int maxStadiumTotal = 0;
        for (int s = 0; s < stadiums.length; s++) {
            int stadiumTotal = 0;
            for (int b = 0; b < batsmen.length; b++) {
                stadiumTotal += runs[s][b];
            }
            if (stadiumTotal > maxStadiumTotal) {
                maxStadiumTotal = stadiumTotal;
                bestStadiumIndex = s;
            }
        }
        System.out.println("\n=== Stadium with Most Runs ===");
        System.out.printf("%s (%d total runs)%n", stadiums[bestStadiumIndex], maxStadiumTotal);
    }
}


