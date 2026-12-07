package disjointset;

import java.lang.reflect.Field;
import map.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/** Runs the DisjointSet contract suite against ForestDisjointSet. */
public class ForestDisjointSetTest extends DisjointSetTest {

  @Override
  protected DisjointSet<Integer> createDisjointSet() {
    return new ForestDisjointSet<>();
  }

  @Test
  public void newElementIsItsOwnParent() {
    ForestDisjointSet<Integer> forest = forestOf(1);
    assertEquals(0, parentOf(forest, 0));
  }

  @Test
  public void newElementHasSizeOne() {
    ForestDisjointSet<Integer> forest = forestOf(1);
    assertEquals(1, sizeOf(forest, 0));
  }

  @Test
  public void unionOfTreesOfTheSameSizePutsTheSecondRootUnderTheFirst() {
    ForestDisjointSet<Integer> forest = forestOf(2);
    forest.union(0, 1);
    assertEquals(0, parentOf(forest, 1));
  }

  @Test
  public void unionAddsTheSizes() {
    ForestDisjointSet<Integer> forest = forestOf(2);
    forest.union(0, 1);
    assertEquals(2, sizeOf(forest, 0));
  }

  @Test
  public void unionRemovesTheSizeOfTheRootThatGoesUnder() {
    ForestDisjointSet<Integer> forest = forestOf(2);
    forest.union(0, 1);
    assertFalse(sizes(forest).containsKey(1));
  }

  @Test
  public void unionPutsTheSmallerTreeUnderTheLargerOne() {
    // The tree of 0 has two elements, and the tree of 2 has one. So 2 goes
    // under 0, even though 2 is the first argument.
    ForestDisjointSet<Integer> forest = forestOf(3);
    forest.union(0, 1);
    forest.union(2, 0);
    assertEquals(0, parentOf(forest, 2));
  }

  @Test
  public void unionOfTheLargerTreeFirstPutsTheSmallerTreeUnderIt() {
    ForestDisjointSet<Integer> forest = forestOf(3);
    forest.union(0, 1);
    forest.union(0, 2);
    assertEquals(0, parentOf(forest, 2));
  }

  @Test
  public void unionOfTheSmallerTreeFirstAddsTheSizesAtTheLargerRoot() {
    ForestDisjointSet<Integer> forest = forestOf(3);
    forest.union(0, 1);
    forest.union(2, 0);
    assertEquals(3, sizeOf(forest, 0));
  }

  @Test
  public void unionOfElementsAlreadyTogetherKeepsTheSize() {
    ForestDisjointSet<Integer> forest = forestOf(2);
    forest.union(0, 1);
    forest.union(1, 0);
    assertEquals(2, sizeOf(forest, 0));
  }

  @Test
  public void kruskalUnionsPutTheSmallerTreeUnderTheLargerOne() {
    // Before union(1, 3), the tree of 1 has one element and the tree of 0
    // has three. So 1 goes under 0.
    ForestDisjointSet<Integer> forest = forestOf(6);
    forest.union(0, 2);
    forest.union(2, 3);
    forest.union(1, 3);
    forest.union(4, 5);
    forest.union(1, 4);
    assertEquals(0, parentOf(forest, 1));
  }

  @Test
  public void chainOfUnionsKeepsEveryElementOneStepFromTheRoot() {
    // union(1, 0), union(2, 1), ... makes a chain without union by size.
    ForestDisjointSet<Integer> forest = forestOf(8);
    for (int x = 1; x < 8; x++) {
      forest.union(x, x - 1);
    }
    assertEquals(1, height(forest, 8));
  }

  @Test
  public void findPointsEveryElementOnThePathAtTheRoot() {
    // {0, 1} and {2, 3} merge with 2 under 0, so 3 is two steps from 0.
    ForestDisjointSet<Integer> forest = forestOf(4);
    forest.union(0, 1);
    forest.union(2, 3);
    forest.union(0, 2);
    forest.find(3);
    assertEquals(0, parentOf(forest, 3));
  }

  @Test
  public void findKeepsTheParentOfAnElementNextToTheRoot() {
    ForestDisjointSet<Integer> forest = forestOf(4);
    forest.union(0, 1);
    forest.union(2, 3);
    forest.union(0, 2);
    forest.find(3);
    assertEquals(0, parentOf(forest, 2));
  }

  @Test
  public void findOnALongPathPointsTheStartAtTheRoot() {
    // Unions of equal trees, two at a time, make a tree of height 3, with 7
    // at the bottom: 7 -> 6 -> 4 -> 0.
    ForestDisjointSet<Integer> forest = forestOf(8);
    for (int x = 0; x < 8; x += 2) {
      forest.union(x, x + 1);
    }
    forest.union(4, 6);
    forest.union(0, 2);
    forest.union(0, 4);
    forest.find(7);
    assertEquals(0, parentOf(forest, 7));
  }

  @Test
  public void findOnALongPathPointsTheMiddleAtTheRoot() {
    ForestDisjointSet<Integer> forest = forestOf(8);
    for (int x = 0; x < 8; x += 2) {
      forest.union(x, x + 1);
    }
    forest.union(4, 6);
    forest.union(0, 2);
    forest.union(0, 4);
    forest.find(7);
    assertEquals(0, parentOf(forest, 6));
  }

  @Test
  public void findKeepsTheSizes() {
    ForestDisjointSet<Integer> forest = forestOf(4);
    forest.union(0, 1);
    forest.union(2, 3);
    forest.union(0, 2);
    forest.find(3);
    assertEquals(4, sizeOf(forest, 0));
  }

  // A forest with the elements 0 through count - 1, each in a set by itself.
  private ForestDisjointSet<Integer> forestOf(int count) {
    ForestDisjointSet<Integer> forest = new ForestDisjointSet<>();
    for (int x = 0; x < count; x++) {
      forest.add(x);
    }
    return forest;
  }

  // The largest number of parent links from an element to its root, among
  // the elements 0 through count - 1. Reads the parent map, so it does not
  // compress any path.
  private int height(ForestDisjointSet<Integer> forest, int count) {
    int height = 0;
    for (int x = 0; x < count; x++) {
      int depth = 0;
      Integer current = x;
      while (!parentOf(forest, current).equals(current)) {
        current = parentOf(forest, current);
        depth++;
      }
      if (depth > height) {
        height = depth;
      }
    }
    return height;
  }

  private Integer parentOf(ForestDisjointSet<Integer> forest, Integer x) {
    return parents(forest).get(x);
  }

  private int sizeOf(ForestDisjointSet<Integer> forest, Integer root) {
    return sizes(forest).get(root);
  }

  @SuppressWarnings("unchecked")
  private Map<Integer, Integer> parents(ForestDisjointSet<Integer> forest) {
    return (Map<Integer, Integer>) readField(forest, "parent");
  }

  @SuppressWarnings("unchecked")
  private Map<Integer, Integer> sizes(ForestDisjointSet<Integer> forest) {
    return (Map<Integer, Integer>) readField(forest, "size");
  }

  // Reads a private field of an object by reflection.
  private static Object readField(Object object, String name) {
    try {
      Field field = object.getClass().getDeclaredField(name);
      field.setAccessible(true);
      return field.get(object);
    } catch (ReflectiveOperationException e) {
      throw new RuntimeException(e);
    }
  }
}
