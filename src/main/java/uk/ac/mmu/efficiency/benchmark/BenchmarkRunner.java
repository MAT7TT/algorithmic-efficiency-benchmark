package uk.ac.mmu.efficiency.benchmark;

import uk.ac.mmu.efficiency.algorithms.SortAlgorithm;
import uk.ac.mmu.efficiency.util.DataGenerator;
import uk.ac.mmu.efficiency.util.Timer;

import java.util.ArrayList;
import java.util.List;

public class BenchmarkRunner {

    public List<BenchmarkResult> runBenchmark(
            List<SortAlgorithm> algorithms,
            int inputSize,
            String dataType
    ) {
        List<BenchmarkResult> results = new ArrayList<>();

        int[] baseData = generateData(inputSize, dataType);

        for (SortAlgorithm algorithm: algorithms) {

            int[] dataCopy = baseData.clone();

            Timer timer = new Timer();
            timer.start();
            algorithm.sort(dataCopy);
            long timeTaken = timer.stop();

            results.add(new BenchmarkResult(
                    algorithm.getName(),
                    dataType,
                    inputSize,
                    timeTaken
            ));
        }
        return results;
    }
    private int[] generateData(int size, String dataType) {
        switch (dataType) {
            case "RANDOM":
                return DataGenerator.randomData(size);
            case "SORTED":
                return DataGenerator.sortedData(size);
            case "NEARLY_SORTED":
                return DataGenerator.nearlySortedData(size);
            case "REVERSED":
                return DataGenerator.reverseSortedData(size);
            default:
                throw new IllegalArgumentException("Unknown data type: " + dataType);
        }
    }
}
