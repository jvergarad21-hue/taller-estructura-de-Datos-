import java.util.*;

class Arista implements Comparable<Arista> {
    int origen, destino, peso;

    Arista(int o, int d, int p) {
        origen = o;
        destino = d;
        peso = p;
    }

    public int compareTo(Arista otra) {
        return this.peso - otra.peso;
    }
}

public class Kruskal {
    private int[] padre, rango;
    private int ciclosEvitados = 0;

    public Kruskal(int n) {
        padre = new int[n];
        rango = new int[n];
        for (int i = 0; i < n; i++)
            padre[i] = i;
    }

    private int find(int x) {
        if (padre[x] != x)
            padre[x] = find(padre[x]);
        return padre[x];
    }

    private boolean union(int x, int y) {
        int rx = find(x), ry = find(y);
        if (rx == ry) {
            ciclosEvitados++;
            return false;
        } 
        if (rango[rx] < rango[ry])
            padre[rx] = ry;
        else if (rango[rx] > rango[ry])
            padre[ry] = rx;
        else {
            padre[ry] = rx;
            rango[rx]++;
        }
        return true;
    }

    public void kruskal(List<Arista> aristas, int n) {
        Collections.sort(aristas);
        List<Arista> mst = new ArrayList<>();
        int costo = 0;

        for (Arista a : aristas) {
            if (union(a.origen, a.destino)) {
                mst.add(a);
                costo += a.peso;
            }
        }

      
        if (mst.size() != n - 1) {
            System.out.println("El grafo no tiene Árbol de Expansión Mínima (no es conexo).");
            return;
        }

        System.out.println("Aristas del MST:");
        for (Arista a : mst)
            System.out.println(a.origen + " - " + a.destino + " Peso: " + a.peso);
        System.out.println("Costo total del MST: " + costo);
        System.out.println("Ciclos evitados: " + ciclosEvitados);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de vértices: ");
        int n = sc.nextInt();
        System.out.print("Ingrese el número de aristas: ");
        int m = sc.nextInt();

        List<Arista> aristas = new ArrayList<>();
        Random rand = new Random();

        System.out.println("Ingrese las aristas (origen destino):");
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            int peso = rand.nextInt(9) + 1; 
            aristas.add(new Arista(u, v, peso));
        }

        Kruskal k = new Kruskal(n);
        k.kruskal(aristas, n);

        sc.close();
    }
}
