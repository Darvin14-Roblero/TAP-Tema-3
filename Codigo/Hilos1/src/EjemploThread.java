// Definimos la clase que hereda de Thread
class MiHilo extends Thread {
    private String nombre;

    public MiHilo(String nombre) {
        this.nombre = nombre;
    }

    // El método run contiene el código que ejecutará el hilo en segundo plano
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(nombre + " - Contador: " + i);
            try {
                // Hacemos que el hilo se detenga por 500 milisegundos (medio segundo)
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(nombre + " fue interrumpido.");
            }
        }
        System.out.println(nombre + " ha terminado.");
    }
}

// Clase principal (debe llamarse exactamente igual que tu archivo .java)
public class EjemploThread {
    public static void main(String[] args) {
        // Creamos dos hilos independientes
        MiHilo hilo1 = new MiHilo("Hilo A");
        MiHilo hilo2 = new MiHilo("Hilo B");

        // Iniciamos ambos hilos simultáneamente
        hilo1.start();
        hilo2.start();

        System.out.println("¡El hilo principal (main) ha iniciado los subhilos!");
    }
}
