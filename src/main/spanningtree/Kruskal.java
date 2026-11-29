package spanningtree;

import disjointset.DisjointSet;
import disjointset.ForestDisjointSet;
import graph.AdjacencyListGraph;
import graph.Graph;
import priorityqueue.ArrayHeap;
import priorityqueue.PriorityQueue;
import set.HashSet;
import set.Set;

/** Kruskal's algorithm, with a disjoint set as the cycle test. */
public final class Kruskal {

  private Kruskal() {
    // This class should not be instantiated!
  }

  // Returns a minimum spanning tree of graph as a new graph, with every vertex
  // and each tree edge stored in both directions.
  // Assumes graph is not null, not empty, undirected, weighted, and connected.
  public static <V> Graph<V> minimumSpanningTree(Graph<V> graph) {
    PriorityQueue<Edge<V>> edges = new ArrayHeap<>();
    Set<V> collected = new HashSet<>();
    for (V vertex : graph.vertices()) {
      for (V neighbor : graph.neighbors(vertex)) {
        if (!collected.contains(neighbor)) {
          edges.add(new Edge<>(vertex, neighbor, graph.weight(vertex, neighbor)));
        }
      }
      collected.add(vertex);
    }

    Graph<V> tree = new AdjacencyListGraph<>();
    DisjointSet<V> components = new ForestDisjointSet<>();
    for (V vertex : graph.vertices()) {
      tree.addVertex(vertex);
      components.add(vertex);
    }

    int taken = 0;
    while (taken < graph.numVertices() - 1) {
      Edge<V> edge = edges.peek();
      edges.remove();
      if (components.connected(edge.from, edge.to)) {
        continue;
      }
      tree.addEdge(edge.from, edge.to, edge.weight);
      tree.addEdge(edge.to, edge.from, edge.weight);
      components.union(edge.from, edge.to);
      taken++;
    }
    return tree;
  }
}
