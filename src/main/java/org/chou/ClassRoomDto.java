package org.chou;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Axel
 * @version 1.0
 * @className ClassRoomDto
 * @description TODO
 * @date 2022/7/3 18:38
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassRoomDto {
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
