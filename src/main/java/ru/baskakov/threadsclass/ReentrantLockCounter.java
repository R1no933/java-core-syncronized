package ru.baskakov.threadsclass;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockCounter implements SiteVisitCounter {
    private int counter = 0;
    private static final ReentrantLock lock = new ReentrantLock();


    @Override
    public void incrementVisitCounter() {
        lock.lock();
        try {
            counter++;
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int getVisitCounter() {
        return counter;
    }
}
