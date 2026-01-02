package uk.ac.mmu.efficiency;

import uk.ac.mmu.efficiency.algorithms.BubbleSort;
import uk.ac.mmu.efficiency.algorithms.InsertionSort;
import uk.ac.mmu.efficiency.algorithms.MergeSort;
import uk.ac.mmu.efficiency.algorithms.SortAlgorithm;
import uk.ac.mmu.efficiency.benchmark.BenchmarkResult;
import uk.ac.mmu.efficiency.benchmark.BenchmarkRunner;

import java.util.Arrays;
import java.util.List;

public class App {

    public static void main(String[] args) {

        List<SortAlgorithm> algorithms = Arrays.asList(
                new BubbleSort(),
                new InsertionSort(),
                new MergeSort()
        );
        int[] inputSizes = {1000, 5000, 10000};

        String[] dataTypes = {
                "RANDOM",
                "SORTED",
                "NEARLY_SORTED",
                "REVERSED"
        };

        BenchmarkRunner runner = new BenchmarkRunner();

        for (String dataType : dataTypes) {
            System.out.println("\n=== Data Type: " + dataType + "===");

            for (int size: inputSizes) {
                System.out.println("\nInput size: " + size);

                List<BenchmarkResult> results =
                        runner.runBenchmark(algorithms, size, dataType);

                for (BenchmarkResult result : results) {
                    System.out.println(
                            result.getAlgorithmName() +
                            " -> " +
                            result.getExecutionTime() +
                            " ns"
                    );
                }
            }
        }
    }

}
