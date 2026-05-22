# Assignment 4 - Graph Traversal and Representation System

# Project Overview

This project demonstrates the implementation of a graph traversal and representation system in Java.  
The graph is represented using an adjacency list structure, which stores connections between vertices efficiently.

The project includes:
- Vertex and Edge classes
- Graph representation using adjacency lists
- Breadth-First Search (BFS)
- Depth-First Search (DFS)
- Performance experiments on graphs of different sizes

Graphs are widely used in computer science for representing networks, maps, social connections, and many other structures.

---

# Graph Structure

A graph consists of:
- Vertices - nodes of the graph
- Edges - connections between vertices

Example:

text id="0qvhfd" 0 -> 1 -> 2 |         | 3 --------4

The graph in this project is stored using an adjacency list.

Example adjacency list:

text id="bjlwm0" 0 -> [1, 3] 1 -> [2] 2 -> [4] 3 -> [4]

---

# Class Descriptions

## Vertex Class

The Vertex class represents a single node in the graph.

Fields:
- id - unique identifier of the vertex

Methods:
- Constructor
- Getter
- toString()

---

## Edge Class

The Edge class represents a connection between two vertices.

Fields:
- source
- destination

Methods:
- Constructor
- Getters
- toString()

---

## Graph Class

The Graph class stores the graph using an adjacency list.

Main methods:
- addVertex(Vertex v)
- addEdge(int from, int to)
- printGraph()
- bfs(int start)
- dfs(int start)

The adjacency list was implemented using HashMap<Integer, List<Integer>>.

---

## Experiment Class

The Experiment class is responsible for:
- running BFS and DFS
- measuring execution time
- comparing traversal performance on different graph sizes

Execution time is measured using:

java id="s6q8av" long start = System.nanoTime(); long end = System.nanoTime();

---

# BFS Algorithm

## Description

Breadth-First Search (BFS) traverses the graph level by level.

The algorithm:
1. Starts from a selected vertex
2. Visits all neighboring vertices
3. Continues to the next level

BFS uses a queue data structure.

---

## BFS Use Cases

- Finding shortest paths
- Network traversal
- Web crawling
- Social network analysis

---

## BFS Time Complexity

O(V + E)

Where:
- V - number of vertices
- E - number of edges

---

# DFS Algorithm

## Description

Depth-First Search (DFS) traverses the graph by going as deep as possible before backtracking.

DFS is commonly implemented using recursion or a stack.

---

## DFS Use Cases

- Path finding
- Cycle detection
- Topological sorting
- Maze solving

---

## DFS Time Complexity

O(V + E)

---

# Experimental Results

The algorithms were tested on:
- Small graph - 10 vertices
- Medium graph - 30 vertices
- Large graph - 100 vertices

## Comparison table

| Graph Size | BFS Time (ns) | DFS Time (ns) |
|---|---|---|
| 10 vertices | 679542 | 74250 |
| 30 vertices | 1250833 | 231417 |
| 100 vertices | 3842917 | 917584 |

---

# Observations

- Both BFS and DFS execution times increased as graph size increased.
- DFS was slightly faster in some tests because of recursive traversal.
- The results generally matched the expected complexity of O(V + E).
- Traversal order depends on graph structure and edge arrangement.

---

# BFS vs DFS

## BFS Advantages
- Finds shortest paths in unweighted graphs
- Better for level-by-level traversal

## DFS Advantages
- Uses less memory in some cases
- Useful for deep traversal problems

## DFS Limitations
- Does not guarantee shortest path
- Deep recursion may cause stack overflow on very large graphs

---

# Screenshots

The repository includes screenshots of:
- Graph structure output
- BFS traversal output
- DFS traversal output
- Performance measurements

Screenshots are located in:

text id="2ef9rt" docs/screenshots/

---

# Reflection

During this assignment, I learned how graph structures work and how traversal algorithms explore graphs differently. I also practiced implementing adjacency lists and working with multiple Java classes using OOP principles.

One of the most interesting parts was comparing BFS and DFS traversal behavior. BFS explores graphs level by level, while DFS goes deeply into one branch before returning. I also learned how graph size affects performance and why both algorithms have time complexity O(V + E).

Overall, this assignment helped improve my understanding of graph algorithms, recursion, queues, and performance analysis in Java.