public class PhilosopherAskingWaiter extends Philosopher {
    private Waiter waiter;

    public PhilosopherAskingWaiter(int id, Table table, int eatingTimes, Waiter waiter, ThreadTraker tracker) {
        super(id, table, eatingTimes, tracker);
        this.rightFork = id;
        this.leftFork = (id + 1) % 5;
        this.waiter = waiter;
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= eatingTimes; i++) {
                think(i);
                System.out.println("Філософ " + id + " питає офіціанта дозволу поїсти");
                waiter.askPermission();
                acquireForks();
                eat(i);
                releaseForks();
                System.out.println("Філософ " + id + " повідомляє офіціанта що вже поїв");
                waiter.releasePermission();
            }
        } catch (InterruptedException e) {
            System.out.println("Сталася помилка: " + e.getMessage());
        } finally {
            tracker.threadFinished();
        }
    }
}