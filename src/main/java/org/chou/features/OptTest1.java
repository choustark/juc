package org.chou.features;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

/**
 * @ClassName OptTest1
 * @Description TODO
 * @Author Axel
 * @Date 2021/7/5 17:52
 * @Version 1.0
 */

public class OptTest1 {

    public static void main(String[] args) {
        Student student = new Student(1,"问题");
        //Optional<Student> student1 = Optional.of(student);
        Optional<Student> optional = Optional.ofNullable(student);
        Student student1 = Optional.ofNullable(student).get();
        if(optional.isPresent()){

        }
        System.out.println(optional);
        System.out.println(student1);
    }

}

@Data
@AllArgsConstructor
@NoArgsConstructor
class Student{
    private Integer id;
    private String name;

}
