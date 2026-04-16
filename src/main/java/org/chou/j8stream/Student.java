package org.chou.j8stream;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @ClassName Student
 * @Description TODO
 * @Author Axel
 * @Date 2021/8/21 21:31
 * @Version 1.0
 */

@Data
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class Student {
    private Integer id;
    private String name;
}
