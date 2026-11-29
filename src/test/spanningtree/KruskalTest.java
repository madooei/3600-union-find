package spanningtree;

import graph.AdjacencyListGraph;
import graph.Graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The scenarios for Kruskal's algorithm with a disjoint set as the cycle test. */
public class KruskalTest {

  @Test
  public void treeOfALoneVertexHasThatVertex() {
    Graph<Integer> tree = Kruskal.minimumSpanningTree(vertices(1));
    assertTrue(tree.containsVertex(0));
  }

  @Test
  public void treeOfALoneVertexHasNoEdges() {
    Graph<Integer> tree = Kruskal.minimumSpanningTree(vertices(1));
    assertEquals(0, tree.numEdges());
  }

  @Test
  public void treeOfTwoVerticesHasTheirEdge() {
    Graph<Integer> graph = vertices(2);
    addUndirected(graph, 0, 1, 4);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertTrue(tree.containsEdge(0, 1));
  }

  @Test
  public void treeStoresEachEdgeInBothDirections() {
    Graph<Integer> graph = vertices(2);
    addUndirected(graph, 0, 1, 4);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertTrue(tree.containsEdge(1, 0));
  }

  @Test
  public void treeEdgeKeepsItsWeight() {
    Graph<Integer> graph = vertices(2);
    addUndirected(graph, 0, 1, 4);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertEquals(4.0, tree.weight(0, 1));
  }

  @Test
  public void treeOfATriangleDropsTheCostliestEdge() {
    // The edges cost 1, 2, and 3. The tree keeps 1 and 2.
    Graph<Integer> graph = vertices(3);
    addUndirected(graph, 0, 1, 1);
    addUndirected(graph, 1, 2, 2);
    addUndirected(graph, 0, 2, 3);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertFalse(tree.containsEdge(0, 2));
  }

  @Test
  public void treeOfAGraphThatIsATreeHasEveryEdge() {
    // The line 0 - 1 - 2 - 3 has no cycle, so every edge stays.
    Graph<Integer> graph = vertices(4);
    addUndirected(graph, 0, 1, 5);
    addUndirected(graph, 1, 2, 8);
    addUndirected(graph, 2, 3, 2);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertEquals(15.0, totalWeight(tree));
  }

  @Test
  public void treeHasEveryVertex() {
    Graph<Integer> tree = Kruskal.minimumSpanningTree(exampleGraph());
    assertEquals(6, tree.numVertices());
  }

  @Test
  public void treeHasOneFewerEdgeThanVertices() {
    // Five undirected edges, stored as ten directed edges.
    Graph<Integer> tree = Kruskal.minimumSpanningTree(exampleGraph());
    assertEquals(10, tree.numEdges());
  }

  @Test
  public void treeOfTheExampleCosts54() {
    // The tree is 0-2, 2-3, 1-3, 4-5, and 1-4: 6 + 16 + 9 + 11 + 12.
    Graph<Integer> tree = Kruskal.minimumSpanningTree(exampleGraph());
    assertEquals(54.0, totalWeight(tree));
  }

  @Test
  public void treeTakesTheCheaperOfTwoWaysToAttachAVertex() {
    // 1 can attach through 0-1 at 50 or through 1-3 at 9.
    Graph<Integer> tree = Kruskal.minimumSpanningTree(exampleGraph());
    assertFalse(tree.containsEdge(0, 1));
  }

  @Test
  public void treeSkipsTheEdgeThatCreatesACycle() {
    // 3-5 would create the cycle 3, 1, 4, 5, 3.
    Graph<Integer> tree = Kruskal.minimumSpanningTree(exampleGraph());
    assertFalse(tree.containsEdge(3, 5));
  }

  @Test
  public void treeSkipsACheapEdgeThatCreatesACycle() {
    // The triangle 0 - 1 - 2 has edges at 1, 2, and 3, and 2-3 costs 10.
    // The edge 0-2 at 3 creates a cycle, and it comes before 2-3.
    Graph<Integer> graph = vertices(4);
    addUndirected(graph, 0, 1, 1);
    addUndirected(graph, 1, 2, 2);
    addUndirected(graph, 0, 2, 3);
    addUndirected(graph, 2, 3, 10);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertTrue(tree.containsEdge(2, 3));
  }

