
public class Grafo {
   
    private int numVertices;
    private int[][] matriz;

    public Grafo(int[][] matriz) {
        this.numVertices = matriz.length;
        this.matriz = matriz;
    }

    // BFS usando tu cola
    public void bfs(int inicio) {
        boolean[] visitado = new boolean[numVertices];
        LinkedCola<Integer> cola = new LinkedCola<>();

        visitado[inicio] = true;
        cola.add(inicio);

        System.out.print("Recorrido BFS: ");
        while (!cola.isEmpty()) {
            int nodo = cola.poll();
            System.out.print((char)('A' + nodo) + " ");

            // vecinos en orden ascendente
            for (int j = 0; j < numVertices; j++) {
                if (matriz[nodo][j] == 1 && !visitado[j]) {
                    visitado[j] = true;
                    cola.add(j);
                }
            }
        }
        System.out.println();
    }

    // DFS recursivo
    public void dfs(int inicio) {
        boolean[] visitado = new boolean[numVertices];
        System.out.print("Recorrido DFS: ");
        dfsRecursivo(inicio, visitado);
        System.out.println();
    }

    private void dfsRecursivo(int nodo, boolean[] visitado) {
        visitado[nodo] = true;
        System.out.print((char)('A' + nodo) + " ");

        // vecinos en orden de columnas
        for (int j = 0; j < numVertices; j++) {
            if (matriz[nodo][j] == 1 && !visitado[j]) {
                dfsRecursivo(j, visitado);
            }
        }
    }
}
