package org.chou.j8stream;

/**
 * @author Axel
 * @version 1.0
 * @className StringTest
 * @description TODO
 * @date 2022/7/14 23:53
 */

public class StringTest {
    public static void main(String[] args) {
        String s1 = new String("程序员");
        String s2 = s1.intern();
        String s3 ="程序员";

        System.out.println(s1 == s2);
        System.out.println(s3 == s2);

        String str1 = "str";

        String str2 = "ing";

        String str3 = "str" + "ing";

        String str4 = str1 + str2;
        String str5 = "string";
        System.out.println(str3 == str4);
        System.out.println(str3 == str5);
        System.out.println(str4 == str5);
    }
}
