public class EjemploJoin {
    public static void main(String[] args) {

        // Creamos un hilo usando una expresión Lambda (una forma rápida de hacer un Runnable)
        Thread hiloTrabajador = new Thread(() -> {
            System.out.println("Hilo trabajador: Empezando a descargar un archivo pesado de internet...");
            try {
                // Simula que tarda 3 segundos (3000 milisegundos) en descargar
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println("El hilo fue interrumpido.");
            }
            System.out.println("Hilo trabajador: ¡Descarga completada con éxito!");
        });

        // Arrancamos el hilo de descarga
        hiloTrabajador.start();

        System.out.println("Main: Esperando a que el hilo trabajador termine para poder abrir el archivo...");

        try {
            // El método join() obliga al hilo principal (main) a congelarse aquí
            // y no pasará a la siguiente línea hasta que 'hiloTrabajador' termine.
            hiloTrabajador.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Esta línea SOLO se ejecutará cuando el hilo trabajador haya terminado por completo
        System.out.println("Main: ¡Archivo recibido! Procediendo a abrirlo en la pantalla.");
    }
}