package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.locks.LockSupport;

/**
 * @author Axel
 * @version 1.0
 * @className Test7
 * @description interrupt 方法测试
 * @date 2021/12/12 21:10
 */

@Slf4j(topic = "c.Test7")
public class Test7 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            log.debug("start t1 run()...");
            try {
                Thread.sleep(1000); // sleep() wait() join() 方法被打断后会清楚打断标记
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.info("end t1 run()...");
        }, "t1");
        t1.start();
        LockSupport.park();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        t1.interrupt();
        log.debug("t1 interrupt state: {}",t1.isInterrupted());
    }

}
