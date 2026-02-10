package pingpong;

public class PingPong {

    // Prima classe che estende Thread
    static class Ping extends Thread {
        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                try {
                    // Simuliamo il tempo di attesa tra un messaggio e l'altro
                    Thread.sleep(500); // 500 millisecondi
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    // buona pratica: ripristinare lo stato di interruzione
                    Thread.currentThread().interrupt();
                    return;
                }

                // Stampa il messaggio "Ping"
                System.out.println("Ping");
            }
        }
    }

    // Seconda classe che estende Thread
    static class Pong extends Thread {
        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                try {
                    // Simuliamo il tempo di attesa tra un messaggio e l'altro
                    Thread.sleep(500); // 500 millisecondi
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    Thread.currentThread().interrupt();
                    return;
                }

                // Stampa il messaggio "Pong"
                System.out.println("Pong");
            }
        }
    }

    public static void main(String[] args) {
        // Creazione degli oggetti thread
        Ping ping = new Ping();
        Pong pong = new Pong();

        // Avvio dei thread stampa non alternata ma decisa dal sistema operativo
        ping.start();
        pong.start();
    }
}
