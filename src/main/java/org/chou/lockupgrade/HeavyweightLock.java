package org.chou.lockupgrade;

import org.openjdk.jol.info.ClassLayout;

/**
 * @author Axel
 * @version 1.0
 * @className HeavyweightLock
 * @description 重量级锁
 * @date 2022/5/15 0:33
 */

public class HeavyweightLock {

    public static void main(String[] args) {
        Object object = new Object();
        new Thread(()->{
            synchronized (object){
                System.out.println(ClassLayout.parseInstance(object).toPrintable());
            }
        },"t1").start();

        new Thread(()->{
            synchronized (object){
                System.out.println(ClassLayout.parseInstance(object).toPrintable());
            }
        },"t2").start();
    }
}
