/**
 * Course: 5SENG003W Algorithms
 * Student Name: T.N.Mihiri Pabasara
 * Student ID: w2119715
 * 
 * Description: Graph algorithms including sink elimination for cycle detection
 *              and DFS for cycle finding.
 */

import java.util.*;

public class GraphAlgorithms {
    
    /**
     * Sink elimination algorithm to check if a directed graph is acyclic
     * @param graph the directed graph to check
     * @return true if graph is acyclic, false if it contains a cycle
     */
    public static boolean sinkElimination(DirectedGraph graph) {
        int step = 1;
        List<Integer> removedOrder = new ArrayList<>();
        
        while (graph.hasActiveVertices()) {
            System.out.println("Step " + step + ":");
            
            int sink = graph.findSink();
            
            if (sink == -1) {
                // No sink found - cycle exists
                System.out.println("  ✗ No sink found! Cycle detected.");
                System.out.print("  Remaining vertices: ");
                List<Integer> remaining = graph.getActiveVertices();
                for (int i = 0; i < remaining.size(); i++) {
                    if (i > 0) System.out.print(", ");
                    System.out.print(remaining.get(i));
                }
                System.out.println();
                return false;
            }
            
            System.out.println("  ✓ Found sink: " + sink);
            graph.removeVertex(sink);
            removedOrder.add(sink);
            System.out.println("  Removed vertex " + sink);
            System.out.println("  Remaining vertices: " + graph.getActiveCount());
            System.out.println();
            
            step++;
        }
        
        System.out.println("✓ All vertices removed successfully!");
        System.out.println("Removal order: " + removedOrder);
        return true;
    }
    
    /**
     * Finds and prints a cycle in the graph
     * @param graph the directed graph
     */
    public static void findAndPrintCycle(DirectedGraph graph) {
        List<Integer> cycle = findCycle(graph);
        
        if (cycle.isEmpty()) {
            System.out.println("No cycle found in the graph.");
            return;
        }
        
        System.out.print("Cycle found: ");
        for (int i = 0; i < cycle.size(); i++) {
            System.out.print(cycle.get(i));
            if (i < cycle.size() - 1) {
                System.out.print(" → ");
            }
        }
        System.out.println();
    }
    
    /**
     * Finds a cycle in the graph using DFS
     * @param graph the directed graph
     * @return list of vertices forming a cycle, or empty list if no cycle
     */
    private static List<Integer> findCycle(DirectedGraph graph) {
        int vertices = graph.getVertexCount();
        boolean[] visited = new boolean[vertices];
        boolean[] recursionStack = new boolean[vertices];
        int[] parent = new int[vertices];
        Arrays.fill(parent, -1);
        
        // Only check active vertices
        for (int v = 0; v < vertices; v++) {
            if (graph.isActive(v) && !visited[v]) {
                List<Integer> cycle = dfsCycleDetect(graph, v, visited, recursionStack, parent);
                if (!cycle.isEmpty()) {
                    return cycle;
                }
            }
        }
        
        return new ArrayList<>();
    }
    
    /**
     * DFS helper for cycle detection
     */
    private static List<Integer> dfsCycleDetect(DirectedGraph graph, int current,
                                                  boolean[] visited, 
                                                  boolean[] recursionStack,
                                                  int[] parent) {
        visited[current] = true;
        recursionStack[current] = true;
        
        for (int neighbor : graph.getOutgoing(current)) {
            // Only consider active vertices
            if (!graph.isActive(neighbor)) continue;
            
            if (!visited[neighbor]) {
                parent[neighbor] = current;
                List<Integer> cycle = dfsCycleDetect(graph, neighbor, visited, recursionStack, parent);
                if (!cycle.isEmpty()) {
                    return cycle;
                }
            } 
            else if (recursionStack[neighbor]) {
                // Found a cycle! Reconstruct it
                return reconstructCycle(parent, current, neighbor);
            }
        }
        
        recursionStack[current] = false;
        return new ArrayList<>();
    }
    
    /**
     * Reconstructs the cycle path from parent pointers
     */
    private static List<Integer> reconstructCycle(int[] parent, int current, int start) {
        List<Integer> cycle = new ArrayList<>();
        cycle.add(start);
        
        List<Integer> path = new ArrayList<>();
        int v = current;
        while (v != start && v != -1) {
            path.add(v);
            v = parent[v];
        }
        
        // Reverse to get correct order
        Collections.reverse(path);
        cycle.addAll(path);
        cycle.add(start);
        
        return cycle;
    }
}