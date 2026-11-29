package disjointset;

import map.HashMap;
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
    parent = new HashMap<>();  // the disjoint set starts empty
    size = new HashMap<>();
  }

  @Override
  public boolean add(T x) {
    if (x == null) {
      throw new IllegalArgumentException();
    }
    if (parent.containsKey(x)) {
      return false;  // already present
    }
    parent.put(x, x);  // a set by itself: x is its own root
    size.put(x, 1);
    return true;
  }

  @Override
  public T find(T x) {
    checkPresent(x);
    T root = x;
    while (!parent.get(root).equals(root)) {
      root = parent.get(root);
    }
    // path compression: point every element on the path straight at the root
    T current = x;
    while (!current.equals(root)) {
      T next = parent.get(current);  // save the old parent before changing it
      parent.put(current, root);
      current = next;
    }
    return root;
  }

  @Override
  public void union(T x, T y) {
    T rootX = find(x);
    T rootY = find(y);
    if (rootX.equals(rootY)) {
      return;  // already in the same set
    }
    // union by size: rootY becomes the root of the smaller tree
    if (size.get(rootX) < size.get(rootY)) {
      T temp = rootX;
      rootX = rootY;
      rootY = temp;
    }
    parent.put(rootY, rootX);
    size.put(rootX, size.get(rootX) + size.get(rootY));
    size.remove(rootY);  // rootY is not a root anymore
  }

  @Override
  public boolean connected(T x, T y) {
    return find(x).equals(find(y));
  }

  // Throws IllegalArgumentException if x is null or not present.
  private void checkPresent(T x) {
    if (x == null || !parent.containsKey(x)) {
      throw new IllegalArgumentException();
    }
  }
}
