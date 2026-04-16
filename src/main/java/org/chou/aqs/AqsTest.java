package org.chou.aqs;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.locks.ReentrantLock;

/**
 * @author by chou
 * @since 2025/5/24 22:46
 */
@Slf4j(topic = "AqsTest")
public class AqsTest {

    private static volatile int number;
    private final static ReentrantLock lock = new ReentrantLock(false);

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread threadA = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                lock.lock();
                try {
                    counter.increment();
                } finally {
                    lock.unlock();
                }
                number++;
            }
            log.info("thread-A 执行完成..... count >>>>{}",counter.getCount());
        }, "Thread-A");

        Thread threadB = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                lock.lock();
                try {
                    counter.increment();
                } finally {
                    lock.unlock();
                }
                number++;
            }
            log.info("thread-B 执行完成.....count >>>>{}",counter.getCount());
        }, "Thread-B");

        Thread threadC = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                lock.lock();
                try {
                    counter.increment();
                } finally {
                    lock.unlock();
                }
                number++;
            }
            log.info("thread-C 执行完成.....count >>>>{}",counter.getCount());
        }, "Thread-C");

        threadA.start();
        threadB.start();
        threadC.start();

        threadA.join();
        threadB.join();
        threadC.join();

        log.info("count >>>>> {}", counter.getCount());
        log.info("number >>>>> {}", number);
    }
}
