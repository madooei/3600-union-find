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
    sets.union(1, 3);
    sets.union(4, 5);
    sets.union(1, 4);

    // Expect true: 3 and 5 are both in {1, 3, 4, 5}, so Kruskal skips 3 - 5.
    System.out.println("connected(3, 5): " + sets.connected(3, 5));

    // Expect false: 2 is in {0, 2}, so Kruskal takes 2 - 3.
    System.out.println("connected(2, 3): " + sets.connected(2, 3));

    // Expect true: after union(2, 3), every vertex is in one set.
    sets.union(2, 3);
    System.out.println("connected(0, 5): " + sets.connected(0, 5));

    // Expect 1 for every vertex: 1 is the root of the larger tree.
    for (int vertex = 0; vertex <= 5; vertex++) {
      System.out.println("find(" + vertex + "): " + sets.find(vertex));
    }
  }
}
