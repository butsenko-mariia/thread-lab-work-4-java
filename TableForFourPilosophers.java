import java.util.concurrent.Semaphore;

public class TableForFourPilosophers extends Table{
    private final Semaphore roomCapacity;

    public TableForFourPilosophers(int forksNumber, int roomCapacity) {
        super(forksNumber);
        this.roomCapacity = new Semaphore(roomCapacity);
    }

    public void enterTable() {
        try {
            roomCapacity.acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void leaveTable() {
        roomCapacity.release();
    }
}
