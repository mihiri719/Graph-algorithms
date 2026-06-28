/**
 * Course: 5SENG003W Algorithms
 * Student Name: T.N.Mihiri Pabasara
 * Student ID: w2119715
 * 
 * Description: Directed graph implementation using adjacency lists.
 *              Stores both outgoing and incoming edges for efficient
 *              sink finding and vertex removal.
 */

import java.util.*;

public class DirectedGraph {
    
    // Adjacency lists
    private List<List<Integer>> outgoing;  // edges going OUT from each vertex
    private List<List<Integer>> incoming;  // edges coming IN to each vertex
    
    // Degree tracking
    private int[] outDegree;      // number of outgoing edges per vertex
    
    // Active vertex tracking
    private boolean[] active;     // true if vertex hasn't been removed
    private int activeCount;      // number of active vertices
    
    // Vertex range
    private int vertexCount;      // total vertices (including inactive)
    
    /**
     * Constructor - creates an empty graph
     */
    public DirectedGraph() {
        outgoing = new ArrayList<>();
        incoming = new ArrayList<>();
        outDegree = new int[0];
        active = new boolean[0];
        activeCount = 0;
        vertexCount = 0;
    }
    
    /**
     * Constructor - creates a graph with specified initial capacity
     * @param initialCapacity initial number of vertices
     */
    public DirectedGraph(int initialCapacity) {
        outgoing = new ArrayList<>();
        incoming = new ArrayList<>();
        outDegree = new int[initialCapacity];
        active = new boolean[initialCapacity];
        activeCount = 0;
        vertexCount = initialCapacity;
        
        for (int i = 0; i < initialCapacity; i++) {
            outgoing.add(new ArrayList<>());
            incoming.add(new ArrayList<>());
            active[i] = false;
        }
    }
    
    /**
     * Ensures a vertex exists in the graph
     * @param v vertex number
     */
    public void ensureVertex(int v) {
        if (v >= vertexCount) {
            // Resize arrays to accommodate this vertex
            int newSize = v + 1;
            
            // Resize outgoing list
            while (outgoing.size() < newSize) {
                outgoing.add(new ArrayList<>());
            }
            
            // Resize incoming list
            while (incoming.size() < newSize) {
                incoming.add(new ArrayList<>());
            }
            
            // Resize outDegree array
            outDegree = Arrays.copyOf(outDegree, newSize);
            
            // Resize active array
            boolean[] newActive = new boolean[newSize];
            System.arraycopy(active, 0, newActive, 0, active.length);
            active = newActive;
            
            vertexCount = newSize;
        }
        
        // Mark vertex as active if it's new
        if (!active[v]) {
            active[v] = true;
            activeCount++;
        }
    }
    
    /**
     * Adds a directed edge from 'from' vertex to 'to' vertex
     * @param from source vertex
     * @param to destination vertex
     */
    public void addEdge(int from, int to) {
        ensureVertex(from);
        ensureVertex(to);
        
        outgoing.get(from).add(to);
        incoming.get(to).add(from);
        outDegree[from]++;
    }
    
    /**
     * Finds a sink vertex (vertex with out-degree = 0)
     * @return sink vertex number, or -1 if no sink exists
     */
    public int findSink() {
        for (int v = 0; v < vertexCount; v++) {
            if (active[v] && outDegree[v] == 0) {
                return v;
            }
        }
        return -1;
    }
    
    /**
     * Removes a vertex and all edges connected to it
     * @param v vertex to remove
     */
    public void removeVertex(int v) {
        if (!active[v]) return;
        
        active[v] = false;
        activeCount--;
        
        // For each vertex that has an edge TO v, remove v from their outgoing list
        for (int from : incoming.get(v)) {
            if (active[from]) {
                // Remove v from outgoing list of 'from'
                outgoing.get(from).remove((Integer) v);
                outDegree[from]--;
            }
        }
        
        // Clear v's own lists (no longer needed)
        outgoing.get(v).clear();
        incoming.get(v).clear();
        outDegree[v] = 0;
    }
    
    /**
     * Checks if there are any active vertices
     * @return true if at least one vertex is active
     */
    public boolean hasActiveVertices() {
        return activeCount > 0;
    }
    
    /**
     * Gets the number of active vertices
     * @return active vertex count
     */
    public int getActiveCount() {
        return activeCount;
    }
    
    /**
     * Checks if a vertex is active
     * @param v vertex number
     * @return true if vertex is active
     */
    public boolean isActive(int v) {
        return v < vertexCount && active[v];
    }
    
    /**
     * Gets the total number of vertices (including inactive)
     * @return total vertex count
     */
    public int getVertexCount() {
        return vertexCount;
    }
    
    /**
     * Gets the outgoing edges for a vertex
     * @param v vertex number
     * @return list of outgoing neighbors
     */
    public List<Integer> getOutgoing(int v) {
        if (v >= vertexCount) return new ArrayList<>();
        return outgoing.get(v);
    }
    
    /**
     * Gets the outgoing degree of a vertex
     * @param v vertex number
     * @return number of outgoing edges
     */
    public int getOutDegree(int v) {
        if (v >= vertexCount) return 0;
        return outDegree[v];
    }
    
    /**
     * Gets all active vertices
     * @return list of active vertex numbers
     */
    public List<Integer> getActiveVertices() {
        List<Integer> result = new ArrayList<>();
        for (int v = 0; v < vertexCount; v++) {
            if (active[v]) {
                result.add(v);
            }
        }
        return result;
    }
    
    /**
     * Creates a deep copy of the graph
     * @return copy of this graph
     */
    public DirectedGraph copy() {
        DirectedGraph copy = new DirectedGraph(vertexCount);
        copy.activeCount = this.activeCount;
        
        for (int v = 0; v < vertexCount; v++) {
            copy.active[v] = this.active[v];
            copy.outDegree[v] = this.outDegree[v];
            
            // Copy outgoing edges
            for (int to : this.outgoing.get(v)) {
                copy.outgoing.get(v).add(to);
            }
            
            // Copy incoming edges
            for (int from : this.incoming.get(v)) {
                copy.incoming.get(v).add(from);
            }
        }
        
        return copy;
    }
}