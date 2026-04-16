package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Axel
 * @version 1.0
 * @className Test8
 * @description 测试interrupt 打断正常线程
 * @date 2021/12/12 21:16
 */

@Slf4j(topic = "c.Test8")
public class Test8 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            int i = 0;
            log.debug("start t1 run() ...");
            for (; ; ) {
                boolean interrupted = Thread.currentThread().isInterrupted();
                if(interrupted){
                    log.debug("current is interrupt....");
                    break;
                }
                System.out.println("t1 print " + i++);
            }
        }, "t1");
        t1.start();
        log.debug("interrupt");
        t1.interrupt();
        log.debug("t1 interrupt state：{}",t1.isInterrupted());
    }
}
