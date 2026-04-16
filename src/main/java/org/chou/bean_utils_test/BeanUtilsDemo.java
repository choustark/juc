package org.chou.bean_utils_test;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.BeanUtils;
import org.chou.ClassRoom;
import org.chou.ClassRoomDto;
import org.chou.StudentDto;
import org.chou.StudentVO;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author Axel
 * @version 1.0
 * @className BeanUtilsDemo
 * @description BeanUtilDemo
 * @date 2022/7/2 22:04
 */

@Slf4j
public class BeanUtilsDemo {
    public static void main(String[] args) {
        StudentVO vo = getStudentVo();
        ClassRoom room = getClassRoom();
        ClassRoomDto roomDto = new ClassRoomDto();
        StudentDto dto = new StudentDto();
        List<StudentVO> studentVOList = new ArrayList<>();
        studentVOList.add(vo);
        List<StudentDto> studentDtos = new ArrayList<>();
        try {
            BeanUtils.copyProperties(dto,vo);
//            BeanUtils.copyProperties(roomDto,room);
//            BeanUtils.copyProperties(studentDtos,studentVOList);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e) {
            e.printStackTrace();
        }
        log.info("dto >>>>>>{}",dto);
        log.info("dto >>>>>>{}",roomDto);
        log.info("dto >>>>>>{}",studentDtos);

    }

    private static ClassRoom getClassRoom() {
        ClassRoom room = new ClassRoom();
        room.setId(1L);
        room.setName("102");
        List<StudentVO> vos = new ArrayList<>();
        StudentVO vo = new StudentVO();
        vo.setStudentNumber("123");
        vo.setPhone("12321312");
        vo.setId(1);
        vo.setEnterDate(new Date());
        vo.setStudentName("李四");
        vos.add(vo);
        room.setVos(vos);
        return room;
    }

    private static StudentVO getStudentVo() {
        StudentVO vo = new StudentVO();
        vo.setEnterDate(new Date());
        vo.setId(1);
        vo.setPhone("1231232131");
        vo.setStudentName("张三");
        vo.setStudentNumber("9527");
        return vo;
    }
}
