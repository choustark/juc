package org.chou.j8stream;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName StudentHandler
 * @Description TODO
 * @Author Axel
 * @Date 2021/8/21 22:23
 * @Version 1.0
 */

public class StudentHandler {
    public static List<Student> initData(){
        List<Student> students = new ArrayList<>();
        Student student = new Student(1, "aa");
        Student student1 = new Student(2, "bb");
        Student student2 = new Student(3, "cc");
        Student student3 = new Student(4, "dd");
        Student student4 = new Student(5, "ee");
        students.add(student);
        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);

        return students;
    }

    public static void streamHandler(){
        List<Student> students = initData();
        students.stream().map(e->e.getId() == 1);

    }
}
