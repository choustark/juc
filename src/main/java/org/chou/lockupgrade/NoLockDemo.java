package org.chou.lockupgrade;

import org.openjdk.jol.info.ClassLayout;

/**
 * @author Axel
 * @version 1.0
 * @className NoLockDemo
 * @description 无锁
 * @date 2022/5/14 19:13
 */

public class NoLockDemo {
    public static void main(String[] args) {
        Object obj = new Object();
        System.out.println("10进制hash码："+obj.hashCode());
//        System.out.println("16进制hash码："+Integer.toHexString(obj.hashCode()));
        System.out.println("2进制hash码："+Integer.toBinaryString(obj.hashCode()));

        System.out.println( ClassLayout.parseInstance(obj).toPrintable());

    }
}
