package org.chou.volatilejmm;

/**
 * @author Axel
 * @version 1.0
 * @className SingletonDemo
 * @description 双端检锁单例模式
 * @date 2022/4/14 22:33
 */

public class DoubleCheckSafeSingleton {

    // 加volatile防止重排序
    public static volatile DoubleCheckSafeSingleton singletonDemo = null;

    private DoubleCheckSafeSingleton(){}

    public static synchronized DoubleCheckSafeSingleton getInstance(){
        if(singletonDemo == null){
            synchronized (DoubleCheckSafeSingleton.class){
                if(singletonDemo == null){

                    singletonDemo  =  new DoubleCheckSafeSingleton();

                }
            }
        }
        return singletonDemo;
    }
}
