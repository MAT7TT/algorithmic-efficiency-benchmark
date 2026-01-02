package uk.ac.mmu.efficiency.algorithms;

public class InsertionSort implements SortAlgorithm {

    @Override
    public void sort(int[] data) {
        int n = data.length;

        for (int i = 1; i < n; i++) {
            int key = data[i];
            int j = i - 1;

            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }
    @Override
    public String getName() {
        return "Insertion Sort";
    }
}
