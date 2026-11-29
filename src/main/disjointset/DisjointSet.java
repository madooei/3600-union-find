package disjointset;

/**
 * A collection of elements of type T, split into disjoint sets. Each set has
 * one of its elements as its representative. A new element starts in a set by
 * itself. Sets can be merged, and they are never split apart.
 *
 * @param <T> the type of the elements.
 */
public interface DisjointSet<T> {

  /**
   * Adds an element, in a set by itself.
   *
   * @param x the element to add.
   * @return true if x was added, false if it was already present.
   * @throws IllegalArgumentException if x is null.
   */
  boolean add(T x);

  /**
   * Returns the representative of the set that contains x. Every element of a
   * set has the same representative. Which element it is is not specified,
   * and it can change when sets are merged.
   *
   * @param x the element to look up.
   * @return the representative of the set that contains x.
   * @throws IllegalArgumentException if x is null or not present.
   */
  T find(T x);

  /**
   * Merges the set that contains x with the set that contains y. If x and y
   * are already in the same set, nothing changes.
   *
   * @param x an element of the first set.
   * @param y an element of the second set.
   * @throws IllegalArgumentException if x or y is null or not present.
   */
  void union(T x, T y);

  /**
   * Returns true if x and y are in the same set.
   *
   * @param x the first element.
   * @param y the second element.
   * @return true if x and y are in the same set, false otherwise.
   * @throws IllegalArgumentException if x or y is null or not present.
   */
  boolean connected(T x, T y);
}
