package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Axel
 * @version 1.0
 * @className Test4
 * @description 设置代码优先级
 * @date 2021/12/12 10:59
 */

@Slf4j(topic = "c.Test4")
public class Test4 {

    public static void main(String[] args) {
        Thread t1 = new Thread(new Runnable() {
            int count = 0;

            @Override
            public void run() {
                for (; ; ) {
                    System.out.println("t1 print count：" + count++);
                }
            }
        }, "t1");
        Thread t2 = new Thread(new Runnable() {
            int count = 0;

            @Override
            public void run() {
                for (; ; ) {
                    // 线程2 让出执行权
                    //Thread.yield();
                    System.out.println("t2 print count：-----------" + count++);
                }
            }
        }, "t2");
        // 设置线程的执行的优先级等级
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        // 开始执行
        t1.start();
        t2.start();
    }
}
