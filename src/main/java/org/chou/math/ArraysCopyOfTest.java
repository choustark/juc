package org.chou.math;

import java.util.Arrays;

/**
 * @author by Axel
 * @since 2024/6/5 下午2:46
 */
public class ArraysCopyOfTest {
    public static void main(String[] args) {
        int[] a = new int[3];
        a[0] = 0;
        a[1] = 1;
        a[2] = 2;
        int[] b = Arrays.copyOf(a, 10);
        System.out.println("b.length"+b.length);
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);
        }
    }
}
