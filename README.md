overview: |
This project implements three key graph algorithms within the context of "Smart City / Smart Campus Scheduling":
- Strongly Connected Components (SCC) — using Tarjan's Algorithm
- Topological Sort — using Kahn's Algorithm
- Shortest and Longest Paths in DAGs — using edge weights

The program automatically generates datasets, processes them, and records metrics and timing results for analysis.

structure: |
```
Assignment4_GraphAlgorithms/
│
├── pom.xml
├── .gitignore
├── README.md
├── Assignment4_Report.docx
│
├── data/               # Auto-generated graph datasets (JSON)
├── results/            # Benchmark results (CSV)
│
└── src/
    └── main/java/graph/
        ├── scc/        # Tarjan SCC
        ├── topo/       # Kahn Topological Sort
        ├── dagsp/      # DAG Shortest/Longest Paths
        ├── io/         # JSON/CSV input-output
        └── util/       # Timer and graph generator

```
implementation_details:
scc: |
Tarjan’s Algorithm is used for detecting strongly connected components in directed graphs.
It runs in O(V+E) time using depth-first search and low-link tracking.
Output: number of SCCs and condensed DAG.
topo: |
Kahn’s Algorithm performs topological ordering of the condensation DAG.
It uses queue-based zero indegree processing and runs in O(V+E) time.
Output: valid topological order of components.
dagsp: |
DAG shortest and longest paths are computed using dynamic programming along topological order.
Shortest path: single-source minimal distance.
Longest path: critical path length.
Model used: edge weights.

dataset_generation: |
When executed, the program checks the /data directory.
If it is empty, it generates 9 datasets:
- 3 Small (6–10 nodes)
- 3 Medium (10–20 nodes)
- 3 Large (20–50 nodes)
Each dataset includes both cyclic and acyclic graphs of varying densities.

installation: |
Prerequisites:
- Java Development Kit (JDK) 23
- Apache Maven 3.9 or higher
- IntelliJ IDEA or any Maven-compatible IDE

Setup steps:
1. Clone the project repository from GitHub.
2. Open the project in IntelliJ IDEA.
3. Choose "Import Project from pom.xml" and let Maven download dependencies.
4. Verify the following folders exist:
- /data (for JSON datasets)
- /results (for benchmark CSV)
5. Build the project (Build → Rebuild Project).

running_instructions: |
To run the project manually:
mvn clean install
java -cp target/classes graph.Main

Execution flow:
- If /data is empty, new datasets will be generated automatically.
- Each dataset is processed by Tarjan, Kahn, and DAG shortest/longest path algorithms.
- Results are stored in /results/benchmark_results.csv.

outputs: |
After running, the following files and directories will be available:
- /data/ — generated graph datasets (JSON)
- /results/benchmark_results.csv — performance results
- Assignment4_Report.docx — detailed written analysis

results_summary: |
The output CSV (benchmark_results.csv) contains:
- Dataset — dataset name
- SCC_Count — number of strongly connected components
- Topo_Valid — validity of topological sort (true/false)
- Shortest_Source_1 — shortest distance from source node
- Longest_Path_Length — critical path length
- Time_ns — execution time in nanoseconds

Example (from real execution):
Dataset,SCC_Count,Topo_Valid,Shortest_Source_1,Longest_Path_Length,Time_ns
graph_large_1,49,true,-1,88,6617000
graph_large_2,1,true,0,0,86500
graph_medium_3,14,true,-1,67,72400
graph_small_3,7,true,-1,30,77200

analysis: |
Observations:
- SCC_Count varies from 1 (acyclic DAGs) to 49 (dense cyclic graphs).
- All condensation DAGs produced valid topological sorts (Topo_Valid = true).
- Shortest_Source_1 = -1 indicates unreachable nodes in sparse DAGs.
- Longest_Path_Length grows with graph density, representing the critical path.
- Execution time increases proportionally with the number of nodes and edges.

Performance:
- Tarjan and Kahn both run in O(V+E) and scale linearly.
- Bottlenecks appear in dense graphs with high SCC counts due to DFS stack depth and edge relaxations.
- Time results ranged from 24,000 ns for small DAGs to 6.6 million ns for large dense graphs.

conclusions: |
- Tarjan’s algorithm efficiently detects SCCs in cyclic graphs and produces accurate condensation DAGs.
- Kahn’s algorithm ensures valid topological orders suitable for scheduling.
- Edge weight modeling is appropriate for smart-city tasks where transition costs dominate task durations.
- For large-scale graphs, parallel implementations and dataset size tracking are recommended.
- Future enhancements may include node-duration models for project scheduling and task-based optimization.
