package ru.baskakov.threadsclass;

public class SynchronizedBlockCounter implements SiteVisitCounter {
    private Integer counter = 0;
    private Object monitor = new Object();

    @Override
    public void incrementVisitCounter() {
        synchronized (monitor) {
            try {
                counter++;
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public int getVisitCounter() {
        return counter;
    }
}
