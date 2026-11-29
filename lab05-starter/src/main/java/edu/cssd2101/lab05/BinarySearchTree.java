package edu.cssd2101.lab05;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * An unbalanced, node-based search tree. Comparator equivalence defines duplicates; insertion of an
 * equivalent value returns false and preserves the original object. Null values are rejected, and
 * stored values must not change their ordering keys. Returned snapshots share element references;
 * they do not deep-copy elements. This mutable structure is not thread-safe.
 *
 * @param <E> element type
 */
public final class BinarySearchTree<E> {
    private static final class Node<E> {
        E value;
        Node<E> left;
        Node<E> right;

        Node(E value) {
            this.value = value;
        }
    }

    private record Frame<E>(Node<E> node, E lower, E upper) {}

    private final Comparator<? super E> comparator;
    private Node<E> root;
    private int size;

    /**
     * Creates an empty tree with an explicit stable total ordering.
     *
     * @param comparator ordering used by every tree operation
     * @throws NullPointerException if comparator is null
     */
    public BinarySearchTree(Comparator<? super E> comparator) {
        this.comparator = Objects.requireNonNull(comparator);
    }

    /**
     * Reports the node count.
     *
     * @return number of comparator-distinct elements
     */
    public int size() {
        return size;
    }

    /**
     * Reports whether the tree is empty.
     *
     * @return true exactly when the size is zero
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Inserts iteratively without exposing nodes.
     *
     * @param value non-null element
     * @return true if a new equivalence class was added
     * @throws NullPointerException if value is null
     */
    public boolean insert(E value) {
        Objects.requireNonNull(value);
        if (root == null) {
            comparator.compare(value, value);
            root = new Node<>(value);
            size++;
            return true;
        }
        Node<E> current = root;
        while (true) {
            int order = comparator.compare(value, current.value);
            if (order == 0) return false;
            if (order < 0) {
                if (current.left == null) {
                    current.left = new Node<>(value);
                    size++;
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node<>(value);
                    size++;
                    return true;
                }
                current = current.right;
            }
        }
    }

    /**
     * Searches iteratively in time proportional to height.
     *
     * @param value non-null comparison key
     * @return true if a comparator-equivalent element exists
     * @throws NullPointerException if value is null
     */
    public boolean contains(E value) {
        Objects.requireNonNull(value);
        Node<E> current = root;
        while (current != null) {
            int order = comparator.compare(value, current.value);
            if (order == 0) return true;
            current = order < 0 ? current.left : current.right;
        }
        return false;
    }

    /**
     * Deletes iteratively, using the inorder successor for a node with two children.
     *
     * @param value non-null comparison key
     * @return true if an element was removed
     * @throws NullPointerException if value is null
     */
    public boolean remove(E value) {
        // TODO T2 tree deletion: follow the task contract in the handout.
            Objects.requireNonNull(value);

            Node<E> current = root;
            Node<E> parent = null;

            // 1. Find the node to remove
            while (current != null) {
                int order = comparator.compare(value, current.value);

                if (order == 0) break;

                parent = current;
                current = order < 0 ? current.left : current.right;
            }

            // 2. Value not found
            if (current == null) return false;

            // 3. Handle a node with two children
            if (current.left != null && current.right != null) {
                Node<E> successorParent = current;
                Node<E> successor = current.right;

                while (successor.left != null) {
                    successorParent = successor;
                    successor = successor.left;
                }

                current.value = successor.value;
                parent = successorParent;
                current = successor;
            }

            // 4. Handle zero or one child
            Node<E> child = current.left != null
                    ? current.left : current.right;

            // 5. Reconnect the parent
            if (parent == null) {
                root = child;
            } else if (parent.left == current) {
                parent.left = child;
            } else {
                parent.right = child;
            }

            // 6. Update size
            size--;
            return true;
        }

