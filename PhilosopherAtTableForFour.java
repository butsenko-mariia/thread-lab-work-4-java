public class PhilosopherAtTableForFour extends Philosopher {
    public PhilosopherAtTableForFour(int id, TableForFourPilosophers table, int eatingTimes, ThreadTraker tracker) {
        super(id, table, eatingTimes, tracker);
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= eatingTimes; i++) {
                think(i);
                System.out.println("Філософ " + id + " чекає поки максимум 3 філософе їстиме");
                ((TableForFourPilosophers) table).enterTable();
                acquireForks();
                eat(i);
                releaseForks();
                System.out.println("Філософ " + id + " повідомляє столу що місце зівльнилось");
                ((TableForFourPilosophers) table).leaveTable();
            }
        } catch (InterruptedException e) {
            System.out.println("Сталася помилка: " + e.getMessage());
        } finally {
            tracker.threadFinished();
        }
    }
}