package org.chou;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

/**
 * @author Axel
 * @version 1.0
 * @className ClassRoom
 * @description 教室类
 * @date 2022/7/2 22:06
 */
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ClassRoom {
    /**
     * 教室id
     */
    private Long id;
    /**
     * 教室名称
     */
    private String name;
    /**
     * 教室里的学员集合
     */
    private List<StudentVO> vos;

}
