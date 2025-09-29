import java.util.*;

public class GrafoMST {
    private static final int V = 10, E = 15, MAX_WEIGHT = 20;
    private final int[][] matriz = new int[V][V];
    private final String[] vertices = new String[V];
    private final Map<String, Integer> map = new HashMap<>();

    void crearGrafo() {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.println("Ingrese los " + V + " vértices:");
        for (int i = 0; i < V; i++) {
            vertices[i] = sc.next();
            map.put(vertices[i].toLowerCase(), i);
        }

        System.out.println("\nIngrese " + E + " aristas (origen destino):");
        for (int k = 0; k < E; ) {
            String u = sc.next().toLowerCase(), v = sc.next().toLowerCase();
            Integer a = map.get(u), b = map.get(v);
            if (a == null || b == null || a.equals(b) || matriz[a][b] != 0) {
                System.out.println("⚠️ Arista inválida, intente otra.");
                continue;
            }
            int peso = 1 + r.nextInt(MAX_WEIGHT);
            matriz[a][b] = matriz[b][a] = peso;
            System.out.println("✅ " + vertices[a] + "-" + vertices[b] + " peso " + peso);
            k++;
        }
    }

    int prim() {
        int[] key = new int[V]; Arrays.fill(key, Integer.MAX_VALUE); key[0] = 0;
        boolean[] inMST = new boolean[V];
        for (int i = 0; i < V - 1; i++) {
            int u = -1;
            for (int j = 0; j < V; j++) if (!inMST[j] && (u == -1 || key[j] < key[u])) u = j;
            inMST[u] = true;
            for (int v = 0; v < V; v++)
                if (matriz[u][v] != 0 && !inMST[v] && matriz[u][v] < key[v])
                    key[v] = matriz[u][v];
        }
        return Arrays.stream(key).sum();
    }

    int kruskal() {
        List<int[]> edges = new ArrayList<>();
        for (int i = 0; i < V; i++)
            for (int j = i + 1; j < V; j++)
                if (matriz[i][j] != 0) edges.add(new int[]{i, j, matriz[i][j]});

        edges.sort(Comparator.comparingInt(e -> e[2]));
        int[] parent = new int[V]; for (int i = 0; i < V; i++) parent[i] = i;
        int costo = 0, count = 0;

        for (int[] e : edges) {
            int u = find(parent, e[0]), v = find(parent, e[1]);
            if (u != v) {
                parent[u] = v;
                costo += e[2];
                if (++count == V - 1) break;
            }
        }
        return costo;
    }

    int find(int[] p, int x) { return p[x] == x ? x : (p[x] = find(p, p[x])); }

    public static void main(String[] args) {
        GrafoMST g = new GrafoMST();
        g.crearGrafo();

        System.out.println("\nMatriz de adyacencia:");
        for (int[] fila : g.matriz) {
            for (int v : fila) System.out.print(v + "\t");
            System.out.println();
        }

        int prim = g.prim(), kruskal = g.kruskal();
        System.out.println("\nCosto MST con Prim: " + prim);
        System.out.println("Costo MST con Kruskal: " + kruskal);
        System.out.println("¿Coinciden? " + (prim == kruskal));
    }
}
