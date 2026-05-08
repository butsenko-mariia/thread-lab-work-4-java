public class ThreadTraker {
    private int activeThreads;

    public ThreadTraker(int activeThreads) {
        this.activeThreads = activeThreads;
    }

    public synchronized void threadFinished() {
        activeThreads--;

        if (activeThreads == 0) {
            this.notifyAll();
        }
    }

    public synchronized void waitUntilFinished() throws InterruptedException {
        while (activeThreads > 0) {
            this.wait();
        }
    }
}