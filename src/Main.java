public class Main {

    public static void main(String[] args) {

        Graph g = new Graph();

        for (int i = 0; i < 10; i++) {
            g.addVertex(new Vertex(i));
        }

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);

        g.printGraph();

        Experiment exp = new Experiment();

        exp.runTraversals(g);
    }
}