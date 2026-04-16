package org.chou.features;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className CompletableFutureDemo
 * @description java 8 新特性completableFuture 的使用
 * @date 2022/3/14 21:27
 */

@Slf4j(topic = "c.CompletableFutureDemo")
public class CompletableFutureDemo {
    public static void main(String[] args) {
        log.info(">>>>>start");
        //thenApplyASync();
        //thenApplySync();
        //exceptionfuture();
        CompletableFuture.runAsync(() -> {
            int i = 1 + 1;
            log.info("runAsync result >>>>>>>>>>>{}", i);
        }).thenApply(t -> {
            log.info(">>>>>>>>>>>>>> {}", t);
            return t;
        });
    }

    private static void exceptionfuture() {
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return 3;
        }).thenApply(t->{
            // 串行并有返回值
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            int num = 10/0;
            return 9+t;
        }).handle((f,e)->{
            log.error("happen error {}",e);
            return f;
        }).thenApply(t->{
            return t+1;
        }).exceptionally(e->{
            return null;
        });
        log.info(">>>>>>>> return result");
        Integer join = future.join();
        log.info(">>>>>>>{}",join);
    }

    private static void thenApplySync() {
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return 3;
        }).thenApply(t->{
            // 串行并有返回值
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return 9+t;
        });
        log.info(">>>>>>>> return result");
        Integer join = future.join();
        log.info(">>>>>>>{}",join);
    }

    private static void thenApplyASync() {
        CompletableFuture<Integer> completableFuture = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return 5;
        }).thenApplyAsync(t->{
            // 异步执行有返回值
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return t+1;
        });
        log.info(">>>>>>>> return result");
        Integer join = completableFuture.join();
        log.info(">>>>>>>{}",join);
    }
}
