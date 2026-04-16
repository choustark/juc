package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className Test3
 * @description 测试sleep方法
 * @date 2021/12/11 21:39
 */

@Slf4j(topic = "c.Test3")
public class Test3 {
    public static void main(String[] args) {
        Thread t1 = new Thread("t1") {
            @Override
            public void run() {
                try {
                    TimeUnit.SECONDS.sleep(2);
                    log.info("run function t1 state {}",getState().name());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        t1.start();
        log.info("t1 state {}",t1.getState());
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        log.debug("t1 state{} ", t1.getState());
    }

}
