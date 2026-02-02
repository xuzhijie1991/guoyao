package com.kingdee.eas.fi.gl.client;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
public class TestDemo {
	 
    public String toString(Calendar calendar, int total) {
    	SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy年MM月");
    	Date nowDate = calendar.getTime();
    	Calendar cal = Calendar.getInstance();
    	cal.add(Calendar.DATE, total);
    	Date endDate = cal.getTime();
        //把head添加进来并换行
        StringBuilder sb = new StringBuilder(head(calendar) + "\n");
        //获取当前是几号
        int today = calendar.get(Calendar.DAY_OF_MONTH);
        //设置为本月一号
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        //获取一号是周几
        int weekOfOne = calendar.get(Calendar.DAY_OF_WEEK);
        //在一号前添加前置空格，使一号显示在对应的星期头下方
        for (int i = Calendar.SUNDAY; i < weekOfOne; i++) {
            sb.append("    ");
        }
        //获取当前是几月
        int month = calendar.get(Calendar.MONTH);
        //循环中会对日期不断增加，当增加到下个月时就跳出循环
        String dataStr = "";
		String[] pbArr = new String[]{"休息", "早班", "晚班"};
//		for (int i = 1; i <= total; i++) {
//			instance.add(Calendar.DATE, 1);
//			dataStr = sdf.format(instance.getTime());
//			int ys = ((i - 1)/2)%3;
//			String result = pbArr[ys];
//			System.out.println(dataStr + ":" + result );
//		}
		int i = 0;
		int j = 1;
		while (calendar.getTime().before(endDate)) {
			
            //获取当前日期
            int day = calendar.get(Calendar.DAY_OF_MONTH);
            int actualMinimum = calendar.getActualMinimum(calendar.DATE);
            if (actualMinimum == day) {
            	sb.append("\n\n");
            	
            	sb.append("====================");
            	sb.append(sdf1.format(calendar.getTime()));
            	sb.append("====================\n");
            }
            //如果日期小于10，在前面加前导空格（填充补位的作用）
            if (day == 1) {
            	j = calendar.get(Calendar.DAY_OF_WEEK);
            	for (int temp = 1; temp < j; temp++) {
            		 sb.append("\t\t");
            	}
            } 
            if (day < 10) {
            	sb.append("" + day);
            } else {
                //如果日期大于等于10，说明是两位数的日期，无需添加空格
                sb.append(day);
            }
            //如果日期是当天，在后面添加星号和空格，表示当天的意思
            if (calendar.getTime().before(nowDate)) {
                sb.append("\t\t");
            } else {
                //如果日期不是当天，在后面添加制表符
                //开始排班
            	i++;
    			int ys = ((i - 1)/2)%3;
    			String result = pbArr[ys];
            	sb.append(result + "\t");
            }
            //获取当前是星期几
            int week = calendar.get(Calendar.DAY_OF_WEEK);
            //如果是星期六换行
            if (week == Calendar.SATURDAY) {
                sb.append("\n");
            }
            //把日期加1
            calendar.add(Calendar.DAY_OF_MONTH, 1);
            
        }
        return sb.toString();
    }
 
    /**
     * 日历头
     *
     * @return
     */
    private String head(Calendar calendar) {
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1;
        String yearOrMonth = year + "年" + month + "月";
        String weekTop = "日\t\t一\t\t二\t\t三\t\t四\t\t五\t\t六";
        return yearOrMonth + "\n" + weekTop;
    }
 
   
}
