package disjointset;

import map.Map;

/**
 * Forest implementation of the DisjointSet ADT. Each set is a tree of parent
 * links whose root is the set's representative, merged by size and shortened
 * by path compression.
 *
 * @param <T> the type of the elements.
 */
public class ForestDisjointSet<T> implements DisjointSet<T> {

  private Map<T, T> parent;      // element -> its parent; a root is its own parent
  private Map<T, Integer> size;  // root -> how many elements its tree holds

  public ForestDisjointSet() {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  @Override
  public boolean add(T x) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  @Override
  public T find(T x) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  @Override
  public void union(T x, T y) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  // Puts the root smaller under the root larger. The tree of larger has at
  // least as many elements as the tree of smaller.
  private void putUnder(T smaller, T larger) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  @Override
  public boolean connected(T x, T y) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  // Throws IllegalArgumentException if x is null or not present.
  private void checkPresent(T x) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }
}
