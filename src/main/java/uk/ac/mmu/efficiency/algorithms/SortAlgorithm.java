package uk.ac.mmu.efficiency.algorithms;

public interface SortAlgorithm {

    /**
     * Sorts the given array in ascending order.
     *
     * @param data the array to sort
     */
    void sort(int[] data);

    /**
     * @return the name of the algorithm
     */
    String getName();
}
