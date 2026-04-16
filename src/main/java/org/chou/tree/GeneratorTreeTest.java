package org.chou.tree;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.chou.Menu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author Chou
 * @Description TODO
 * @ClassName GeneratorTreeTest
 * @Date 2024/3/19 22:35
 * @Version 1.0
 **/
@Slf4j(topic = "c.GeneratorTreeTest")
public class GeneratorTreeTest {
	public static void main(String[] args) {
		//function1();
		//function2();
	}

	private static String getMonthStartDate(String startDate) {
		if (StringUtils.isBlank(startDate)){
			return null;
		}
		StringBuilder sb = new StringBuilder();
		String[] split = startDate.split(StrUtil.DASHED);
		for (int i = 0; i < split.length; i++) {
			if (i == split.length - 1) {
				sb.append("01");
				break;
			}
			sb.append(split[i]).append(StrUtil.DASHED);
		}
		return sb.toString();
	}

	private static String getMonthEndDate(String endDate) {
		if (StringUtils.isBlank(endDate)){
			return null;
		}
		StringBuilder sb = new StringBuilder();
		String[] split = endDate.split(StrUtil.DASHED);
		for (int i = 0; i < split.length; i++) {
			if (i == split.length - 1) {
				sb.append("30");
				break;
			}
			sb.append(split[i]).append(StrUtil.DASHED);
		}
		return sb.toString();
	}




	private static void function2() {
		List<Menu> menus = initData();
		List<Menu> levelOneMenu = menus.stream().filter((categoryEntity) ->
				categoryEntity.getPid() == 0
		).peek((menu) -> {
			//2.2找到每一个分类的子分类
			menu.setChildren(getChildren(menu, menus));
		}).sorted((menu1, menu2) -> {
			return (menu1.getId() == null ? 0 : menu1.getId()) - (menu2.getId() == null ? 0 : menu2.getId());
		}).collect(Collectors.toList());

		log.info("------------>{}",JSONUtil.toJsonStr(levelOneMenu));
	}

	private static List<Menu>  getChildren(Menu root, List<Menu> all) {
		return all.stream().filter(categoryEntity -> {
			return categoryEntity.getPid().equals(root.getId());
		}).peek(categoryEntity -> {
			//递归找子菜单
			List<Menu> children = getChildren(categoryEntity, all);
			categoryEntity.setChildren(children);
		}).sorted((menu1, menu2) -> {
			//排序
			return (menu1.getId() == null ? 0 : menu1.getId()) - (menu2.getId() == null ? 0 : menu2.getId());
		}).collect(Collectors.toList());
	}

	private static void function1() {
		List<Menu> menus = initData();
		List<Menu> parentList = menus.stream().filter(e -> e.getPid() == 0).collect(Collectors.toList());
		log.info("parentList >>> {}", JSONUtil.toJsonStr(parentList));
		List<Menu> resultList = new ArrayList<>();
		for (Menu menu : menus) {
			addChild(menu,menus);
			resultList.add(menu);
		}
		log.info(">>>>>>>> {}", JSONUtil.toJsonStr(parentList));
	}

	private static void addChild(Menu menu, List<Menu> menus) {
		List<Menu> menuChildList = menus.stream().filter(e -> e.getPid().equals(menu.getId())).collect(Collectors.toList());
		menu.setChildren(menuChildList);
		for (Menu child : menuChildList) {
			if (haveChildWbs(child, menus)) {
				addChild(child, menus);
			}
		}
		menu.setNumCount(menuChildList.stream().map(Menu::getNumCount).reduce(menu.getNumCount(),Integer::sum));
		//log.info("----------{}",menu.getId());

	}

	private static boolean haveChildWbs(Menu child, List<Menu> menus) {
		List<Menu> pageDTOS = menus.stream().filter(e -> child.getId()
				.equals(e.getPid())).collect(Collectors.toList());
		return CollectionUtils.isNotEmpty(pageDTOS);
	}

	public static List<Menu> initData(){
		List<Menu> menus = Arrays.asList(
				new Menu(1, "wbs1", 0,1),
				new Menu(2, "wbs1-1", 1,3),
				new Menu(3,"wbs2",0,5),
				new Menu(4,"wbs2-1",3,7),
				new Menu(5,"wbs2-1-1",4,1),
				new Menu(6,"wbs2-1-1-1",5,4),
				new Menu(7,"wbs3",0,0),
				new Menu(8,"wbs3-1",7,3),
				new Menu(9,"wbs3-2",7,5),
				new Menu(10,"wbs2-2",3,4),
				new Menu(11,"wbs2-3",3,6),
				new Menu(12,"wbs2-1-1-1-1",6,1)
		);
		return menus;
	}
}