  @Test
  public void treeIsNotTheShortestPathTree() {
    // The cheapest path from 0 to 5 uses 3-5, but the tree attaches 5 with 4-5.
    Graph<Integer> tree = Kruskal.minimumSpanningTree(exampleGraph());
    assertTrue(tree.containsEdge(4, 5));
  }

  @Test
  public void treeCanUseZeroWeightEdges() {
    // The edges 0-1 and 1-2 cost 0, and the edge 0-2 costs 5.
    Graph<Integer> graph = vertices(3);
    addUndirected(graph, 0, 1, 0);
    addUndirected(graph, 1, 2, 0);
    addUndirected(graph, 0, 2, 5);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertEquals(0.0, totalWeight(tree));
  }

  @Test
  public void treeKeepsALargeWeight() {
    Graph<Integer> graph = vertices(2);
    addUndirected(graph, 0, 1, 1000000);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertTrue(tree.containsEdge(0, 1));
  }

  @Test
  public void treeOfEqualWeightsHasOneFewerEdgeThanVertices() {
    // A square 0 - 1 - 2 - 3 - 0 with every edge at 1. Any three edges will do.
    Graph<Integer> graph = vertices(4);
    addUndirected(graph, 0, 1, 1);
    addUndirected(graph, 1, 2, 1);
    addUndirected(graph, 2, 3, 1);
    addUndirected(graph, 3, 0, 1);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertEquals(3.0, totalWeight(tree));
  }

  @Test
  public void treeOfALargerGraphHasTheSmallestTotal() {
    // A grid of six vertices:
    //   0 - 1 - 2
    //   |   |   |
    //   3 - 4 - 5
    // The tree is 0-1, 1-4, 3-4, 4-5, and 2-5: 1 + 2 + 3 + 4 + 5.
    Graph<Integer> graph = vertices(6);
    addUndirected(graph, 0, 1, 1);
    addUndirected(graph, 1, 2, 8);
    addUndirected(graph, 0, 3, 7);
    addUndirected(graph, 1, 4, 2);
    addUndirected(graph, 2, 5, 5);
    addUndirected(graph, 3, 4, 3);
    addUndirected(graph, 4, 5, 4);
    Graph<Integer> tree = Kruskal.minimumSpanningTree(graph);
    assertEquals(15.0, totalWeight(tree));
  }

  @Test
  public void treeDoesNotChangeTheGraph() {
    // The example graph has 7 undirected edges, stored as 14 directed edges.
    Graph<Integer> graph = exampleGraph();
    Kruskal.minimumSpanningTree(graph);
    assertEquals(14, graph.numEdges());
  }

  @Test
  public void treeCollectsEachUndirectedEdgeOnce() {
    // The example graph has 7 undirected edges, stored as 14 directed edges.
    // Each undirected edge is collected from one end only.
    CountingGraph graph = new CountingGraph();
    addExampleEdges(graph);
    Kruskal.minimumSpanningTree(graph);
    assertEquals(7, graph.weightCalls);
  }

  // Returns the total weight of the undirected edges of tree. Each one is
  // stored in both directions, so the sum of the directed edges is halved.
  private double totalWeight(Graph<Integer> tree) {
    double sum = 0.0;
    for (Integer vertex : tree.vertices()) {
      for (Integer neighbor : tree.neighbors(vertex)) {
        sum += tree.weight(vertex, neighbor);
      }
    }
    return sum / 2;
  }

  // The chapter's example: six vertices, 0 through 5, with weighted undirected edges.
  private Graph<Integer> exampleGraph() {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    addExampleEdges(graph);
    return graph;
  }

  // Adds the vertices and edges of the chapter's example to an empty graph.
  private void addExampleEdges(Graph<Integer> graph) {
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
  }

  // A graph with the vertices 0 through count - 1 and no edges.
  private Graph<Integer> vertices(int count) {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    for (int vertex = 0; vertex < count; vertex++) {
      graph.addVertex(vertex);
    }
    return graph;
  }

  private void addUndirected(Graph<Integer> graph, int first, int second, double weight) {
    graph.addEdge(first, second, weight);
    graph.addEdge(second, first, weight);
  }

  // An adjacency-list graph that counts its calls to weight.
  private static class CountingGraph extends AdjacencyListGraph<Integer> {
    private int weightCalls;

    @Override
    public double weight(Integer from, Integer to) {
      weightCalls++;
      return super.weight(from, to);
    }
  }
}
