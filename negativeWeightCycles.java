import java.util.ArrayList;

public class negativeWeightCycles{
    public static void main(String[] args) {
        int n1 = 5;
        int[][] edges1 = {
            {1, 0, 5},
            {1, 2, -2},
            {1, 4, 6},
            {2, 3, 3},
            {3, 1, -4}
        };
        System.out.println("Test case 1: " + isNegativeWeightCycle(n1, edges1)); // Expected: 1
        
        // Test case 2: Graph without negative cycles (should return 0)
        int n2 = 3;
        int[][] edges2 = {
            {0, 1, 1},
            {1, 2, 2},
            {2, 0, 3}
        };
        System.out.println("Test case 2: " + isNegativeWeightCycle(n2, edges2));
    }


    public static class Edge {
        int src;
        int dest;
        int wt;
        Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }
    
    public static void createGraph(ArrayList<Edge> graph[], int n, int edges[][]) {
        for(int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];
            graph[u].add(new Edge(u, v, w));
        }
    }
    
    public static int bellmanFord(ArrayList<Edge> graph[], int source) {
        int n = graph.length;
        int dist[] = new int[n];
        
        for(int i = 0; i < n; i++) {
            if(i!=source){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        dist[source] = 0;
        
        for(int k = 0; k < n - 1; k++) {
            
            for(int i = 0; i < n; i++) {
                for(Edge e : graph[i]) {
                    int u = e.src;
                    int v = e.dest;
                    int w = e.wt;
                    
                    if(dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                    }
                }
            }
            
        }
        
        for(int i = 0; i < n; i++) {
            for(Edge e : graph[i]) {
                int u = e.src;
                int v = e.dest;
                int w = e.wt;
                
                if(dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    return 1;
                }
            }
        }
        
        return 0;
    }
    
    public static int isNegativeWeightCycle(int n, int[][] edges) {
        ArrayList<Edge> graph[] = new ArrayList[n];
        createGraph(graph, n, edges);
        
        for(int i=0; i<n; i++){
            if(bellmanFord(graph, i)==1) return 1;
        }
        
        return 0;
    }
}