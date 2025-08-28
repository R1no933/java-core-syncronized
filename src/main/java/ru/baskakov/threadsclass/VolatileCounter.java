package ru.baskakov.threadsclass;

public class VolatileCounter implements SiteVisitCounter {
    private volatile int counter = 0;

    @Override
    public void incrementVisitCounter() {
        try {
            counter++;
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public int getVisitCounter() {
        return counter;
    }
}
