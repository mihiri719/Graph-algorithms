/**
 * Course: 5SENG003W Algorithms
 * Student Name: T.N.Mihiri Pabasara
 * Student ID: w2119715
 * 
 * Description: Parser for reading graph files.
 *              Handles both files with vertex count header and files without.
 */

import java.io.*;
import java.util.*;

public class GraphParser {
    
    /**
     * Parses a graph file and returns a DirectedGraph object
     * @param filename path to the graph file
     * @return DirectedGraph object representing the graph
     * @throws IOException if file cannot be read
     */
    public static DirectedGraph parseFile(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        
        // Read first line to check if it's a vertex count or an edge
        String firstLine = reader.readLine();
        if (firstLine == null) {
            reader.close();
            return new DirectedGraph();
        }
        
        int vertexCount = -1;
        List<int[]> edges = new ArrayList<>();
        
        // Check if first line is a vertex count (single number)
        try {
            vertexCount = Integer.parseInt(firstLine.trim());
            // First line is vertex count - read edges from remaining lines
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line, edges);
            }
        } catch (NumberFormatException e) {
            // First line is NOT a vertex count - it's an edge
            processLine(firstLine, edges);
            // Continue reading remaining lines
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line, edges);
            }
            vertexCount = findMaxVertex(edges) + 1;
        }
        
        reader.close();
        
        // Create graph
        DirectedGraph graph = new DirectedGraph(vertexCount);
        
        // Add all edges
        for (int[] edge : edges) {
            graph.addEdge(edge[0], edge[1]);
        }
        
        // Ensure all vertices between 0 and max are active
        for (int i = 0; i < vertexCount; i++) {
            graph.ensureVertex(i);
        }
        
        return graph;
    }
    
    /**
     * Processes a single line and adds edge to list
     * @param line the line to process
     * @param edges list to add the edge to
     */
    private static void processLine(String line, List<int[]> edges) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) return;
        
        String[] parts = trimmed.split("\\s+");
        if (parts.length >= 2) {
            try {
                int from = Integer.parseInt(parts[0]);
                int to = Integer.parseInt(parts[1]);
                edges.add(new int[]{from, to});
            } catch (NumberFormatException e) {
                System.err.println("Warning: Skipping invalid line: " + line);
            }
        }
    }
    
    /**
     * Finds the maximum vertex number in the edge list
     * @param edges list of edges
     * @return maximum vertex number
     */
    private static int findMaxVertex(List<int[]> edges) {
        int max = -1;
        for (int[] edge : edges) {
            max = Math.max(max, Math.max(edge[0], edge[1]));
        }
        return max;
    }
}