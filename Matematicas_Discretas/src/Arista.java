public class Arista implements Comparable<Arista> {
    String origen;
    String destino;
    double tiempo;

    public Arista(String origen, String destino, double tiempo) {
        this.origen = origen;
        this.destino = destino;
        this.tiempo = tiempo;
    }

    @Override
    public int compareTo(Arista otra) {
        return Double.compare(this.tiempo, otra.tiempo);
    }

    @Override
    public String toString() {
        return String.format("%-12s -> %-12s | Tiempo: %.2f horas", origen, destino, tiempo);
    }
}