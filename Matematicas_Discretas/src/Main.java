public class Main {
    public static void main(String[] args) {
        RedFibraOptica red = new RedFibraOptica();

        red.agregarRuta("Tulcan", "Ibarra", 126.3, 2);
        red.agregarRuta("Ibarra", "Quito", 113.3, 3);
        red.agregarRuta("Ibarra", "Esmeraldas", 296.0, 1);
        red.agregarRuta("Quito", "Latacunga", 108.1, 3);
        red.agregarRuta("Quito", "Esmeraldas", 255.0, 2);
        red.agregarRuta("Quito", "S. Domingo", 152.9, 1);
        red.agregarRuta("Latacunga", "Ambato", 42.5, 3);
        red.agregarRuta("Esmeraldas", "Manta", 357.7, 2);
        red.agregarRuta("Portoviejo", "Manta", 38.0, 3);
        red.agregarRuta("Ambato", "Guaranda", 99.9, 2);
        red.agregarRuta("Ambato", "Riobamba", 62.2, 3);
        red.agregarRuta("Guaranda", "Riobamba", 59.9, 2);
        red.agregarRuta("Riobamba", "Azogues", 242.1, 2);
        red.agregarRuta("Azogues", "Cuenca", 31.6, 3);
        red.agregarRuta("Guaranda", "Guayaquil", 172.8, 1);
        red.agregarRuta("Riobamba", "Guayaquil", 285.0, 1);
        red.agregarRuta("Cuenca", "Guayaquil", 196.0, 1);
        red.agregarRuta("Manta", "S. Domingo", 244.3, 2);
        red.agregarRuta("Manta", "Guayaquil", 198.1, 3);
        red.agregarRuta("S. Domingo", "Guayaquil", 282.3, 3);
        red.agregarRuta("Manta", "Salinas", 324.5, 3);
        red.agregarRuta("Guayaquil", "Salinas", 129.4, 1);
        red.agregarRuta("Guayaquil", "Machala", 181.8, 3);
        red.agregarRuta("Cuenca", "Machala", 230.9, 1);

        red.calcularArbolMinimo("Quito");
    }
}