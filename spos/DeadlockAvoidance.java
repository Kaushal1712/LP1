import java.util.*;

class DeadlockAvoidance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, m;  // n = number of processes, m = number of resources
        System.out.println("Enter number of processes: ");
        n = sc.nextInt();
        System.out.println("Enter number of resources: ");
        m = sc.nextInt();

        int[][] allocation = new int[n][m];
        int[][] max = new int[n][m];
        int[] available = new int[m];
        
        System.out.println("Enter Allocation Matrix: ");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                allocation[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter Max Matrix: ");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                max[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter Available Resources: ");
        for(int i = 0; i < m; i++) {
            available[i] = sc.nextInt();
        }

        int[][] need = new int[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                need[i][j] = max[i][j] - allocation[i][j];
            }
        }

        boolean[] finish = new boolean[n];
        int[] safeSeq = new int[n];
        int count = 0;

        while(count < n) {
            boolean found = false;
            for(int i = 0; i < n; i++) {
                if(!finish[i]) {
                    int j; 
                    for(j = 0; j < m; j++) 
                        if(need[i][j] > available[j])
                            break;

                    if(j == m) { // all needs can be satisfied
                        for(int k = 0; k < m; k++) 
                            available[k] += allocation[i][k];
                        safeSeq[count++] = i;
                        finish[i] = true;
                        found = true;
                    }

                }
            }
            if(!found) {
                System.out.println("System is in UNSAFE state (Deadlock Possible!)");
                return;
            }
        }
            System.out.println("System is in SAFE state.");
            System.out.println("Safe Sequence: ");
            for(int i = 0; i < n; i++) 
                System.out.println("p" + safeSeq[i] + " ");
    }
}