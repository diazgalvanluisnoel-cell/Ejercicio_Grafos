
public class Principal {
    
    public static void main(String [] args){
    
         // Instancia del  grafo 
        Grafo grafo = new Grafo(6);

        // Construcción del grafo
        grafo.agregarArista(0, 5); // A → F
        grafo.agregarArista(0, 2); // A → C
        grafo.agregarArista(0, 1); // A → B
        grafo.agregarArista(1, 2); // B → C
        grafo.agregarArista(2, 3); // C → D
        grafo.agregarArista(3, 5); // D → F
        grafo.agregarArista(4, 5); // E → F
        grafo.agregarArista(4, 3); // E → D
        grafo.agregarArista(5, 0); // F → A

        // Casos de prueba
        System.out.println("=== Caso 1: BFS desde A ===");
        grafo.bfs(0); 
        System.out.println();
        
        System.out.println("=== Caso 2: DFS desde A ===");
        grafo.dfs(0); 
        System.out.println();
        
        System.out.println("=== Caso 3: BFS desde E ===");
        grafo.bfs(4); 
        System.out.println();
        
        System.out.println("=== Caso 4: DFS desde E ===");
        grafo.dfs(4); 
        System.out.println();
    
    
    
    }
}
