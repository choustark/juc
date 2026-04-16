package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Axel
 * @version 1.0
 * @className Test10
 * @description java api 线程的六种状态
 * @date 2021/12/19 15:37
 */

@Slf4j(topic = "c.Test10")
public class Test10 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            log.debug("new Thread");// NEW
        }, "t1");

        Thread t2 = new Thread(() -> {
            while (true){
            }
        }, "t2");
        t2.start();

        Thread t3 = new Thread(() -> {
            log.debug("running...");
        }, "t3");
        t3.start();

        Thread t4 = new Thread(() -> {
            synchronized (Test10.class){
                try {
                    Thread.sleep(1000000);  // TIMED_WAITING
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "t4");
        t4.start();

        Thread t5 = new Thread(() -> {
            try {
                t2.join();              // WAITING
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "t5");
        t5.start();

        Thread t6 = new Thread(() -> {

            synchronized (Test10.class){
                try {
                    Thread.sleep(1000000);  // BLOCKED
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "t6");
        t6.start();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        log.debug("t1 state：{}",t1.getState());
        log.debug("t2 state：{}",t2.getState());
        log.debug("t3 state：{}",t3.getState());
        log.debug("t4 state：{}",t4.getState());
        log.debug("t5 state：{}",t5.getState());
        log.debug("t6 state：{}",t6.getState());
    }
}
