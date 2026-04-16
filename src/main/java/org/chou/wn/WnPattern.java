package org.chou.wn;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Axel
 * @version 1.0
 * @className WnPattern
 * @description 多线程同步模式-交替输出循序输出
 * @date 2022/5/29 10:17
 */

@Slf4j(topic = "WnPattern")
public class WnPattern {
    // 锁对象
    public final static Object monitor = new Object();
    // 标识其他线程是否运行过
    public static boolean t2Runed = false;

    public static void main(String[] args) {
        //sequencePrint();
    }

    private static void sequencePrint() {
        Thread t1 = new Thread(() -> {
            System.out.println(Thread.currentThread().getName()+"开始执行...");
            synchronized (monitor) {
                while (!t2Runed) {
                    try {
                        monitor.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                log.info("print number---> 1");
            }
        },"t1");

        Thread t2 = new Thread(() -> {
            System.out.println(Thread.currentThread().getName()+"开始执行...");
            synchronized (monitor) {
                    log.info("print number---> 2");
                    t2Runed = true;
                    monitor.notify();
            }
        },"t2");

        t1.start();
        t2.start();
    }

}
