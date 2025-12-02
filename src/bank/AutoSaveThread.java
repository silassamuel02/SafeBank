package bank;

public class AutoSaveThread extends Thread {
    private Bank bank;
    private volatile boolean running = true;
    private long intervalMillis;

    public AutoSaveThread(Bank bank, long intervalMillis) {
        this.bank = bank;
        this.intervalMillis = intervalMillis;
        setDaemon(true);
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(intervalMillis);
                bank.autoSave();
            } catch (InterruptedException e) {
                running = false;
            }
        }
    }

    public void terminate() {
        running = false;
        interrupt();
    }
}
