// Amber Haberman
// 04/23/26
import java.util.*;
public class GraphBasic {

    private Map<String, List<String>> graph = new HashMap<>();


    public void addVertex(String v) {
        graph.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(String from, String to) {
        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());
        graph.get(from).add(to);
    }


    public void printGraph() {
        for (String v : graph.keySet()) {
            System.out.println(v + " -> " + graph.get(v));
        }
    }

    public static void main(String[] args) {
        GraphBasic g = new GraphBasic();

        g.addEdge("A", "B");
        g.addEdge("A", "C");
        g.addEdge("B", "D");
        g.addEdge("C", "E");
        g.addEdge("D", "A");
        g.addEdge("C","D");
        g.addEdge("D","E");
        g.printGraph();
    }
}