import java.util.*;

public class Graph {

    private Map<Integer, List<Edge>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    public void addVertex(Vertex v) {
        adjList.putIfAbsent(v.getId(), new ArrayList<>());
    }

    public void addEdge(int from, int to, int weight) {

        Vertex source = new Vertex(from);
        Vertex destination = new Vertex(to);

        Edge edge = new Edge(source, destination, weight);

        adjList.get(from).add(edge);
    }

    public void printGraph() {

        for (int vertex : adjList.keySet()) {

            System.out.print(vertex + " -> ");

            for (Edge edge : adjList.get(vertex)) {
                System.out.print(
                        edge.getDestination().getId()
                                + "(" + edge.getWeight() + ") "
                );
            }

            System.out.println();
        }
    }

    public void bfs(int start) {

        Set<Integer> visited = new HashSet<>();

        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);

        queue.add(start);

        while (!queue.isEmpty()) {

            int current = queue.poll();

            System.out.print(current + " ");

            for (Edge edge : adjList.get(current)) {

                int neighbor = edge.getDestination().getId();

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);

                    queue.add(neighbor);
                }
            }
        }
    }

    public void dfs(int start) {

        Set<Integer> visited = new HashSet<>();

        dfsHelper(start, visited);
    }

    private void dfsHelper(int current, Set<Integer> visited) {

        visited.add(current);

        System.out.print(current + " ");

        for (Edge edge : adjList.get(current)) {

            int neighbor = edge.getDestination().getId();

            if (!visited.contains(neighbor)) {

                dfsHelper(neighbor, visited);
            }
        }
    }

    public void dijkstra(int start) {

        int size = adjList.size();

        int[] distances = new int[size];

        boolean[] visited = new boolean[size];

        Arrays.fill(distances, Integer.MAX_VALUE);

        distances[start] = 0;

        for (int i = 0; i < size - 1; i++) {

            int current = -1;

            int minDistance = Integer.MAX_VALUE;

            for (int j = 0; j < size; j++) {

                if (!visited[j] && distances[j] < minDistance) {

                    minDistance = distances[j];

                    current = j;
                }
            }

            if (current == -1) {
                break;
            }

            visited[current] = true;

            for (Edge edge : adjList.get(current)) {

                int neighbor = edge.getDestination().getId();

                int weight = edge.getWeight();

                if (!visited[neighbor]
                        && distances[current] != Integer.MAX_VALUE
                        && distances[current] + weight < distances[neighbor]) {

                    distances[neighbor] =
                            distances[current] + weight;
                }
            }
        }

        System.out.println("\nShortest distances from vertex " + start);

        for (int i = 0; i < size; i++) {

            if (distances[i] == Integer.MAX_VALUE) {

                System.out.println(start + " -> " + i + " = unreachable");

            } else {

                System.out.println(start + " -> " + i + " = " + distances[i]);
            }
        }
    }
}