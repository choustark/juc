package org.chou.lockcompile;

import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className DeadLockDemo
 * @description 死锁
 * @date 2022/4/1 23:29
 */

public class DeadLockDemo {

    public final static Object monitorA = new Object();
    public final static Object monitorB = new Object();

    public static void main(String[] args) {
        // 线程A 持有A锁想去获取B 锁
        new Thread(()->{
            synchronized (monitorA){
                System.out.println("--------------");
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                B();
            }
        },"A").start();

        // 线程B 持有B 锁想去获取A 锁
        new Thread(()->{
            synchronized (monitorB){
                System.out.println("==============");
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                A();
            }
        },"B").start();
    }

    public static void A(){
        synchronized (monitorA){
            System.out.println("这是持有A锁的方法");
        }
    }

    public static void B(){
        synchronized (monitorB){
            System.out.println("这是持有B锁的方法");
        }
    }
}
