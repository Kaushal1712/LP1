
public class prioritynp {
    public static void main(String[] args) {
        int n = 4;
        int at[] = {10, 0, 8, 5};   // Arrival Time
        int bt[] = {2, 10, 4, 5};   // Burst Time
        int pr[] = {3, 1, 4, 2};    // Priority (1 = highest)
        int ct[] = new int[n];
        int tat[] = new int[n];
        int wt[] = new int[n];
        boolean done[] = new boolean[n];

        int completed = 0, time = 0;

        while (completed < n) {
            int idx = -1;
            int minPr = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (at[i] <= time && !done[i]) {
                    if (pr[i] < minPr) {
                        minPr = pr[i];
                        idx = i;
                    }
                }
            }

            if (idx == -1) {
                time++;
                continue;
            }

            time += bt[idx];
            ct[idx] = time;
            tat[idx] = ct[idx] - at[idx];
            wt[idx] = tat[idx] - bt[idx];
            done[idx] = true;
            completed++;
        }

        System.out.println("P\tAT\tBT\tPR\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            System.out.println("P" + (i + 1) + "\t" + at[i] + "\t" + bt[i] + "\t" + pr[i] + "\t" +
                               ct[i] + "\t" + tat[i] + "\t" + wt[i]);
        }
    }
}
