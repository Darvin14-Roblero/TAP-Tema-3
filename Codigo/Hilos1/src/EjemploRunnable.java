// 1. Definimos una tarea implementando la interfaz Runnable
class MiTarea implements Runnable {
    private String tareaNombre;

    public MiTarea(String tareaNombre) {
        this.tareaNombre = tareaNombre;
    }

    // Aquí va el código que correrá en segundo plano
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Ejecutando " + tareaNombre + " en el paso " + i);
            try {
                // El hilo se duerme por 400 milisegundos
                Thread.sleep(400);
            } catch (InterruptedException e) {
                System.out.println(tareaNombre + " fue interrumpida.");
            }
        }
        System.out.println("¡" + tareaNombre + " ha finalizado con éxito!");
    }
}

// Clase principal
public class EjemploRunnable {
    public static void main(String[] args) {
        // 2. Creamos los objetos de las tareas
        MiTarea tarea1 = new MiTarea("Descarga de Archivo");
        MiTarea tarea2 = new MiTarea("Procesamiento de Imagen");

        // 3. Pasamos las tareas a los constructores de la clase Thread
        Thread t1 = new Thread(tarea1);
        Thread t2 = new Thread(tarea2);

        // 4. Arrancamos los hilos
        t1.start();
        t2.start();

        System.out.println("--- Hilos Runnable Iniciados ---");
    }
}