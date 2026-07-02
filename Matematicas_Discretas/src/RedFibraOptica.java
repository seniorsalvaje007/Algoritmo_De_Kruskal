import java.util.*;

public class RedFibraOptica {
    private Map<String, List<Arista>> grafo = new HashMap<>();

    public void agregarRuta(String origen, String destino, double distancia, int dificultad) {
        if (distancia == 0) return;

        double tiempoCalculado = calcularTiempo(distancia, dificultad);

        grafo.putIfAbsent(origen, new ArrayList<>());
        grafo.putIfAbsent(destino, new ArrayList<>());

        grafo.get(origen).add(new Arista(origen, destino, tiempoCalculado));
        grafo.get(destino).add(new Arista(destino, origen, tiempoCalculado));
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

    public void calcularArbolMinimo(String ciudadInicio) {
        Set<String> visitadas = new HashSet<>();
        PriorityQueue<Arista> colaPrioridad = new PriorityQueue<>();
        List<Arista> redFinal = new ArrayList<>();
        double tiempoTotal = 0.0;

        visitadas.add(ciudadInicio);

        if (grafo.containsKey(ciudadInicio)) {
            colaPrioridad.addAll(grafo.get(ciudadInicio));
        }

        while (!colaPrioridad.isEmpty()) {
            Arista aristaActual = colaPrioridad.poll();

            if (!visitadas.contains(aristaActual.destino)) {
                visitadas.add(aristaActual.destino);
                redFinal.add(aristaActual);
                tiempoTotal += aristaActual.tiempo;

                for (Arista nuevaConexion : grafo.get(aristaActual.destino)) {
                    if (!visitadas.contains(nuevaConexion.destino)) {
                        colaPrioridad.add(nuevaConexion);
                    }
                }
            }
        }

        System.out.println("RED DE FIBRA ÓPTICA OPTIMIZADA (ALGORITMO DE PRIM)");

        for (Arista a : redFinal) {
            System.out.println(a);
        }
        System.out.println("\n---------------------------------------------------");
        System.out.printf("TIEMPO MÍNIMO TOTAL DE INSTALACIÓN: %.2f horas\n", tiempoTotal);
        System.out.println("===================================================");
    }
}