package uk.ac.mmu.efficiency.benchmark;

public class BenchmarkResult {

    private final String algorithmName;
    private final String dataType;
    private final int inputSize;
    private final long executionTime;

    public BenchmarkResult(String algorithmName, String dataType, int inputSize, long executionTime) {
        this.algorithmName = algorithmName;
        this.dataType = dataType;
        this.inputSize = inputSize;
        this.executionTime = executionTime;
    }

    public String getAlgorithmName() {
        return  algorithmName;
    }

    public String getDataType() {
        return dataType;
    }

    public int getInputSize() {
        return inputSize;
    }

    public long getExecutionTime() {
        return executionTime;
    }
}