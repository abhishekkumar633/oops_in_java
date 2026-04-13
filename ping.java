import java.util.Random;

class PingThread extends Thread {
    public void run() {
        Random rand = new Random();
        while (true) {
            int spaces = rand.nextInt(40); // Random spaces (0–39)
            System.out.println(" ".repeat(spaces) + "Ping");
            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                System.out.println("Ping interrupted");
                break;
            }
        }
    }
}

class PongThread extends Thread {
    public void run() {
        Random rand = new Random();
        while (true) {
            int spaces = rand.nextInt(40); // Random spaces (0–39)
            System.out.println(" ".repeat(spaces) + "PONG");
            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                System.out.println("PONG interrupted");
                break;
            }
        }
    }
}

 class Ping {
    public static void main(String[] args) {
        PingThread ping = new PingThread();
        PongThread pong = new PongThread();

        ping.start();
        pong.start();
    }
}
