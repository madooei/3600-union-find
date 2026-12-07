package demo;

import disjointset.DisjointSet;
import disjointset.ForestDisjointSet;

/** A demo of ForestDisjointSet on the unions Kruskal's algorithm makes on its example graph. */
public final class ForestDisjointSetDemo {

  private ForestDisjointSetDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    DisjointSet<Integer> sets = new ForestDisjointSet<>();
    for (int vertex = 0; vertex <= 5; vertex++) {
      sets.add(vertex);
    }

    // The unions for the first four edges Kruskal's algorithm takes.
    sets.union(0, 2);
    sets.union(2, 3);
    sets.union(1, 3);
    sets.union(4, 5);

    // Expect true: 0 and 1 are both in {0, 1, 2, 3}, so Kruskal skips 0 - 1.
    System.out.println("connected(0, 1): " + sets.connected(0, 1));

    // Expect false: 4 is in {4, 5}, so Kruskal takes 1 - 4.
    System.out.println("connected(1, 4): " + sets.connected(1, 4));

    // Expect true: after union(1, 4), every vertex is in one set.
    sets.union(1, 4);
    System.out.println("connected(0, 5): " + sets.connected(0, 5));

    // Expect 0 for every vertex: 0 is the root of the larger tree.
    for (int vertex = 0; vertex <= 5; vertex++) {
      System.out.println("find(" + vertex + "): " + sets.find(vertex));
    }
  }
}
