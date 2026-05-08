import java.util.Random;

public class Philosopher extends Thread {
    protected Table table;
    protected int leftFork, rightFork, id, eatingTimes;
    protected final ThreadTraker tracker;
    public Philosopher(int id, Table table, int eatingTimes,  ThreadTraker tracker) {

        this.id = id;
        this.table = table;
        this.eatingTimes = eatingTimes;
        this.tracker = tracker;

        if (id == 4) {
            rightFork = (id + 1) % 5;
            leftFork = id;
        }
        else{
            rightFork = id;
            leftFork = (id + 1) % 5;
        }
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= eatingTimes; i++) {
                think(i);
                acquireForks();
                eat(i);
                releaseForks();
            }
        } catch (InterruptedException e) {
            System.out.println("Сталася помилка: " + e.getMessage());
        } finally {
            tracker.threadFinished();
        }
    }

    protected void think(int i) throws InterruptedException {
        System.out.println("Філософ " + id + " думає " + i + " раз");
        Thread.sleep(new Random().nextInt(400) + 100);
    }
    protected void acquireForks() {
        table.getFork(rightFork);
        table.getFork(leftFork);
    }
    protected void eat(int i) throws InterruptedException {
        System.out.println("Філософ " + id + " їсть " + i + " раз");
        Thread.sleep(new Random().nextInt(300) + 100);
    }
    protected void releaseForks() {
        table.putFork(leftFork);
        table.putFork(rightFork);
    }

}