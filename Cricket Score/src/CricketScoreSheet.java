import java.util.Scanner;

public class CricketScoreSheet {
    private int teamARuns, teamBRuns;
    private int teamAWickets, teamBWickets;
    private int teamAOvers, teamBOvers;
    private int ballsInCurrentOverA, ballsInCurrentOverB;
    private int currentTeam; // 1 for Team A, 2 for Team B

    private static final int MAX_OVERS = 2;
    private static final int MAX_WICKETS = 3;

    public CricketScoreSheet() {
        teamARuns = teamBRuns = 0;
        teamAWickets = teamBWickets = 0;
        teamAOvers = teamBOvers = 0;
        ballsInCurrentOverA = ballsInCurrentOverB = 0;

        currentTeam = 1; // Default: Start with Team A
    }

    public void switchTeam() {
        currentTeam = (currentTeam == 1) ? 2 : 1;
        System.out.println("Switched to " + (currentTeam == 1 ? "Team A" : "Team B"));
    }

    public void addRun(int runsScored) {
        if (isInningsOver()) {
            System.out.println("Innings is over for Team " + (currentTeam == 1 ? "A" : "B"));
            return;
        }

        if (currentTeam == 1) {
            teamARuns += runsScored;
            ballsInCurrentOverA++;
            checkOver();
        } else {
            teamBRuns += runsScored;
            ballsInCurrentOverB++;
            checkOver();
        }
    }

    public void addWicket() {
        if (isInningsOver()) {
            System.out.println("Innings is over for Team " + (currentTeam == 1 ? "A" : "B"));
            return;
        }

        if (currentTeam == 1) {
            teamAWickets++;
            ballsInCurrentOverA++;
            checkOver();
        } else {
            teamBWickets++;
            ballsInCurrentOverB++;
            checkOver();
        }
    }

    public boolean isInningsOver() {
        if (currentTeam == 1) {
            return teamAOvers >= MAX_OVERS || teamAWickets >= MAX_WICKETS;
        } else {
            return teamBOvers >= MAX_OVERS || teamBWickets >= MAX_WICKETS;
        }
    }

    public void checkOver() {
        if (currentTeam == 1 && ballsInCurrentOverA == 6) {
            teamAOvers++;
            ballsInCurrentOverA = 0;
        } else if (currentTeam == 2 && ballsInCurrentOverB == 6) {
            teamBOvers++;
            ballsInCurrentOverB = 0;
        }
    }

    public void displayScore() {
        System.out.println("\n🏏 Team A Score: " + teamARuns + "/" + teamAWickets + " (" + teamAOvers + "." + ballsInCurrentOverA + " overs)");
        System.out.println("🏏 Team B Score: " + teamBRuns + "/" + teamBWickets + " (" + teamBOvers + "." + ballsInCurrentOverB + " overs)");
    }

    public static void main(String[] args) {
        CricketScoreSheet scoreSheet = new CricketScoreSheet();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n🏏 Cricket Score Sheet");
            System.out.println("1. Add Run");
            System.out.println("2. Add Wicket");
            System.out.println("3. Display Score");
            System.out.println("4. Switch Team");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter runs scored: ");
                    int runsScored = scanner.nextInt();
                    scoreSheet.addRun(runsScored);
                    break;
                case 2:
                    scoreSheet.addWicket();
                    break;
                case 3:
                    scoreSheet.displayScore();
                    break;
                case 4:
                    scoreSheet.switchTeam();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}