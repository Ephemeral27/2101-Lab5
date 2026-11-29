package edu.cssd2101.lab05;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {
    //test each traversal
        //preorder
        //postorder
        //levelorder
        //inorder
    //test empty result (no node root is null)
    //lest singleton height (only 1 node)
    //test if you use snapshot = tree.postOrder (or some other traversal) and add a node later the snapshot stays the same
    //test modifying snapshot (unsupported because its immutable)
    //notes:
    //for dfs, O(n) resulting space for result array (all n nodes end up inside array)
    //comparisons for a tree of height h is h+1, worst case insertions cause a chain of h=n-1
    // thus the pending work space complexity is O(h+1) = O((n-1)+1) = O(n)

    //for bfs
    //O(n) resulting space in result array
    //O(w) pending space in queue for tree of max width w.

    //also explain why reversing both
    //subtree order and root position gives left-right-root, and account for the returned list’s storage.
    //basically how did I process it into the right order and get it into the result array
    @Test
    void inOrder(){
        List<Integer> inOrderResult = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        tree.insert(3);
        tree.insert(2);
        tree.insert(1);
        tree.insert(4);
        tree.insert(7);
        tree.insert(6);
        tree.insert(8);
        assertEquals(inOrderResult, tree.inOrder());
    }
    @Test
    void emptyInOrder(){
        List<Integer> emptyInOrderResult = new ArrayList<>();
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        assertEquals(emptyInOrderResult, tree.inOrder());
    }
    @Test
    void singletonInOrder(){
        List<Integer> singletonInOrderResult = new ArrayList<>(List.of(5));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        assertEquals(singletonInOrderResult, tree.inOrder());
    }
    @Test
    void inOrderSnapshot(){
        List<Integer> inOrderResult1 = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7));
        List<Integer> inOrderResult2 = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7,8));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        tree.insert(3);
        tree.insert(2);
        tree.insert(1);
        tree.insert(4);
        tree.insert(7);
        tree.insert(6);
        //tree.insert(8);
        //snapshot with values 1-7
        assertEquals(inOrderResult1, tree.inOrder());
        List<Integer> tree1 = new ArrayList<>(tree.inOrder());
        //snapshot with values 1-8
        tree.insert(8);
        assertEquals(inOrderResult2, tree.inOrder());
        List<Integer> tree2 = new ArrayList<>(tree.inOrder());
        assertNotEquals(tree1, tree2);
    }

    @Test
    void preOrder() {
        List<Integer> preOrderResult = new ArrayList<>(List.of(5, 3, 2, 1, 4, 7, 6, 8));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        tree.insert(3);
        tree.insert(2);
        tree.insert(1);
        tree.insert(4);
        tree.insert(7);
        tree.insert(6);
        tree.insert(8);
        assertEquals(preOrderResult, tree.preOrder());
    }
    @Test
    void emptyPreOrder(){
        List<Integer> emptyPreOrderResult = new ArrayList<>();
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        assertEquals(emptyPreOrderResult, tree.inOrder());
    }
    @Test
    void singletonPreOrder(){
        List<Integer> singletonPreOrderResult = new ArrayList<>(List.of(5));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        assertEquals(singletonPreOrderResult, tree.inOrder());
    }
    @Test
    void preOrderSnapshot() {
        List<Integer> preOrderResult1 = new ArrayList<>(List.of(5, 3, 2, 1, 4, 7, 6));
        List<Integer> preOrderResult2 = new ArrayList<>(List.of(5, 3, 2, 1, 4, 7, 6, 8));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        tree.insert(3);
        tree.insert(2);
        tree.insert(1);
        tree.insert(4);
        tree.insert(7);
        tree.insert(6);
        //tree.insert(8);
        //snapshot 1-7
        assertEquals(preOrderResult1, tree.preOrder());
        List<Integer> tree1 = new ArrayList<>(tree.preOrder());
        //snapshot 1-8
        tree.insert(8);
        assertEquals(preOrderResult2, tree.preOrder());
        List<Integer> tree2 = new ArrayList<>(tree.preOrder());
        assertNotEquals(tree1, tree2);
    }


    @Test
    void postOrder() {
        List<Integer> postOrderResult = new ArrayList<>(List.of(1, 2, 4, 3, 6, 8, 7, 5));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        tree.insert(3);
        tree.insert(2);
        tree.insert(1);
        tree.insert(4);
        tree.insert(7);
        tree.insert(6);
        tree.insert(8);
        assertEquals(postOrderResult, tree.postOrder());
    }
    @Test
    void emptyPostOrder(){
        List<Integer> emptyPostOrderResult = new ArrayList<>();
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        assertEquals(emptyPostOrderResult, tree.inOrder());
    }
    @Test
    void singletonPostOrder(){
        List<Integer> singletonPostOrderResult = new ArrayList<>(List.of(5));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        assertEquals(singletonPostOrderResult, tree.inOrder());
    }
    @Test
    void postOrderSnapshot() {
        List<Integer> postOrderResult1 = new ArrayList<>(List.of(1, 2, 4, 3, 6, 7, 5));
        List<Integer> postOrderResult2 = new ArrayList<>(List.of(1, 2, 4, 3, 6, 8, 7, 5));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        tree.insert(3);
        tree.insert(2);
        tree.insert(1);
        tree.insert(4);
        tree.insert(7);
        tree.insert(6);
        //tree.insert(8);
        //snapshot 1-7
        assertEquals(postOrderResult1, tree.postOrder());
        List<Integer> tree1 = new ArrayList<>(tree.postOrder());
        //snapshot 1-8
        tree.insert(8);
        assertEquals(postOrderResult2, tree.postOrder());
        List<Integer> tree2 = new ArrayList<>(tree.postOrder());
        assertNotEquals(tree1, tree2);
    }

    @Test
    void levelOrder() {
        List<Integer> levelOrderResult = new ArrayList<>(List.of(5, 3, 7, 2, 4, 6, 8, 1));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        tree.insert(3);
        tree.insert(2);
        tree.insert(1);
        tree.insert(4);
        tree.insert(7);
        tree.insert(6);
        tree.insert(8);
        assertEquals(levelOrderResult, tree.levelOrder());
    }
    @Test
    void emptyLevelOrder(){
        List<Integer> emptyLevelOrderResult = new ArrayList<>();
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        assertEquals(emptyLevelOrderResult, tree.inOrder());
    }
    @Test
    void singletonLevelOrder(){
        List<Integer> singletonLevelOrderResult = new ArrayList<>(List.of(5));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        assertEquals(singletonLevelOrderResult, tree.inOrder());
    }

    @Test
    void levelOrderSnapshot() {
        List<Integer> levelOrderResult1 = new ArrayList<>(List.of(5, 3, 7, 2, 4, 6, 1));
        List<Integer> levelOrderResult2 = new ArrayList<>(List.of(5, 3, 7, 2, 4, 6, 8, 1));
        var tree = new BinarySearchTree<Integer>(Comparator.naturalOrder());
        tree.insert(5);
        tree.insert(3);
        tree.insert(2);
        tree.insert(1);
        tree.insert(4);
        tree.insert(7);
        tree.insert(6);
        //tree.insert(8);
        //snapshot 1-7
        assertEquals(levelOrderResult1, tree.levelOrder());
        List<Integer> tree1 = new ArrayList<>(tree.levelOrder());
        //snapshot 1-8
        tree.insert(8);
        assertEquals(levelOrderResult2, tree.levelOrder());
        List<Integer> tree2 = new ArrayList<>(tree.levelOrder());
        assertNotEquals(tree1, tree2);
    }
}