import java.util.concurrent.Semaphore;

public class Waiter {
    private final int eatingCapacity;
    private final Semaphore permission;

    public Waiter(int eatingCapacity) {
        this.eatingCapacity = eatingCapacity;
        this.permission = new Semaphore(eatingCapacity, true);
    }
    public void askPermission() throws InterruptedException {
        permission.acquire();
    }
    public void releasePermission() {
        permission.release();
    }
}
