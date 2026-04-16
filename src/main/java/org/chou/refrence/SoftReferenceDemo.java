package org.chou.refrence;

import lombok.extern.slf4j.Slf4j;

import java.lang.ref.SoftReference;
import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className SoftReferenceDemo
 * @description 软引用 内存大小不够是 软引用对象会被回收
 * @date 2022/4/20 22:05
 */

@Slf4j
public class SoftReferenceDemo {

    public static void main(String[] args) {
        //内存不够用的时候，soft会被回收的情况，设置我们的内存大小：-Xms10m -Xmx10m
        SoftReference<MySoftObject> softReference = new SoftReference<>(new MySoftObject());

        System.gc();
        try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println("-----gc after内存够用: "+softReference.get());

        try
        {
            byte[] bytes = new byte[9 * 1024 * 1024];
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            System.out.println("-----gc after内存不够: "+softReference.get());
        }

    }


}

class MySoftObject{
    @Override
    protected void finalize() throws Throwable {
        System.out.println(Thread.currentThread().getName() + "---finalize method invoke----");
    }
}
