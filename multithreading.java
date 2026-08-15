public class multithreading {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("Game Start");
        
        Thread thread1 = new Thread(new MyRunnable1("Ping"));
        thread1.start();

        Thread thread2 = new Thread(new MyRunnable1("Pong"));
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Game Over");

    }
}
