import java.util.*;

public class DijkstraCamino {
    private int[][] grafo;
    private int n;

    public DijkstraCamino(int n) {
        this.n = n;
        grafo = new int[n][n];
    }

    public void agregarArista(int u, int v) {
        int peso = new Random().nextInt(9) + 1;
        grafo[u][v] = grafo[v][u] = peso;
    }

    public void dijkstra(int origen, int destino) {
        int[] dist = new int[n], parent = new int[n];
        boolean[] vis = new boolean[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[origen] = 0;

        for (int c = 0; c < n - 1; c++) {
            int u = -1, min = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++)
                if (!vis[i] && dist[i] < min) {
                    min = dist[i];
                    u = i;
                }
            if (u == -1)
                break;
            vis[u] = true;

            for (int v = 0; v < n; v++)
                if (grafo[u][v] > 0 && !vis[v] && dist[u] + grafo[u][v] < dist[v]) {
                    dist[v] = dist[u] + grafo[u][v];
                    parent[v] = u;
                }
        }

        if (dist[destino] == Integer.MAX_VALUE) {
            System.out.println("No hay ruta posible entre los vértices");
            return;
        }

        // reconstruir camino con parent[]
        List<Integer> ruta = new ArrayList<>();
        for (int v = destino; v != -1; v = parent[v])
            ruta.add(v);
        Collections.reverse(ruta);

        // imprimir con letras (A, B, C...)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ruta.size(); i++) {
            sb.append((char) ('A' + ruta.get(i)));
            if (i < ruta.size() - 1)
                sb.append(" → ");
        }

        System.out.println(sb + " (costo " + dist[destino] + ")");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de vértices: ");
        int n = sc.nextInt();
        System.out.print("Ingrese el número de aristas: ");
        int m = sc.nextInt();

        DijkstraCamino g = new DijkstraCamino(n);
        System.out.println("Ingrese las aristas (origen destino):");
        for (int i = 0; i < m; i++)
            g.agregarArista(sc.nextInt(), sc.nextInt());

        System.out.print("Ingrese vértice origen (0-" + (n - 1) + "): ");
        int origen = sc.nextInt();
        System.out.print("Ingrese vértice destino (0-" + (n - 1) + "): ");
        int destino = sc.nextInt();

        g.dijkstra(origen, destino);
        sc.close();
    }
}
