import java.util.*;

public class RedFibraOptica {
    private List<Arista> todasLasAristas = new ArrayList<>();
    private Set<String> todasLasCiudades = new HashSet<>();

    public void agregarRuta(String origen, String destino, double distancia, int dificultad) {
        if (distancia == 0) return;

        double tiempoCalculado = calcularTiempo(distancia, dificultad);

        todasLasAristas.add(new Arista(origen, destino, tiempoCalculado));
        todasLasCiudades.add(origen);
        todasLasCiudades.add(destino);
    }

    private double calcularTiempo(double distancia, int dificultad) {
        double vBase = 0;
        if (dificultad == 1) vBase = 3.0;
        else if (dificultad == 2) vBase = 6.0;
        else if (dificultad == 3) vBase = 8.0;

        double vReducida = vBase / 2.0;

        if (distancia <= 25.0) {
            return distancia / vReducida;
        } else {
            double tiempoInicio = 15.0 / vReducida;
            double tiempoFin = 10.0 / vReducida;
            double tiempoIntermedio = (distancia - 25.0) / vBase;
            return tiempoInicio + tiempoIntermedio + tiempoFin;
        }
    }

    private class UnionFind {
        private Map<String, String> padre = new HashMap<>();

        public void makeSet(String ciudad) {
            padre.put(ciudad, ciudad);
        }

        public String find(String ciudad) {
            if (!padre.get(ciudad).equals(ciudad)) {
                padre.put(ciudad, find(padre.get(ciudad)));
            }
            return padre.get(ciudad);
        }

        public void union(String ciudad1, String ciudad2) {
            String raiz1 = find(ciudad1);
            String raiz2 = find(ciudad2);
            if (!raiz1.equals(raiz2)) {
                padre.put(raiz1, raiz2);
            }
        }
    }

    public void calcularKruskal() {
        Collections.sort(todasLasAristas);
        List<Arista> redFinal = new ArrayList<>();
        double tiempoTotal = 0.0;

        UnionFind uf = new UnionFind();
        for (String ciudad : todasLasCiudades) {
            uf.makeSet(ciudad);
        }

        for (Arista arista : todasLasAristas) {
            if (!uf.find(arista.origen).equals(uf.find(arista.destino))) {
                uf.union(arista.origen, arista.destino);
                redFinal.add(arista);
                tiempoTotal += arista.tiempo;
            }
        }

        System.out.println("======================================================");
        System.out.println(" RED DE FIBRA ÓPTICA OPTIMIZADA (ALGORITMO DE KRUSKAL)");
        System.out.println("======================================================");
        for (Arista a : redFinal) {
            System.out.println(a);
        }
        System.out.println("------------------------------------------------------");
        System.out.printf("TIEMPO MÍNIMO TOTAL DE INSTALACIÓN: %.2f horas\n", tiempoTotal);
        System.out.println("======================================================");
    }
}