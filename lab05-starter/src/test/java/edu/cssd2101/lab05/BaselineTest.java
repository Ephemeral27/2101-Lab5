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
    @Test
    void linkedListModelTest() {
        var list = new DoublyLinkedList<Integer>();
        var model = new ArrayList<Integer>();
        var random = new Random(210105);

        for (int i = 0; i < 2500; i++) {
            int operation = random.nextInt(9);
            int value = random.nextInt(50);

            switch (operation) {
                case 0:
                    list.addFirst(value);
                    model.add(0, value);
                    break;

                case 1:
                    list.addLast(value);
                    model.add(value);
                    break;

                case 2:
                    int insertIndex = random.nextInt(model.size() + 1);
                    list.insert(insertIndex, value);
                    model.add(insertIndex, value);
                    break;

                case 3:
                    if (!model.isEmpty()) {
                        int index = random.nextInt(model.size());
                        assertEquals(model.remove(index), list.removeAt(index));
                    }
                    break;

                case 4:
                    if (!model.isEmpty()) {
                        assertEquals(model.remove(0), list.removeFirst());
                    }
                    break;

                case 5:
                    if (!model.isEmpty()) {
                        assertEquals(model.remove(model.size() - 1), list.removeLast());
                    }
                    break;

                case 6:
                    assertEquals(model.remove(Integer.valueOf(value)), list.remove(value));
                    break;

                case 7:
                    assertEquals(model.contains(value), list.contains(value));
                    assertEquals(model.indexOf(value), list.indexOf(value));
                    break;

                case 8:
                    if (!model.isEmpty()) {
                        int index = random.nextInt(model.size());
                        assertEquals(model.get(index), list.get(index));
                    }
                    break;
            }

            assertEquals(model, list.forward());
            assertEquals(model.size(), list.size());

            var reversed = new ArrayList<>(model);
            Collections.reverse(reversed);

            assertEquals(reversed, list.backward());
            assertTrue(list.checkInvariants());
        }
    }
}
