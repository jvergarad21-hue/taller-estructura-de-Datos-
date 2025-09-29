import java.util.*;

public class PrimNoCompleto {
    private int[][] grafo;
    private int n;

    public PrimNoCompleto(int n) {
        this.n = n;
        grafo = new int[n][n];
    }

    public void agregarArista(int u, int v) {
        int peso = new Random().nextInt(9) + 1;
        grafo[u][v] = grafo[v][u] = peso;
    }

    private void dfs(int nodo, boolean[] vis) {
        vis[nodo] = true;
        for (int i = 0; i < n; i++)
            if (grafo[nodo][i] != 0 && !vis[i])
                dfs(i, vis);
    }

    private boolean esConexo() {
        boolean[] vis = new boolean[n];
        dfs(0, vis);
        for (boolean v : vis)
            if (!v)
                return false;
        return true;
    }

    public void primMST() {
        if (!esConexo()) {
            System.out.println("El grafo no tiene árbol de expansión mínima");
            return;
        }
        int[] clave = new int[n], padre = new int[n];
        boolean[] mst = new boolean[n];
        Arrays.fill(clave, Integer.MAX_VALUE);
        clave[0] = 0;
        padre[0] = -1;
        for (int c = 0; c < n - 1; c++) {
            int u = -1, min = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++)
                if (!mst[i] && clave[i] < min) {
                    min = clave[i];
                    u = i;
                }
            mst[u] = true;
            for (int v = 0; v < n; v++)
                if (grafo[u][v] != 0 && !mst[v] && grafo[u][v] < clave[v]) {
                    clave[v] = grafo[u][v];
                    padre[v] = u;
                }
        }
        int costo = 0;
        System.out.println("Aristas del MST:");
        for (int i = 1; i < n; i++) {
            System.out.println(padre[i] + " - " + i + " Peso: " + grafo[i][padre[i]]);
            costo += grafo[i][padre[i]];
        }
        System.out.println("Costo total del MST: " + costo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el número de vértices: ");
        int n = sc.nextInt();
        System.out.print("Ingrese el número de aristas: ");
        int m = sc.nextInt();
        PrimNoCompleto g = new PrimNoCompleto(n);
        System.out.println("Ingrese las aristas (origen destino):");
        for (int i = 0; i < m; i++)
            g.agregarArista(sc.nextInt(), sc.nextInt());
        g.primMST();
        sc.close();
    }
}
