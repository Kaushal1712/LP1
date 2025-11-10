public class sjfnp {
    public static void main(String[] args) {
        int n = 4;
        String p[] = {"P1","P2","P3","P4"};
        int at[] = {10,0,8,5};
        int bt[] = {2,10,4,5};
        int ct[] = new int[n], tat[] = new int[n], wt[] = new int[n];
        boolean done[] = new boolean[n];
        int time = 0, completed = 0;

        while (completed < n) {
            int idx = -1, min = 999;

            // 🔹 Find process with minimum BT that has arrived
            for (int i = 0; i < n; i++) {
                if (!done[i] && at[i] <= time && bt[i] < min) {
                    min = bt[i];
                    idx = i;
                }
            }

            // 🔹 If no process has arrived yet, increase time
            if (idx == -1) {
                time++;
                continue;
            }

            // ✅ ---- CT Logic ----
            // process starts now and runs fully (non-preemptive)
            time += bt[idx];      // add burst time to current time
            ct[idx] = time;       // this is Completion Time (CT)
            done[idx] = true;     // mark as finished
            completed++;
        }

        System.out.println("P\tAT\tBT\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            tat[i] = ct[i] - at[i];
            wt[i]  = tat[i] - bt[i];
            System.out.println(p[i] + "\t" + at[i] + "\t" + bt[i] + "\t" +
                               ct[i] + "\t" + tat[i] + "\t" + wt[i]);
        }
    }
}
