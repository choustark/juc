package org.chou;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Axel
 * @version 1.0
 * @className StudentDto
 * @description TODO
 * @date 2022/7/2 22:14
 */
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class StudentDto {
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
     * 所属社团id
     */
    private String orgId;
    /**
     * 社团路径
     */
    private String fullPath;
    /**
     * 联系电话
     */
    private String phone;
    /**
     * 入班时间
     */
    private Date enterDate;
    /**
     * 创建时间
     */
    private Date createDate;


    public List<String> initOrgPath(int loopNum){
        List<String> strins = new ArrayList<>();
        StringBuilder builder = new StringBuilder();
        for (int i = 1; i <= loopNum; i++) {
            String all = UUID.randomUUID().toString().replaceAll("-", "");
            log.info("UUID.randomUUID() >>>>>>>>>>>>>>>>> {}",all);
            strins.add(all);
            builder.append(all);
            if(i != loopNum){
                builder.append("/");
            }else {
                break;
            }

        }

        this.fullPath=builder.toString();
        return strins;
    }
}
