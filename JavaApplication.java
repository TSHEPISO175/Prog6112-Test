public class JavaApplication {
    public static void main(String[] args) {
        // batsmen
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        // stadiums
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        // runs[batsman][stadium]
        int[][] runs = {
            {3800, 5000, 3500}, // Kallis
            {4200, 3700, 5000}, // Amla
            {3900, 3900, 5200}  // AB
        };

        // display runs per batsman
        System.out.println("=== Batsman Runs Report ===");
        for (int i = 0; i < batsmen.length; i++) {
            int totalRuns = 0;
            System.out.println(batsmen[i] + ":");
            for (int j = 0; j < stadiums.length; j++) {
                System.out.println("  " + stadiums[j] + ": " + runs[i][j]);
                totalRuns += runs[i][j];
            }
            System.out.println("  Total Runs: " + totalRuns);
            System.out.println();
        }

        // highest runs per stadium
        System.out.println("=== Highest Runs Per Stadium ===");
        for (int j = 0; j < stadiums.length; j++) {
            int highest = 0;
            String bestBatsman = "";
            for (int i = 0; i < batsmen.length; i++) {
                if (runs[i][j] > highest) {
                    highest = runs[i][j];
                    bestBatsman = batsmen[i];
                }
            }
            System.out.println(stadiums[j] + ": " + bestBatsman + " (" + highest + ")");
        }

        // stadium with most total runs
        int maxTotal = 0;
        String bestStadium = "";
        for (int j = 0; j < stadiums.length; j++) {
            int stadiumTotal = 0;
            for (int i = 0; i < batsmen.length; i++) {
                stadiumTotal += runs[i][j];
            }
            if (stadiumTotal > maxTotal) {
                maxTotal = stadiumTotal;
                bestStadium = stadiums[j];
            }
        }
        System.out.println("\nStadium with most runs: " + bestStadium + " (" + maxTotal + ")");
    }
}