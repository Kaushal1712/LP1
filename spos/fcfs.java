public class fcfs {
    public static void main(String[] args) {
        int n = 4;
        int at[] = {0,5,8,10};
        int bt[] = {10,5,4,2};
        int ct[] = new int[n];
        int tat[] = new int[n];
        int wt[] = new int[n];

        ct[0] = at[0] + bt[0];
        for(int i=1;i<n;i++){
            if(at[i]>ct[i-1]){
                ct[i]=at[i]+bt[i];
            }
            else {
                ct[i] = ct[i-1] + bt[i];
            }
        }
        for(int i=0;i<n;i++){
            tat[i]=ct[i]-at[i];
            wt[i]=tat[i]-bt[i];
        }
        System.out.println("P\tAT\tBT\tCT\tTAT\tWT");
        for(int i=0;i<n;i++){
            System.out.println("P"+(i+1) + "\t" + at[i] + "\t" + bt[i] + "\t" +ct[i] + "\t" + tat[i] + "\t" + wt[i]);
        }
    }
}