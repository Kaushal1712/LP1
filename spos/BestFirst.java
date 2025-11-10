import java.util.*;

public class BestFirst {
    public static void main(String[] args) {
        int blockSize[] = {100, 500, 200, 300, 600};
        int processSize[] = {212, 417, 112, 426};

        System.out.println("---- FIRST FIT ----");
        firstFit(blockSize.clone(), processSize);

        System.out.println("\n---- BEST FIT ----");
        bestFit(blockSize.clone(), processSize);
    }

    static void firstFit(int blockSize[], int processSize[]) {
        int n = blockSize.length;
        int m = processSize.length;
        int allocation[] = new int[m]; // which block is assigned
        Arrays.fill(allocation, -1);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (blockSize[j] >= processSize[i]) {
                    allocation[i] = j;
                    blockSize[j] -= processSize[i];
                    break;
                }
            }
        }

        System.out.println("Process\tSize\tBlock");
        for (int i = 0; i < m; i++) {
            System.out.print("P" + (i + 1) + "\t" + processSize[i] + "\t");
            if (allocation[i] != -1)
                System.out.println("B" + (allocation[i] + 1));
            else
                System.out.println("Not Allocated");
        }
    }

    static void bestFit(int blockSize[], int processSize[]) {
        int n = blockSize.length;
        int m = processSize.length;
        int allocation[] = new int[m];
        Arrays.fill(allocation, -1);

        for (int i = 0; i < m; i++) {
            int bestIdx = -1;
            for (int j = 0; j < n; j++) {
                if (blockSize[j] >= processSize[i]) {
                    if (bestIdx == -1 || blockSize[j] < blockSize[bestIdx])
                        bestIdx = j;
                }
            }
            if (bestIdx != -1) {
                allocation[i] = bestIdx;
                blockSize[bestIdx] -= processSize[i];
            }
        }

        System.out.println("Process\tSize\tBlock");
        for (int i = 0; i < m; i++) {
            System.out.print("P" + (i + 1) + "\t" + processSize[i] + "\t");
            if (allocation[i] != -1)
                System.out.println("B" + (allocation[i] + 1));
            else
                System.out.println("Not Allocated");
        }
    }
}

