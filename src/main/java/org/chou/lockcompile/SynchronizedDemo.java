package org.chou.lockcompile;

/**
 * @author Axel
 * @version 1.0
 * @className SynchronizedDemo
 * @description synchronize 关键字编译
 * @date 2022/3/23 22:06
 */

public class SynchronizedDemo {

   static Object monitor = new Object();
    public static void main(String[] args) throws InterruptedException {
        synchronized (monitor){
            System.out.println("--------");
        }
    }
}
