public class RoundRobin {
    public static void main(String[] args) {
        int n = 4; // number of processes
        int tq = 1; // time quantum
        int at[] = {10, 0, 8, 5};
        int bt[] = {2, 10, 4, 5};
        int rt[] = new int[n]; // remaining time
        int ct[] = new int[n]; // completion time
        int tat[] = new int[n]; // turnaround time
        int wt[] = new int[n]; // waiting time

        for (int i = 0; i < n; i++)
            rt[i] = bt[i];

        int time = 0, done = 0;

        while (done < n) {
            boolean check = false;
            for (int i = 0; i < n; i++) {
                if (at[i] <= time && rt[i] > 0) {
                    check = true;
                    if (rt[i] > tq) {
                        time += tq;
                        rt[i] -= tq;
                    } else {
                        time += rt[i];
                        ct[i] = time;
                        rt[i] = 0;
                        done++;
                    }
                }
            }
            // If no process is ready at current time, move time forward
            if (!check) time++;
        }

        // Calculate TAT and WT
        for (int i = 0; i < n; i++) {
            tat[i] = ct[i] - at[i];
            wt[i] = tat[i] - bt[i];
        }

        // Display output
        System.out.println("P\tAT\tBT\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            System.out.println("P" + (i + 1) + "\t" + at[i] + "\t" + bt[i] + "\t" + ct[i] + "\t" + tat[i] + "\t" + wt[i]);
        }
    }
}
