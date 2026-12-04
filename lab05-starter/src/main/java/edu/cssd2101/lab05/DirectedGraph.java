package edu.cssd2101.lab05;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * A directed, unweighted graph with insertion-order neighbors, no duplicate edges, and permitted
 * self-loops. Vertices must have stable equality and hash codes. JDK collections store adjacency;
 * the lab's list and tree are independently node-based. Returned snapshots share vertex references
 * and do not deep-copy vertices.
 *
 * @param <V> vertex type
 */
public final class DirectedGraph<V> {
    private final Map<V, Set<V>> edges = new LinkedHashMap<>();

    /** Creates an empty graph. */
    public DirectedGraph() {}

    /**
     * Adds a vertex if absent.
     *
     * @param vertex non-null vertex
     * @throws NullPointerException if vertex is null
     */
    public void addVertex(V vertex) {
        edges.computeIfAbsent(Objects.requireNonNull(vertex), ignored -> new LinkedHashSet<>());
    }

    /**
     * Adds one directed edge, automatically registering both endpoints.
     *
     * @param from source vertex
     * @param to destination vertex
     * @throws NullPointerException if either endpoint is null; state is unchanged
     */
    public void addEdge(V from, V to) {
        Objects.requireNonNull(from);
        Objects.requireNonNull(to);
        addVertex(from);
        addVertex(to);
        edges.get(from).add(to);
    }

    /**
     * Explores reachable vertices breadth first, marking on enqueue.
     *
     * @param start existing start vertex
     * @return unmodifiable discovery-order structural snapshot
     * @throws IllegalArgumentException if start is absent
     * @throws NullPointerException if start is null
     */
    public List<V> breadthFirst(V start) {
        // TODO T4 graph BFS: follow the task contract in the handout.
    	return traverse(start, false);
    }

    /**
     * Explores reachable vertices depth first, honoring neighbor insertion order.
     *
     * @param start existing start vertex
     * @return unmodifiable visit-order structural snapshot
     * @throws IllegalArgumentException if start is absent
     * @throws NullPointerException if start is null
     */
    public List<V> depthFirst(V start) {
        // TODO T4 graph DFS: follow the task contract in the handout.
    	return traverse(start, true);
    }

    private List<V> traverse(V start, boolean depth) {
    	Objects.requireNonNull(start);

        if (!edges.containsKey(start)) {
            throw new IllegalArgumentException("Starting vertex does not exist");
        }

        Set<V> discoveredVertices = new LinkedHashSet<>();
        java.util.Deque<V> remainingVertices = new java.util.ArrayDeque<>();

        remainingVertices.add(start);

        if (depth) {
            while (!remainingVertices.isEmpty()) {
                V activeVertex = remainingVertices.removeLast();

                if (discoveredVertices.add(activeVertex)) {
                    List<V> connectedVertices = List.copyOf(edges.get(activeVertex));

                    for (int position = connectedVertices.size() - 1;
                         position >= 0; position--) {

                        V nextVertex = connectedVertices.get(position);

                        if (!discoveredVertices.contains(nextVertex)) {
                            remainingVertices.addLast(nextVertex);
                        }
                    }
                }
            }
        } else {
            discoveredVertices.add(start);

            while (!remainingVertices.isEmpty()) {
                V activeVertex = remainingVertices.removeFirst();

                for (V nextVertex : edges.get(activeVertex)) {
                    if (discoveredVertices.add(nextVertex)) {
                        remainingVertices.addLast(nextVertex);
                    }
                }
            }
        }

        return List.copyOf(discoveredVertices);
    }
}
