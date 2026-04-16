package org.chou.lockupgrade;

import org.openjdk.jol.info.ClassLayout;

/**
 * @author Axel
 * @version 1.0
 * @className BiasLockDemo
 * @description  偏向锁
 * @date 2022/5/14 22:29
 */

public class BiasLockDemo {
    public static void main(String[] args) {
        Object o = new Object();

        new Thread(() -> {
            synchronized (o){
                System.out.println(ClassLayout.parseInstance(o).toPrintable());
            }
        },"t1").start();

    }
}
