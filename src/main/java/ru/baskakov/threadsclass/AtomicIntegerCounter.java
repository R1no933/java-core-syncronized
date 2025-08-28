package ru.baskakov.threadsclass;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerCounter implements SiteVisitCounter {
    AtomicInteger counter = new AtomicInteger(0);

    @Override
    public void incrementVisitCounter() {
        try {
            counter.getAndIncrement();
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public int getVisitCounter() {
        return counter.get();
    }
}
