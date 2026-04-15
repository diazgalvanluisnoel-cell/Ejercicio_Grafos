
public class Principal {
    
    public static void main(String [] args){
    
           int[][] matriz = {
            {0,1,1,1,0,0,0}, // A
            {1,0,0,0,1,0,1}, // B
            {1,0,0,0,0,1,0}, // C
            {1,0,0,0,0,0,1}, // D
            {0,1,0,0,0,1,1}, // E
            {0,0,1,0,1,0,1}, // F
            {0,1,0,1,1,1,0}  // G
        };

        Grafo grafo = new Grafo(matriz);

        System.out.println("=== BFS desde A ===");
        grafo.bfs(0);
        System.out.println();
     
        System.out.println("=== DFS desde A ===");
        grafo.dfs(0);
        System.out.println();
        
        System.out.println("=== BFS desde E ===");
        grafo.bfs(4);
        System.out.println();
        
        System.out.println("=== DFS desde E ===");
        grafo.dfs(4);
        System.out.println();
    }

        
    
    }

