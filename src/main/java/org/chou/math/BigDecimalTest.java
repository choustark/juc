package org.chou.math;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

/**
 * @Author Chou
 * @Description TODO
 * @ClassName BigDecimalTest
 * @Date 2024/3/19 17:05
 * @Version 1.0
 **/
@Slf4j(topic = "bigDecimalTest")
public class BigDecimalTest {
	public static void main(String[] args) {
		//sum();
		// 创建一个 BigDecimal 对象
		BigDecimal number = new BigDecimal("0.123456");

		// 乘以 100%
		BigDecimal result = number.multiply(BigDecimal.ONE);
		BigDecimal bigDecimal1 = new BigDecimal("5000");
		BigDecimal bigDecimal2 = new BigDecimal("10000");
		BigDecimal multiply = bigDecimal1.divide(bigDecimal2,2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
		System.out.println(">>>>>>>: "+multiply);

		// 输出结果
		System.out.println("Original number: " + number);
		System.out.println("Number multiplied by 100%: " + result);
	}

	private static void sum() {
		ArrayList<BigDecimal> nums = new ArrayList<>();
		nums.add(new BigDecimal("1"));
		nums.add(new BigDecimal("3"));
		nums.add(new BigDecimal("6"));
		nums.add(new BigDecimal("12"));
		nums.add(new BigDecimal("10"));
		BigDecimal decimal = nums.stream().reduce(null, BigDecimal::add);
		System.out.println(decimal);
	}
}
