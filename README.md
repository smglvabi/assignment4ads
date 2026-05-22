# Bonus Task - Dijkstra’s Algorithm

As a bonus task, Dijkstra’s Algorithm was implemented to find the shortest path from a starting vertex to all other vertices in the graph.

The graph structure was extended to support weighted edges. The Edge class now includes a weight field, and the adjacency list stores weighted edges instead of only vertex connections.

The algorithm calculates the minimum distance from the starting vertex to every other vertex in the graph.

## Dijkstra Time Complexity

O(V^2 + E)

The implementation uses arrays and loops without a priority queue, as required in the assignment.