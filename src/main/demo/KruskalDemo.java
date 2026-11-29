package demo;

import graph.AdjacencyListGraph;
import graph.Graph;
import spanningtree.Kruskal;

/** A demo of Kruskal's algorithm with a disjoint set, on the six-vertex graph from the chapter on minimum spanning trees. */
public final class KruskalDemo {

  private KruskalDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    Graph<Integer> graph = buildExampleGraph();
    System.out.println("edges: 0-1 (50), 0-2 (6), 1-3 (9), 1-4 (12), 2-3 (16), 3-5 (15), 4-5 (11)");

    // Expect the edges 0-2 (6), 1-3 (9), 1-4 (12), 2-3 (16), and 4-5 (11), for a total of 54.0.
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    System.out.println("tree:");
    double total = 0.0;
    for (int vertex = 0; vertex <= 5; vertex++) {
      for (int neighbor : tree.neighbors(vertex)) {
        if (vertex < neighbor) {
          double weight = tree.weight(vertex, neighbor);
          System.out.println("  " + vertex + "-" + neighbor + " (" + weight + ")");
          total += weight;
        }
      }
    }
    System.out.println("total: " + total);
  }

  // The chapter's example: six vertices, 0 through 5, with weighted undirected edges.
  private static Graph<Integer> buildExampleGraph() {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    for (int vertex = 0; vertex <= 5; vertex++) {
      graph.addVertex(vertex);
    }
    addUndirected(graph, 0, 1, 50);
    addUndirected(graph, 0, 2, 6);
    addUndirected(graph, 1, 3, 9);
    addUndirected(graph, 1, 4, 12);
    addUndirected(graph, 2, 3, 16);
    addUndirected(graph, 3, 5, 15);
    addUndirected(graph, 4, 5, 11);
    return graph;
  }

  // Adds an undirected edge as a directed edge in each direction, with the same weight.
  private static void addUndirected(Graph<Integer> graph, int first, int second, double weight) {
    graph.addEdge(first, second, weight);
    graph.addEdge(second, first, weight);
  }
}
