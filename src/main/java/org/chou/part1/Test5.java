package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Axel
 * @version 1.0
 * @className Test5
 * @description Thread join() 方法
 * @date 2021/12/12 17:46
 */

@Slf4j
public class Test5 {
    static int r = 0;
    public static void main(String[] args) {
//        testResult();
        testResult1();
    }
    public static void testResult(){
        log.info("开始执行testResult()逻辑");
        Thread t1 = new Thread(() -> {
            log.debug("开始执行t1 线程run() 逻辑");
            try {
                Thread.sleep(1);
                r = 10;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.debug("结束执行t1 线程run()");
        }, "t1");

        t1.start();
        /*try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }*/
        log.debug("r结果为：{}",r);
        log.info("结束 testResult()");
    }

    public static void testResult1(){
        log.info("开始执行testResult()逻辑");
        Thread t1 = new Thread(() -> {
            log.debug("开始执行t1 线程run() 逻辑");
            try {
                Thread.sleep(1);
                r = 10;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.debug("结束执行t1 线程run()");
        }, "t1");

        t1.start();
        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        log.debug("r结果为：{}",r);
        log.info("结束 testResult()");
    }
}
