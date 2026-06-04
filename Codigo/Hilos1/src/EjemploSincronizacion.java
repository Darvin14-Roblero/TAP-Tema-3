// Clase que guarda un contador compartido
class Contador {
    private int cuenta = 0;

    // 'synchronized' crea un "candado". Si el Hilo 1 está usando este método,
    // el Hilo 2 tiene que esperar a que termine para poder entrar.
    public synchronized void incrementar() {
        cuenta++;
    }

    public int getCuenta() {
        return cuenta;
    }
}

public class EjemploSincronizacion {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();

        // El Hilo 1 intentará sumar 1,000 veces al contador
        Thread h1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                contador.incrementar();
            }
        });

        // El Hilo 2 también intentará sumar 1,000 veces al mismo contador
        Thread h2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                contador.incrementar();
            }
        });

        // Arrancamos ambos al mismo tiempo
        h1.start();
        h2.start();

        // Esperamos a que ambos terminen de sumar antes de ver el resultado
        h1.join();
        h2.join();

        // Como están bien sincronizados, el resultado siempre será exactamente 2000
        System.out.println("Cuenta final esperada (2000): " + contador.getCuenta());
    }
}