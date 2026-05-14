class ContadorFila implements Runnable {
    private String[] fila;
    private String palabraBuscada;
    private int conteo;
    private int numeroFila;
    public ContadorFila(String[] fila, String palabraBuscada, int numeroFila) {
        this.fila = fila;
        this.palabraBuscada = palabraBuscada;
        this.numeroFila = numeroFila;
        this.conteo = 0;
    }
    @Override
    public void run() {
        try {
            for (String elemento : fila) {
                if (elemento != null && elemento.equalsIgnoreCase(palabraBuscada)) {
                    conteo++;
                }
            }
            System.out.println("Hilo-" + numeroFila + " finalizado. Encontrados: " + conteo);
        } catch (Exception e) {
            System.err.println("Error en Hilo-" + numeroFila + ": " + e.getMessage());
        }
    }
    public int getConteo() {
        return conteo;
    }
}
public class BuscadorConcurrenteMatriz {
    public static void main(String[] args) {
        try {
            String[][] matriz = {
                    {"Java", "Python", "Java"},
                    {"C++",  "Java",   "Go"},
                    {"Java", "Rust",   "Java"}
            };
            String palabraBuscada = "Java";
            System.out.println("Iniciando búsqueda concurrente del término: \"" + palabraBuscada + "\"");
            int totalFilas = matriz.length;
            Thread[] hilos = new Thread[totalFilas];
            ContadorFila[] contadores = new ContadorFila[totalFilas];
            // Iniciamos los hilos
            for (int i = 0; i < totalFilas; i++) {
                contadores[i] = new ContadorFila(matriz[i], palabraBuscada, i);
                hilos[i] = new Thread(contadores[i]);
                hilos[i].start();
            }

            int resultadoTotal = 0;
            for (int i = 0; i < totalFilas; i++) {
                resultadoTotal += contadores[i].getConteo();
            }
            System.out.println("----------------------------------------------");
            System.out.println("Resultado Total: La palabra \"" + palabraBuscada
                    + "\" aparece " + resultadoTotal + " veces.");
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }
    }
}
