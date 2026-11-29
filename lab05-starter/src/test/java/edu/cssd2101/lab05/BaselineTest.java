package edu.cssd2101.lab05;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class BaselineTest {
    @Test
    void providedInsertionsAndSnapshotsWork() {
        var list = new DoublyLinkedList<Integer>();
        list.addFirst(2);
        list.addLast(4);
        list.insert(1, 3);
        assertEquals(List.of(2, 3, 4), list.forward());
        assertTrue(list.checkInvariants());
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(8);
        tree.insert(3);
        tree.insert(10);
        assertEquals(List.of(3, 8, 10), tree.inOrder());
        assertTrue(tree.checkInvariants());
        Main.main(new String[0]);
    }
    @Test
    void bstModelTest() {
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        var model = new TreeSet<Integer>();
        var random = new Random(210106);

        for (int i = 0; i < 3000; i++) {
            int value = random.nextInt(100);

            if (random.nextBoolean()) {
                assertEquals(model.add(value), tree.insert(value));
            } else {
                assertEquals(model.remove(value), tree.remove(value));
            }

            assertEquals(new ArrayList<>(model), tree.inOrder());
            assertEquals(model.size(), tree.size());
            assertTrue(tree.checkInvariants());
        }
    }
    @Test
    void deleteSuccessorWithRightChild() {
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());

        tree.insert(50);
        tree.insert(30);
        tree.insert(80);
        tree.insert(60);
        tree.insert(70);

        assertTrue(tree.remove(50));

        assertEquals(List.of(30, 60, 70, 80), tree.inOrder());
        assertEquals(4, tree.size());
        assertTrue(tree.checkInvariants());
    }
    @Test
    void countComparatorCallsForIncreasingInsertions() {
        int[] comparisons = {0};

        Comparator<Integer> countingComparator = (a, b) -> {
            comparisons[0]++;
            return Integer.compare(a, b);
        };

        var tree = new BinarySearchTree<Integer>(countingComparator);

        int n = 1000;

        for (int i = 1; i <= n; i++) {
            tree.insert(i);
        }

        System.out.println("Comparator calls: " + comparisons[0]);

        assertEquals(1 + n * (n - 1) / 2, comparisons[0]);
        assertTrue(tree.checkInvariants());
    }
}
