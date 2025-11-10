import java.util.*;

public class Optimal {
    public static void main(String[] args) {
        
        int pages[] = {2, 3, 2, 1, 5, 2, 4, 5, 3, 2, 5, 2};
        int n = pages.length;
        int f = 3;
        int[] frame = new int[f];
        Arrays.fill(frame, -1);
        int faults = 0;
        
        System.out.println("Optimal Page Replacement: \n");

        for(int i = 0; i < n; i++) {
            int p = pages[i];
            boolean hit = false;
            
            // check for hit
            for(int j = 0; j < f; j++) {
                if(frame[j] == p) {
                    hit = true;
                    break;
                }
            }
            
            if(!hit) { // if not found -> page fault
                int replace = -1;
                int farthest = -1;

                // find the page that will be used farthest in future 
                for(int j = 0; j < f; j++) {
                    int k;
                    for(k = i+1; k < n; k++) {
                        if(frame[j] == pages[k])
                        break;
                    }
                    if(k > farthest) {
                        farthest = k;
                        replace = j;
                    }
                }

                // if empty frame found
                for(int j = 0; j < f; j++) {
                    if(frame[j] == -1) {
                        replace = j;
                        break;
                    }  
                }

                // replace that page 
                frame[replace] = p;
                faults++;
            }

            // print frames after each step 
            System.out.print("Frames: ");
            for(int x : frame) {
                System.out.print((x == -1 ? "-" : x) + " ");
            }
            System.out.println(hit ? "(Hit)" : "(Miss)");

        }
            System.out.println("\nTotal Page Faults = " + faults);
    }

}
