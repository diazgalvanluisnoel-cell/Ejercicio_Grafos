
public class Grafo {
   
    private int numVertices;
    private ListaEnlazada<Integer>[] listaAdyacencia;

    // Constructor
    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        listaAdyacencia = new ListaEnlazada[numVertices];
        for (int i = 0; i < numVertices; i++) {
            listaAdyacencia[i] = new ListaEnlazada<>();
        }
    }

    // Agregar arista dirigida
    public void agregarArista(int origen, int destino) {
        listaAdyacencia[origen].add(destino);
    }

    // BFS usando tu LinkedCola
    public void bfs(int inicio) {
        boolean[] visitado = new boolean[numVertices];
        LinkedCola<Integer> cola = new LinkedCola<>();

        visitado[inicio] = true;
        cola.add(inicio);

        System.out.print("Recorrido BFS: ");
        while (!cola.isEmpty()) {
            int nodo = cola.poll();
            System.out.print((char)('A' + nodo) + " ");

            Node<Integer> temp = listaAdyacencia[nodo].getCabeza();
            while (temp != null) {
                int vecino = temp.getInfo();
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
                temp = temp.getNext();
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

        Node<Integer> temp = listaAdyacencia[nodo].getCabeza();
        while (temp != null) {
            int vecino = temp.getInfo();
            if (!visitado[vecino]) {
                dfsRecursivo(vecino, visitado);
            }
            temp = temp.getNext();
        }
    }
}
