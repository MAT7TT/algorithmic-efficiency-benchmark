package uk.ac.mmu.efficiency.util;

import java.util.Random;

public class DataGenerator {

    private static final Random random = new Random();

    /**
     * Generates an array of random integers.
     */
    public static int[] randomData(int size) {
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(size);
        }
        return data;
    }

    /**
     * Generates a nearly sorted array.
     */
    public static int[] nearlySortedData(int size) {
        int[] data = sortedData(size);

        int swaps = Math.max(1, size / 10);
        for (int i = 0; i < swaps; i++) {
            int index1 = random.nextInt(size);
            int index2 = random.nextInt(size);

            int temp = data[index1];
            data[index1] = data[index2];
            data[index2] = temp;
        }
        return data;
    }
    /**
     * Generates a reverse sorted array.
     */
    public static int[] sortedData(int size) {
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = i;
        }
        return data;
    }
    /**
     * Generates a reverse sorted array
     */
    public static int[] reverseSortedData(int size) {
        int[] data = new int[size];
        for (int i = 0; i < size; i ++) {
            data[i] = size - i;
        }
        return data;
    }
}
