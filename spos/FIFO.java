import java.util.*;

public class FIFO {
    public static void main(String[] args) {
        int pages[] = {2, 3, 3, 1, 5, 2, 4, 5, 3, 2, 5, 2}; // Reference string
        int n = pages.length; 
        int f = 3; // No. of frames

        int frame[] = new int[f];
        Arrays.fill(frame, -1); // Initially empty
        int front = 0, faults = 0;

        System.out.println("FIFO Page Replacement:\n");

        for(int p : pages) {
            boolean hit = false;
            for(int x : frame) {
                if(x == p) {
                    hit = true;
                }
            }
            if(!hit) {
                frame[front] = p;
                front = (front + 1) % f;
                faults++;
            }
            
            // Print current frame content
            System.out.print("Frames: ");
            for(int x : frame)
            System.out.print((x == -1 ? "-" : x) + " ");
            System.out.println(hit ? " (Hit)" : " (Miss)");
        }

        System.out.println("\nTotal Page Faults = " + faults);
    }
}
