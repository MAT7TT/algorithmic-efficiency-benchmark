package uk.ac.mmu.efficiency.algorithms;

public class MergeSort implements SortAlgorithm {

    @Override
    public void sort(int[] data) {
        if (data.length < 2) {
            return;
        }
        mergeSort(data, 0, data.length - 1);
    }
    private void mergeSort(int[] data, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(data, left, mid);
            mergeSort(data, mid + 1, right);

            merge(data, left, mid, right);
        }
    }
    private void merge(int[] data, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = data[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = data[mid + 1 + j];
        }
        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                data[k] = leftArray[i];
                i++;
            } else {
                data[k] = rightArray[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            data[k] = leftArray[i];
            i++;
            k++;
        }
        while (j < n2) {
            data[k] = rightArray[j];
            j++;
            k++;
        }
    }
    @Override
    public String getName() {
        return "Merge Sort";
    }
}
