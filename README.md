# Disjoint Sets and Union-Find

The code for the chapter on disjoint sets and union-find: the `DisjointSet` ADT, `ForestDisjointSet`, which keeps each set as a tree of parent links with union by size and path compression, and Kruskal's algorithm with a disjoint set as the cycle test.

## Prerequisites

- JDK 17+ (JUnit 6 requires it).
- The JUnit jar is already vendored in `lib/`; there is nothing to download.

## Repository layout

```plaintext
code/
  README.md
  .gitignore
  lib/
    junit-platform-console-standalone-6.1.0.jar
  src/
    main/
      disjointset/
        DisjointSet.java              # the DisjointSet ADT
        ForestDisjointSet.java        # parent links, union by size, and path compression
      spanningtree/
        Kruskal.java                  # minimumSpanningTree, with a disjoint set as the cycle test
        Edge.java                     # unchanged copy of the edge from the chapter on minimum spanning trees
      graph/
        Graph.java                    # unchanged copy of the Graph ADT
        AdjacencyListGraph.java       # unchanged copy of the implementation from the chapter on graphs
      priorityqueue/
        PriorityQueue.java            # unchanged copy of the course PriorityQueue ADT
        ArrayHeap.java                # unchanged copy of the heap from the chapter on binary heaps
      set/
        Set.java                      # unchanged copy of the course Set ADT
        HashSet.java                  # unchanged copy of the hash set from the chapter on separate chaining
      map/
        Map.java                      # unchanged copy of the course Map ADT
        HashMap.java                  # unchanged copy of the course hash table
      demo/
        ForestDisjointSetDemo.java
        KruskalDemo.java
    test/
      disjointset/
        DisjointSetTest.java          # the DisjointSet contract suite
        ForestDisjointSetTest.java    # runs it against ForestDisjointSet, plus its own tests
      spanningtree/
        KruskalTest.java              # the minimum spanning tree scenarios for Kruskal
      set/
        SetTest.java                  # unchanged copy of the course Set contract suite
        HashSetTest.java              # runs it against HashSet
  scripts/
    test.sh                           # compile and run the JUnit tests
    run.sh                            # compile and run one demo
```

## How to compile and run

- `scripts/test.sh` — compiles everything and runs the full JUnit suite.
- `scripts/test.sh disjointset.ForestDisjointSetTest` — compiles everything and runs only that test class.
- `scripts/run.sh demo.ForestDisjointSetDemo` — compiles everything and runs that one demo. Every class you implement has its own demo.

## Contents

- `disjointset.DisjointSet` — the ADT: `add`, `find`, `union`, and `connected`.
- `disjointset.ForestDisjointSet` — each element points to a parent in its set, and the root of each tree is the representative. `union` puts the root of the smaller tree under the root of the larger one, and `find` points every element on its path straight at the root.
- `disjointset.DisjointSetTest` — the contract suite, written against the interface. `ForestDisjointSetTest` runs it against `ForestDisjointSet` and adds tests of the parents and sizes.
- `spanningtree.Kruskal` — `minimumSpanningTree` returns a minimum spanning tree as a graph. It collects each undirected edge once into an `ArrayHeap`, takes the edges from the cheapest to the most expensive, and skips an edge when its endpoints are already `connected` in a `ForestDisjointSet`. Each edge it takes is a `union`.
- `spanningtree.KruskalTest` — the scenarios from the chapter on minimum spanning trees, run against this version of Kruskal.
- `demo.ForestDisjointSetDemo` — runs the unions Kruskal's algorithm makes on its example graph.
- `demo.KruskalDemo` — runs `Kruskal.minimumSpanningTree` on the six-vertex graph from the chapter on minimum spanning trees.
