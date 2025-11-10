public class sjfp {
    public static void main(String[] args) {
        String[] p = {"P1", "P2", "P3", "P4"};
        int[] at = {10, 0, 8, 5};
        int[] bt = {2, 10, 4, 5};
        int n = p.length;
        int[] rt = bt.clone();      // remaining time
        int[] ct = new int[n];      // completion time
        int[] start = new int[n];   // first time process runs
        boolean[] started = new boolean[n];
        boolean[] done = new boolean[n];
        int time = 0, completed = 0;
        while (completed < n) {
            int idx = -1, min = 9999;
            // find process with smallest remaining time among arrived ones
            for (int i = 0; i < n; i++) {
                if (!done[i] && at[i] <= time && rt[i] < min && rt[i] > 0) {
                    min = rt[i];
                    idx = i;
                }
            }
            if (idx == -1) { // no process arrived yet
                time++;
                continue;
            }
            // record first time process starts
            if (!started[idx]) {
                start[idx] = time;
                started[idx] = true;
            }
            // run for 1 second
            rt[idx]--;
            time++;
            // if process finished
            if (rt[idx] == 0) {
                done[idx] = true;
                ct[idx] = time;
                completed++;
            }
        }
        System.out.println("Process\tAT\tBT\tCT\tTAT\tWT\tRT");
        for (int i = 0; i < n; i++) {
            int tat = ct[i] - at[i];
            int wt = tat - bt[i];
            int rtVal = start[i] - at[i];
            System.out.println(p[i] + "\t" + at[i] + "\t" + bt[i] + "\t" + ct[i] + "\t" + tat + "\t" + wt + "\t" + rtVal);
        }
    }
}
