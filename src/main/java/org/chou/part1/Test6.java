package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Axel
 * @version 1.0
 * @className Test6
 * @description join(long n) 方法测试
 * @date 2021/12/12 20:39
 */

@Slf4j(topic = "c.Test6")
public class Test6 {
    static int i = 10;
    public static void main(String[] args) {
        testJoin();
    }

    public static void testJoin(){
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                log.info("start t1 run()...");
                try {
                    Thread.sleep(1000);
                    i = 20;
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                log.info("end t1 run()...");
            }
        }, "t1");
        t1.start();
        try {
//            t1.join(1500);
            t1.join(500);
            log.debug("t1 status is {}",t1.getState());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        log.debug("i value is：{}",i);

    }
}