    /**
     * Traverses left, root, right with an explicit stack.
     *
     * @return unmodifiable ascending structural snapshot according to the comparator
     */
    public List<E> inOrder() {
        List<E> result = new ArrayList<>(size);
        ArrayDeque<Node<E>> stack = new ArrayDeque<>();
        Node<E> current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            result.add(current.value);
            current = current.right;
        }
        return List.copyOf(result);
    }

    /**
     * Traverses recursively for comparison with the iterative algorithm. Use only on modest
     * heights; Java does not guarantee tail-call elimination.
     *
     * @return unmodifiable ascending structural snapshot
     * @throws StackOverflowError if tree height exceeds the available call stack
     */
    public List<E> inOrderRecursive() {
        List<E> result = new ArrayList<>(size);
        visit(root, result);
        return List.copyOf(result);
    }

    private void visit(Node<E> node, List<E> result) {
        if (node == null) return;
        visit(node.left, result);
        result.add(node.value);
        visit(node.right, result);
    }

    /**
     * Traverses root, left, right using an explicit stack.
     *
     * @return unmodifiable preorder structural snapshot
     */
    public List<E> preOrder() {
        // TODO T3 preorder: follow the task contract in the handout.

        List<E> result = new ArrayList<>(size);
        ArrayDeque<Node<E>> stack = new ArrayDeque<>();
        ArrayDeque<Node<E>> queue = new ArrayDeque<>();
        Node<E> current = root;
        Node<E> value = null;
        if (root != null){
            stack.push(root);
        }
        while (!stack.isEmpty()){
            //pop stack
            value = stack.pop();
            //put item into queue
            queue.offer(value);
            //put right child into stack1
            if (value.right !=null) {
                stack.push(value.right);
            }
            //put left child into stack1
            if (value.left !=null) {
                stack.push(value.left);
            }
        }
        while (!queue.isEmpty()){
            //pop stack2
            //stack2.pop();
            //put into result
            result.add(queue.poll().value);
        }
        return List.copyOf(result);
        //ends here

        //throw new UnsupportedOperationException("T3 preorder not implemented");
    }

    /**
     * Traverses left, right, root using reverse root-right-left order.
     *
     * @return unmodifiable postorder structural snapshot
     */
    public List<E> postOrder() {
        // TODO T3 postorder: follow the task contract in the handout.
        //get root and put in queue
        //while it has a left,
        List<E> result = new ArrayList<>(size);
        ArrayDeque<Node<E>> stack1 = new ArrayDeque<>();
        ArrayDeque<Node<E>> stack2 = new ArrayDeque<>();
        Node<E> current = root;
        Node<E> value = null;
        if (root != null){
            stack1.push(root);
        }
        while (!stack1.isEmpty()){
            //pop stack
            value = stack1.pop();
            //put item into stack2
            stack2.push(value);
            //put left child into stack1
            if (value.left !=null) {
                stack1.push(value.left);
            }
            //put right child into stack1
            if (value.right !=null) {
                stack1.push(value.right);
            }
        }
        while (!stack2.isEmpty()){
            //pop stack2
            //stack2.pop();
            //put into result
            result.add(stack2.pop().value);
        }
        return List.copyOf(result);
        //throw new UnsupportedOperationException("T3 postorder not implemented");
    }

    private List<E> depthFirst(boolean reverse) {

        List<E> result = new ArrayList<>(size);
        ArrayDeque<Node<E>> stack = new ArrayDeque<>();
        ArrayDeque<Node<E>> queue = new ArrayDeque<>();
        Node<E> current = root;
        Node<E> value = null;
        if (root != null){
            stack.push(root);
        }
        while (!stack.isEmpty()){
            //pop stack
            value = stack.pop();
            //put item into queue
            queue.offer(value);
            //if reverse true
            if (!reverse) {
                //put right child into stack1
                if (value.right != null) {
                    stack.push(value.right);
                }
                //put left child into stack1
                if (value.left != null) {
                    stack.push(value.left);
                }
            }
            else{
                //put left child into stack1
                if (value.left != null) {
                    stack.push(value.left);
                }
                //put right child into stack1
                if (value.right != null) {
                    stack.push(value.right);
                }
            }
        }
        while (!queue.isEmpty()){
            //pop stack2
            //stack2.pop();
            //put into result
            result.add(queue.poll().value);
        }
        return List.copyOf(result);
        //throw new UnsupportedOperationException("T3 traversal helper");
    }

    /**
     * Traverses breadth first, enqueueing left before right.
     *
     * @return unmodifiable level-order structural snapshot
     */
    public List<E> levelOrder() {
        // TODO T3 breadth first: follow the task contract in the handout.
        List<E> result = new ArrayList<>(size);
        ArrayDeque<Node<E>> queue = new ArrayDeque<>();
        Node<E> current = root;
        //Node<E> value = null;
        if (root != null){
            queue.offer(root);
        }
        while(!queue.isEmpty()){
            current = queue.poll();
            result.add(current.value);
            if(current.left !=null){
                queue.offer(current.left);
            }
            if(current.right !=null){
                queue.offer(current.right);
            }
        }
        return List.copyOf(result);
        //throw new UnsupportedOperationException("T3 breadth first not implemented");
    }

    /**
     * Counts edges on the longest root-to-leaf path using breadth-first levels.
     *
     * @return minus one for empty, zero for a leaf, otherwise maximum edge depth
     */
    public int height() {
        int height = -1;
        ArrayDeque<Node<E>> queue = new ArrayDeque<>();
        if (root != null) queue.add(root);
        while (!queue.isEmpty()) {
            int width = queue.size();
            for (int i = 0; i < width; i++) {
                Node<E> current = queue.remove();
                if (current.left != null) queue.add(current.left);
                if (current.right != null) queue.add(current.right);
            }
            height++;
        }
        return height;
    }

    /**
     * Checks strict ancestor bounds, identity cycles, null payloads, and size.
     *
     * @return true if the complete representation satisfies its invariant
     */
    public boolean checkInvariants() {
        if (root == null) return size == 0;
        Set<Node<E>> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        ArrayDeque<Frame<E>> stack = new ArrayDeque<>();
        stack.push(new Frame<>(root, null, null));
        while (!stack.isEmpty()) {
            Frame<E> frame = stack.pop();
            Node<E> current = frame.node();
            if (!seen.add(current) || current.value == null) return false;
            if (frame.lower() != null && comparator.compare(current.value, frame.lower()) <= 0)
                return false;
            if (frame.upper() != null && comparator.compare(current.value, frame.upper()) >= 0)
                return false;
            if (current.left != null)
                stack.push(new Frame<>(current.left, frame.lower(), current.value));
            if (current.right != null)
                stack.push(new Frame<>(current.right, current.value, frame.upper()));
        }
        return seen.size() == size;
    }

    /** Drops all nodes; previously returned snapshots remain valid. */
    public void clear() {
        root = null;
        size = 0;
    }
}
