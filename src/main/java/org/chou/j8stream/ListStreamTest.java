package org.chou.j8stream;

import lombok.extern.slf4j.Slf4j;
import org.chou.StudentDto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author Axel
 * @version 1.0
 * @className ListStreamTest
 * @description TODO
 * @date 2022/7/14 22:19
 */

@Slf4j
public class ListStreamTest {
    public static void main(String[] args) {
        StudentDto dto = new StudentDto();
        List<String> orgPath = dto.initOrgPath(4);

        List<StudentDto> stus = new ArrayList<>();
        StudentDto studentDto = new StudentDto();
        List<String> strings = studentDto.initOrgPath(4);
        studentDto.setId(1);
        studentDto.setStudentName("张三");
        studentDto.setEnterDate(new Date());
        studentDto.setCreateDate(new Date());
        studentDto.setStudentNumber("001");
        studentDto.setOrgId(strings.get(strings.size()-1));
        studentDto.setPhone("0797-5385917");
        stus.add(studentDto);
        boolean b = strings.stream().anyMatch(s -> studentDto.getFullPath().contains(s));
        boolean b2 = strings.stream().anyMatch(s -> orgPath.contains(s));
        log.info("print stus is >>>>>>>>>>>>>>> {}",stus);
        log.info("anyMatch() is True ?：{}",b);
        log.info("anyMatch() is True ?：{}",b2);

    }
}
