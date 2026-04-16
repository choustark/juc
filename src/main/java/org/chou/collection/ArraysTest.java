package org.chou.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author Chou
 * @Description TODO
 * @ClassName ArraysTest
 * @Date 2023/10/29 23:32
 * @Version 1.0
 **/
public class ArraysTest {

	public static void main(String[] args) {
		/**
		 *     @SafeVarargs
		 *     @SuppressWarnings("varargs")
		 *     public static <T> List<T> asList(T... a) {
		 *         return new ArrayList<>(a);
		 *     }
		 * 上面的ArrayList Arrays 类中的一个内部类并不是java.utils 中的ArrayList。这个类虽然是继承了AbstractList 但是没有实现add 和 remove
		 * 方法导致的。
		 */

		List<Integer> asList = Arrays.asList(1, 2, 4, 6);
		List<String> strings = new ArrayList<>();
		strings.add("1");
		strings.add("2");
		strings.add("3");
		strings.add("4");
		List<Integer> integerList = strings.stream().map(Integer::valueOf).collect(Collectors.toList());
		for (Integer e : asList) {
			if (integerList.contains(e)) {
				asList.add(integerList.get(0));
			}
		}
	}

}
