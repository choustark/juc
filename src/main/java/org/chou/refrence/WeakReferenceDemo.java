package org.chou.refrence;

import lombok.extern.slf4j.Slf4j;

import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className WeakReferenceDemo
 * @description 弱引用 即当gc，系统就会回收改对象占用的内存
 * @date 2022/4/20 22:11
 */

@Slf4j
public class WeakReferenceDemo {

    public static void main(String[] args) {
        WeakReference<MyWeakObject> reference = new WeakReference<>(new MyWeakObject());
        System.out.println("-----gc before内存够用: "+ reference.get());
        System.gc();
        try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println("-----gc after内存够用："+reference.get());
    }
}
class MyWeakObject{

    @Override
    protected void finalize() throws Throwable {
        System.out.println("---- finalize method invoker---");
    }
}
