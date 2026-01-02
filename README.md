Algorithmic Efficiency Benchmark
Project Overview

This project implements a benchmarking framework to investigate the relationship between algorithmic efficiency, data characteristics, and runtime performance. The artefact was developed to support an academic investigation into energy-aware software design, using execution time as a proxy for relative energy consumption.

The focus of the project is not on producing an optimised application, but on experimentally comparing algorithms under controlled conditions in order to observe how theoretical complexity translates into real-world performance.

Aim

The primary aim of this artefact is to evaluate how different sorting algorithms behave when applied to datasets with varying structural properties. In particular, the project seeks to explore:

How algorithmic efficiency influences execution time

How input data structure affects algorithm performance

Why algorithms with poorer theoretical complexity can outperform others under certain conditions

The implications of performance variation for energy-aware software development

Algorithms Implemented

The following sorting algorithms were implemented for comparison:

Bubble Sort – a simple comparison-based algorithm with quadratic time complexity

Insertion Sort – an algorithm that performs well on partially sorted data

Merge Sort – a divide-and-conquer algorithm with logarithmic depth and consistent performance

Each algorithm conforms to a shared interface to ensure fair and consistent benchmarking.

Data Profiles

To assess the impact of data characteristics, each algorithm is tested against multiple input data profiles:

Random – unsorted data with no inherent structure

Sorted – data already in ascending order

Nearly Sorted – data with minor disorder introduced

Reverse Sorted – data ordered in descending sequence

All algorithms are evaluated using identical input sizes and datasets to maintain experimental fairness.

Benchmarking Approach

The benchmarking process measures execution time in nanoseconds for each algorithm across a range of input sizes. Execution time is used as a proxy metric for computational work, which is commonly associated with energy consumption in software systems.

The framework ensures:

identical datasets per algorithm run

repeated execution to observe consistency

separation of concerns between algorithms, data generation, and benchmarking logic

Project Structure

The project follows a modular structure to reflect industry-standard Java design principles:

algorithms – sorting algorithm implementations

benchmark – benchmarking logic and result handling

util – data generation and timing utilities

App – entry point for running experiments

This structure supports clarity, extensibility, and reproducibility.

How to Run

The project is built using Java 24 and Maven.

To run the benchmark:

Open the project in IntelliJ IDEA

Ensure Java 24 is configured as the project SDK

Run the App class

Results will be printed to the console for each algorithm, data type, and input size.

Context

This artefact forms part of an academic submission investigating the relationship between algorithmic efficiency and energy consumption in software systems. The results produced by this program are analysed and reflected upon in an accompanying research and reflective write-up.
