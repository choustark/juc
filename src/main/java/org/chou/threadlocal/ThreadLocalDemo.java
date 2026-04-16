package org.chou.threadlocal;

/**
 * @author Axel
 * @version 1.0
 * @className ThreadLocalDemo
 * @description TODO
 * @date 2022/3/29 22:42
 */




public class ThreadLocalDemo {
    public static void main(String[] args) {
        House house = new House();

        new Thread(()->{
            house.saleHouse();
            Integer integer1 = House.threadLocal.get();
            System.out.println("t1 sale house："+integer1);
        },"t1").start();


        new Thread(()->{
            for (int i = 0; i < 9; i++) {
                house.saleHouse();
            }
            Integer integer2 = House.threadLocal.get();
            System.out.println("t2 sale house："+integer2);
        },"t2").start();

        new Thread(()->{
            for (int i = 0; i < 5; i++) {
                house.saleHouse();
            }
            Integer integer3 = House.threadLocal.get();
            System.out.println("t3 sale house："+integer3);
        },"t3").start();

        new Thread(()->{
            for (int i = 0; i < 1; i++) {
                house.saleHouse();
            }
            Integer integer4 = House.threadLocal.get();
            System.out.println("t4 sale house："+integer4);
        },"t4").start();

        System.out.println(Thread.currentThread().getName()+"sale house："+House.threadLocal.get());



    }


}

class House{
    public int i = 0;
    public static final ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(()->1);

    public void saleHouse(){
        Integer integer = threadLocal.get();
        integer++;
        threadLocal.set(integer);
    }
}

