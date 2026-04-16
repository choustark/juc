package org.chou;

import lombok.Data;

import java.util.List;

/**
 * @author : Zyy
 * @date : 2024年3月19日22:34:15
 **/
 
@Data
public class Menu {

    //id
    private Integer id;

    //菜单名
    private String name;

    //父节点id
    private Integer pid;

    //子节点信息
    private List<Menu> children;

	// 其他信息
	private Integer numCount;

	//无参构造
    public Menu() {}
    
    //带参构造
    public Menu(Integer id, String name, Integer pid,Integer numCount) {
        this.id = id;
        this.name = name;
        this.pid= pid;
		this.numCount = numCount;
    }

}
