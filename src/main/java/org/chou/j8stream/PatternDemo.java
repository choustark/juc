package org.chou.j8stream;

import java.lang.reflect.Field;

/**
 * @ClassName PatternDemo
 * @Description TODO
 * @Author Axel
 * @Date 2021/8/26 21:31
 * @Version 1.0
 */

/*public class PatternDemo {
    public static void main(String[] args) {
*//*        System.out.println(Pattern.matches("^\\d/\\d$", "0/3"));
        System.out.println(Pattern.matches("^\\d+$", "11111"));*//*
    }
}*/

class ChildClass extends ParentClass {
    public int age;
    public String name;

    static {

        System.out.println("ChildClass static");
    }

    {

        System.out.println("ChildClass block");
    }


    public ChildClass() {

        System.out.println("ChildClass constructor");
    }

    public static void main(String[] args) {

        System.out.println("ChildClass start main");

        try {

            Class classType = Class.forName("org.chou.j8stream.ChildClass", false,
                    ClassLoader.getSystemClassLoader());

            classType.newInstance();

            Field[] fields = classType.getFields();

            for (Field field : fields) {

                System.out.print(field.getName()+",");
            }

        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {

            e.printStackTrace();
        }
    }

}


class ParentClass {

    static {

        System.out.println("ParentClass static");
    }

    {System.out.println("ParentClass block");};

    public ParentClass() {
        System.out.println("ParentClass constructor");
    }

}
