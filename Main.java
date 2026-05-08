import java.util.concurrent.Semaphore;

public class Main {
    public static int philosophersNumber = 5;
    public static int forksNumber = 5;
    public static int eatingTimes = 10;
    public static int eatingCapacity = 2;
    public static int repeatNum = 15;


    public static void main(String[] args) {
        for (int i = 1; i <= repeatNum; i++) {
            System.out.println("--------------------------------Спосіб перший. Повтор номер " + i + " --------------------------------");
            firstSolution();
        }

        for (int i = 1; i <= repeatNum; i++) {
            System.out.println("--------------------------------Спосіб другий. Повтор номер " + i + " --------------------------------");
            secondSolution();
        }

        for (int i = 1; i <= repeatNum; i++) {
            System.out.println("--------------------------------Спосіб третій. номер " + i + " --------------------------------");
            thirdSolution();
        }
    }

    public static void firstSolution() {
        System.out.println("Перший спосіб - заміни виделок у одного з філософа");
        Table table = new Table(forksNumber);
        ThreadTraker tracker = new ThreadTraker(philosophersNumber);

        for (int i = 0; i < philosophersNumber; i++) {
            new Philosopher(i, table, eatingTimes, tracker).start();
        }
        try {
            tracker.waitUntilFinished();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void secondSolution() {
        System.out.println("Другий спосіб - можливість одночасно пообідати двом філософам");
        Table table = new Table(forksNumber);
        Waiter waiter = new Waiter(eatingCapacity);
        ThreadTraker tracker = new ThreadTraker(philosophersNumber);

        for (int i = 0; i < philosophersNumber; i++) {
            new PhilosopherAskingWaiter(i, table, eatingTimes, waiter, tracker).start();
        }
        try {
            tracker.waitUntilFinished();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void thirdSolution() {
        System.out.println("Третій спосіб -лише чотири філософи можуть взяти вилку");
        TableForFourPilosophers table = new TableForFourPilosophers(forksNumber, philosophersNumber - 1);
        ThreadTraker tracker = new ThreadTraker(philosophersNumber);

        for (int i = 0; i < philosophersNumber; i++) {
            new PhilosopherAtTableForFour(i, table, eatingTimes, tracker).start();
        }
        try {
            tracker.waitUntilFinished();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}