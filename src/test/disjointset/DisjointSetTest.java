package disjointset;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * The contract test suite for the DisjointSet ADT, written against the
 * DisjointSet interface alone. A concrete subclass supplies
 * createDisjointSet() to pick the implementation.
 */
public abstract class DisjointSetTest {

  protected DisjointSet<Integer> sets;

  protected abstract DisjointSet<Integer> createDisjointSet();

  @BeforeEach
  public void setup() {
    sets = createDisjointSet();
  }

  @Test
  public void findOnEmptyDisjointSetThrows() {
    try {
      sets.find(0);
      fail("expected IllegalArgumentException when the element is not present");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void connectedOnEmptyDisjointSetThrows() {
    try {
      sets.connected(0, 1);
      fail("expected IllegalArgumentException when the elements are not present");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void unionOnEmptyDisjointSetThrows() {
    try {
      sets.union(0, 1);
      fail("expected IllegalArgumentException when the elements are not present");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void addNewElementReturnsTrue() {
    assertTrue(sets.add(0));
  }

  @Test
  public void addPresentElementReturnsFalse() {
    sets.add(0);
    assertFalse(sets.add(0));
  }

  @Test
  public void findOfNewElementReturnsItself() {
    sets.add(0);
    assertEquals(0, sets.find(0));
  }

  @Test
  public void newElementIsConnectedToItself() {
    sets.add(0);
    assertTrue(sets.connected(0, 0));
  }

  @Test
  public void twoNewElementsAreNotConnected() {
    sets.add(0);
    sets.add(1);
    assertFalse(sets.connected(0, 1));
  }

  @Test
  public void unionConnectsTwoElements() {
    sets.add(0);
    sets.add(1);
    sets.union(0, 1);
    assertTrue(sets.connected(0, 1));
  }

  @Test
  public void unionConnectsInBothOrders() {
    sets.add(0);
    sets.add(1);
    sets.union(0, 1);
    assertTrue(sets.connected(1, 0));
  }

  @Test
  public void unionGivesBothElementsTheSameRepresentative() {
    sets.add(0);
    sets.add(1);
    sets.union(0, 1);
    assertEquals(sets.find(0), sets.find(1));
  }

  @Test
  public void representativeIsAnElementOfTheSet() {
    sets.add(0);
    sets.add(1);
    sets.add(2);
    sets.union(0, 1);
    int representative = sets.find(0);
    assertTrue(representative == 0 || representative == 1);
  }

  @Test
  public void unionLeavesOtherElementsApart() {
    sets.add(0);
    sets.add(1);
    sets.add(2);
    sets.union(0, 1);
    assertFalse(sets.connected(0, 2));
  }

  @Test
  public void unionOfAnElementWithItselfLeavesItApart() {
    sets.add(0);
    sets.add(1);
    sets.union(0, 0);
    assertFalse(sets.connected(0, 1));
  }

  @Test
  public void unionOfElementsAlreadyTogetherKeepsThemTogether() {
    sets.add(0);
    sets.add(1);
    sets.union(0, 1);
    sets.union(1, 0);
    assertTrue(sets.connected(0, 1));
  }

  @Test
  public void unionOfElementsAlreadyTogetherLeavesOtherElementsApart() {
    sets.add(0);
    sets.add(1);
    sets.add(2);
    sets.union(0, 1);
    sets.union(1, 0);
    assertFalse(sets.connected(0, 2));
  }

  @Test
  public void addPresentElementKeepsItsSet() {
    sets.add(0);
    sets.add(1);
    sets.union(0, 1);
    sets.add(1);
    assertTrue(sets.connected(0, 1));
  }

  @Test
  public void connectionCarriesAcrossTwoUnions() {
    // 0 and 2 were never merged directly, but both were merged with 1.
    sets.add(0);
    sets.add(1);
    sets.add(2);
    sets.union(0, 1);
    sets.union(1, 2);
    assertTrue(sets.connected(0, 2));
  }

  @Test
  public void unionMergesWholeSets() {
    // {0, 1} and {2, 3} merge through 1 and 2, so 0 and 3 end up together.
    for (int x = 0; x < 4; x++) {
      sets.add(x);
    }
    sets.union(0, 1);
    sets.union(2, 3);
    sets.union(1, 2);
    assertTrue(sets.connected(0, 3));
  }

  @Test
  public void kruskalUnionsConnectThreeAndFive() {
    addKruskalUnions();
    assertTrue(sets.connected(3, 5));
  }

  @Test
  public void kruskalUnionsLeaveTwoAndThreeApart() {
    addKruskalUnions();
    assertFalse(sets.connected(2, 3));
  }

  @Test
  public void kruskalUnionsLeaveZeroAndTwoTogether() {
    addKruskalUnions();
    assertTrue(sets.connected(0, 2));
  }

  @Test
  public void lastKruskalUnionConnectsEveryElement() {
    addKruskalUnions();
    sets.union(2, 3);
    assertTrue(sets.connected(0, 5));
  }

  @Test
  public void chainOfUnionsConnectsTheEnds() {
    for (int x = 0; x < 1000; x++) {
      sets.add(x);
    }
    for (int x = 1; x < 1000; x++) {
      sets.union(x, x - 1);
    }
    assertTrue(sets.connected(0, 999));
  }

  @Test
  public void elementsInSeparateSetsStayApartAmongMany() {
    // Even and odd elements are merged into two sets.
    for (int x = 0; x < 1000; x++) {
      sets.add(x);
    }
    for (int x = 2; x < 1000; x++) {
      sets.union(x, x - 2);
    }
    assertFalse(sets.connected(0, 999));
  }

  @Test
  public void addNullThrows() {
    try {
      sets.add(null);
      fail("expected IllegalArgumentException when the element is null");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void findOfMissingElementThrows() {
    sets.add(0);
    try {
      sets.find(1);
      fail("expected IllegalArgumentException when the element is not present");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void findOfNullThrows() {
    sets.add(0);
    try {
      sets.find(null);
      fail("expected IllegalArgumentException when the element is null");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void unionWithMissingFirstElementThrows() {
    sets.add(0);
    try {
      sets.union(1, 0);
      fail("expected IllegalArgumentException when the first element is not present");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void unionWithMissingSecondElementThrows() {
    sets.add(0);
    try {
      sets.union(0, 1);
      fail("expected IllegalArgumentException when the second element is not present");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void unionWithNullThrows() {
    sets.add(0);
    try {
      sets.union(0, null);
      fail("expected IllegalArgumentException when an element is null");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void connectedWithMissingFirstElementThrows() {
    sets.add(0);
    try {
      sets.connected(1, 0);
      fail("expected IllegalArgumentException when the first element is not present");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void connectedWithMissingSecondElementThrows() {
    sets.add(0);
    try {
      sets.connected(0, 1);
      fail("expected IllegalArgumentException when the second element is not present");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  @Test
  public void connectedWithNullThrows() {
    sets.add(0);
    try {
      sets.connected(null, 0);
      fail("expected IllegalArgumentException when an element is null");
    } catch (IllegalArgumentException e) {
      return;
    }
  }

  // Adds the six vertices of the example graph from the chapter on minimum
  // spanning trees, then makes the unions for the first four edges Kruskal's
  // algorithm takes. That leaves the sets {0, 2} and {1, 3, 4, 5}.
  private void addKruskalUnions() {
    for (int vertex = 0; vertex <= 5; vertex++) {
      sets.add(vertex);
    }
    sets.union(0, 2);
    sets.union(1, 3);
    sets.union(4, 5);
    sets.union(1, 4);
  }
}
