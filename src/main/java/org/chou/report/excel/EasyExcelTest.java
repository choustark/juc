package org.chou.report.excel;

import cn.hutool.core.date.DateUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.merge.OnceAbsoluteMergeStrategy;
import org.chou.report.excel.merge.EasyExcelCustomCellWriteHandler;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author Chou
 * @version 1.0
 * @description TODO
 * @className EasyExcelTest
 * @date 2024/3/25 14:19
 **/

public class EasyExcelTest {
	public static void main(String[] args) {
		String fileName =  TestFileUtil.getPath() + "dynamicHeadWrite" + System.currentTimeMillis() + ".xlsx";
		EasyExcel.write(fileName)
				.registerWriteHandler(new EasyExcelCustomCellWriteHandler())

				.registerWriteHandler(new OnceAbsoluteMergeStrategy(0,1,0,0))
				.registerWriteHandler(new OnceAbsoluteMergeStrategy(0,1,1,1))
				.registerWriteHandler(new OnceAbsoluteMergeStrategy(0,1,2,2))

				.registerWriteHandler(new OnceAbsoluteMergeStrategy(0,0,3,7))
				.registerWriteHandler(new OnceAbsoluteMergeStrategy(0,0,8,15))
				.registerWriteHandler(new OnceAbsoluteMergeStrategy(0,0,16,23))
				// 这里放入动态头
				.head(head()).sheet("模板")
				// 当然这里数据也可以用 List<List<String>> 去传入
				.doWrite(data());
	}

	private static List<DemoData> data() {
		List<DemoData> list = new ArrayList<DemoData>();
		for (int i = 0; i < 10; i++) {
			DemoData data = new DemoData();
			data.setWbsName("wbs" + i);
			data.setStartTime("wbs" + i + DateUtil.format(new Date(),"yyyy-MM-hh MM:dd:ss"));
			data.setCalculateTime(i % 2 == 0 ? "不可核算" : "可核算");
			data.setString("字符串" + i);
			data.setDate(new Date());
			data.setDoubleData(0.56);
			list.add(data);
		}
		return list;
	}
	private static List<List<String>> head() {
		List<List<String>> list = new ArrayList<>();

		List<String> head0 = new ArrayList<>();
		head0.add("wbs名称" + System.currentTimeMillis());

		List<String> head1 = new ArrayList<>();
		head1.add("起止时间" + System.currentTimeMillis());

		List<String> head2 = new ArrayList<>();
		head2.add("核算状态" + System.currentTimeMillis());



		list.add(head0);
		list.add(head1);
		list.add(head2);
		/*list.add(head3);
		list.add(head4);
		list.add(head5);*/
		return list;
	}
}
