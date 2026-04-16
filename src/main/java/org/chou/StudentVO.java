package org.chou;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

/**
 * @author Axel
 * @version 1.0
 * @className SutudentVO
 * @description 学生类
 * @date 2022/7/2 22:05
 */
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class StudentVO {

    /**
     * 学生id
     */
    private int id;
    /**
     * 学生姓名
     */
    private String studentName;
    /**
     * 学号
     */
    private String studentNumber;
    /**
     * 联系电话
     */
    private String phone;
    /**
     * 入班时间
     */
    private Date enterDate;

}
