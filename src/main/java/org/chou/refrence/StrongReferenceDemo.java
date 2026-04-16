package org.chou.refrence;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className StrongReferenceDemo
 * @description 强引用
 * @date 2022/4/20 21:51
 */

@Slf4j
public class StrongReferenceDemo {
    public static void main(String[] args) {
        MyStrongObject myObject = new MyStrongObject();
        System.out.println("gc before---" + myObject);
        System.gc();
        myObject = null;
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("gc after---" + myObject);

    }


}
class MyStrongObject {
    @Override
    protected void finalize() throws Throwable {
        System.out.println(Thread.currentThread().getName() + "---finalize method invoke----");
    }
}
