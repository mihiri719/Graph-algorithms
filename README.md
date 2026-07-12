# 📊 Directed Graph Cycle Detection

> A Java implementation of directed graph cycle detection using the sink elimination algorithm, with DFS-based cycle reconstruction and performance benchmarking across graph sizes.

## 📖 Project Description

This project implements a directed graph data structure and determines whether it contains a cycle. It uses the **sink elimination algorithm** — repeatedly removing vertices with zero out-degree (sinks) — to test for acyclicity. If a cycle exists, a second pass using **DFS with recursion-stack tracking** locates and reconstructs the actual cycle path.

The project was developed for the *5SENG003W Algorithms* module, and includes a benchmark suite of both acyclic and cyclic graph files ranging from small (160 vertices) to large (10,240+ vertices) for performance testing.

## ✨ Features

- 🔗 Directed graph implementation using adjacency lists (incoming + outgoing edges)
- 🕳️ Sink elimination algorithm to detect if a graph is acyclic
- 🔍 DFS-based cycle detection and full cycle path reconstruction
- 📂 Custom file parser supporting graph files with or without a vertex-count header
- 📈 Benchmark datasets for both acyclic and cyclic graphs at multiple scales

## 🛠️ Tech Stack

![Java](https://img.shields.io/badge/-Java-007396?style=flat&logo=java&logoColor=white)

- Core Java (adjacency list graph representation)
- File I/O (`BufferedReader`) for graph parsing
- Recursive DFS for cycle detection

## 🏗️ Project Structure
Graph-algorithms
├── src/
│   ├── Main.java              # Program entry point
│   ├── DirectedGraph.java      # Graph data structure (adjacency lists, vertex tracking)
│   ├── GraphAlgorithms.java     # Sink elimination + DFS cycle detection
│   └── GraphParser.java          # Reads graph files into a DirectedGraph
└── benchmarks/
├── acyclic/                # Test graphs with no cycles (various sizes)
└── cyclic/                 # Test graphs containing cycles (various sizes)

## 🧠 How It Works

1. **Sink Elimination** — A "sink" is a vertex with zero outgoing edges. The algorithm repeatedly finds and removes sinks. If all vertices can be removed this way, the graph is acyclic. If at some point no sink exists but vertices remain, a cycle must exist.
2. **Cycle Detection** — When a cycle is confirmed, a DFS traversal tracks the recursion stack. Revisiting a vertex still on the stack means a cycle was found, and the path is reconstructed using parent pointers.

## 🚀 How to Run

```bash
# clone the repo
git clone https://github.com/mihiri719/Graph-algorithms.git
cd Graph-algorithms/src

# compile
javac *.java

# run with a benchmark file
java Main ../benchmarks/acyclic/a_160_0.txt
java Main ../benchmarks/cyclic/c_160_0.txt
```

## 📊 Benchmarks

The `benchmarks/` folder contains graph files named by size and sample index (e.g. `a_1280_2.txt` = acyclic graph, 1280 vertices, sample #2). Sizes range from 160 up to 10,240+ vertices, useful for testing performance and scalability of the sink elimination algorithm.

## 👤 Author

**T.N. Mihiri Pabasara**
Student ID: w2119715
Course: 5SENG003W Algorithms
