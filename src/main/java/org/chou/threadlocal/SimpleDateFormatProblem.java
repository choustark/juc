package org.chou.threadlocal;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author Axel
 * @version 1.0
 * @className SimpleDateFormatP
 * @description SimpleDateFormat 线程不安全问题
 * @date 2022/3/30 23:21
 */

public class SimpleDateFormatProblem {

    public static SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static Date parseDate(String dateTime) throws ParseException {
      return  sformat.parse(dateTime);
    }

    public static Date threadLocalParseDate(String dateStr) throws ParseException {
       ThreadLocal<SimpleDateFormat> formatThreadLocal = ThreadLocal.withInitial(()-> {return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");});
       return formatThreadLocal.get().parse(dateStr);
    }

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            new Thread(()->{
                try {
                    System.out.println(SimpleDateFormatProblem.parseDate("2022-4-1 22:42:59"));
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }).start();
        }

        /*for (int i = 0; i < 5; i++) {
            new Thread(()->{
                try {
                    System.out.println(SimpleDateFormatProblem.threadLocalParseDate("2022-4-1 22:59:38"));
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }).start();
        }*/
    }
}
