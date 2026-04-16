package org.chou.threadpool.forkjoin;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

/**
 * @author by Axel
 * @since 2024/6/4 下午12:27
 */
@Slf4j
public class ForkJoinTest {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ForkJoinPool pool = new ForkJoinPool();
        SumTask sumTask = new SumTask(1, 10000);
        pool.submit(sumTask);
        log.info("final result >>>>> {}", sumTask.get());

    }

    static final class SumTask extends RecursiveTask<Integer> {
        private static final long serialVersionUID = -4799388918088418807L;
        final int start;
        final int end;

        public SumTask(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        protected Integer compute() {
            // 如果计算量小于1000 那么分配一个线程执行if中的代码块，并返回执行结果
            if (end - start < 1000) {
                log.info(String.format("%s开始执行...%s-%s", Thread.currentThread().getName(), end, start));
                int sum = 0;
                for (int i = start; i <= end; i++) {
                    sum += i;
                }
                return sum;
            }
            // 如果计算量大于1000，那么拆分为两个任务
            SumTask task1 = new SumTask(start, (start + end) / 2);
            SumTask task2 = new SumTask((start + end) / 2 + 1, end);
            // 执行任务
            task1.fork();
            task2.fork();
            return task1.join() + task2.join();
        }
    }
}
