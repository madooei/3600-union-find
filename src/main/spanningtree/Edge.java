package spanningtree;

/** An undirected edge of a weighted graph, ordered by its weight. */
public class Edge<V> implements Comparable<Edge<V>> {
  V from;
  V to;
  double weight;

  Edge(V from, V to, double weight) {
    this.from = from;
    this.to = to;
    this.weight = weight;
  }

  @Override
  public int compareTo(Edge<V> other) {
    return Double.compare(this.weight, other.weight);
  }
}
