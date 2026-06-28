/**
 * Course: 5SENG003W Algorithms
 * Student Name: T.N.Mihiri Pabasara
 * Student ID: w2119715
 * 
 * Description: Main entry point for directed graph cycle detection program.
 *              This program checks whether a directed graph is acyclic
 *              using the sink elimination algorithm.
 * 
 * Usage: java Main <filename>
 * Example: java Main benchmarks/acyclic/a_40_0.txt
 */

import java.io.*;

public class Main {
    
    public static void main(String[] args) {
        
        //Display programme header
        System.out.println("=========================================");
        System.out.println("  Directed Graph Cycle Detection Tool");
        System.out.println("  Course: 5SENG003W Algorithms");
        System.out.println("=========================================");
        System.out.println();
        
        // Check if filename was provided
        if (args.length == 0) {
            System.out.println("ERROR: No input file specified!");
            System.out.println();
            System.out.println("Usage:");
            System.out.println("  java Main <filename>");
            System.out.println();
            System.out.println("Example:");
            System.out.println("  java Main benchmarks/acyclic/a_40_0.txt");
            System.out.println("  java Main benchmarks/cyclic/c_40_0.txt");
            return;
        }
        
        String filename = args[0];
        System.out.println("Input file: " + filename);
        System.out.println();
        
        try {
            // Task 3: Parse the graph from file
            System.out.println("--- Loading Graph ---");
            DirectedGraph graph = GraphParser.parseFile(filename);
            System.out.println("Graph loaded successfully!");
            System.out.println("Total vertices: " + graph.getVertexCount());
            System.out.println("Active vertices: " + graph.getActiveCount());
            System.out.println();
            
            // Create a copy(used later for cycle detection)
            DirectedGraph graphCopy = GraphParser.parseFile(filename);
            
            // Task 4: Run sink elimination algorithm
            System.out.println("--- Running Sink Elimination Algorithm ---");
            boolean isAcyclic = GraphAlgorithms.sinkElimination(graph);
            
            System.out.println();
            System.out.println("--- Result ---");
            if (isAcyclic) {
                System.out.println("RESULT: YES - Graph is ACYCLIC (no cycles)");
            } else {
                System.out.println("RESULT: NO - Graph contains a CYCLE");
                
                // Task 5: Find and output the cycle
                System.out.println();
                System.out.println("--- Finding Cycle ---");
                GraphAlgorithms.findAndPrintCycle(graphCopy);
            }
            
        } catch (FileNotFoundException e) {
            System.err.println("ERROR: File not found - " + filename);
            System.err.println("Make sure the file exists in the correct location.");
        } catch (IOException e) {
            System.err.println("ERROR: Could not read file - " + e.getMessage());
        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}