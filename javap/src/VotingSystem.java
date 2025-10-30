import java.util.Scanner;

class VotingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of candidates: ");
        int n = sc.nextInt();
        sc.nextLine();
        
        // 2D Array: candidate name and votes
        String[][] candidates = new String[n][2];
        
        System.out.println("Enter candidate names:");
        for (int i = 0; i < n; i++) {
            System.out.print("Candidate " + (i + 1) + ": ");
            candidates[i][0] = sc.nextLine();
            candidates[i][1] = "0";
        }
        
        System.out.print("\nEnter number of voters: ");
        int voters = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Voting started:");
        for (int i = 0; i < voters; i++) {
            System.out.print("Voter " + (i + 1) + ", enter candidate number (1-" + n + "): ");
            int choice = sc.nextInt() - 1;
            if (choice >= 0 && choice < n) {
                int votes = Integer.parseInt(candidates[choice][1]);
                candidates[choice][1] = String.valueOf(votes + 1);
            }
        }
        
        System.out.println("\n========== PROJECT 10: Voting System ==========");
        System.out.println("Vote Count:");
        for (int i = 0; i < n; i++) {
            System.out.println(candidates[i][0] + ": " + candidates[i][1] + " votes");
        }
        
        int maxVotes = 0, winner = 0;
        for (int i = 0; i < n; i++) {
            int votes = Integer.parseInt(candidates[i][1]);
            if (votes > maxVotes) {
                maxVotes = votes;
                winner = i;
            }
        }
        
        System.out.println("\nWinner: " + candidates[winner][0] + " with " + maxVotes + " votes");
        System.out.println();

        sc.close();
    }
}