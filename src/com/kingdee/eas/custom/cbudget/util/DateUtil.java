/*     */ package com.kingdee.eas.custom.cbudget.util;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Timestamp;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Calendar;
import java.util.Date;
/*     */ import java.util.GregorianCalendar;
import java.util.List;
/*     */ 
/*     */ public class DateUtil {
/*     */   public static Date convert2Date(String dateStr, String format) {
/*  14 */     SimpleDateFormat simple = new SimpleDateFormat(format);
/*     */     try {
/*  16 */       simple.setLenient(false);
/*  17 */       return simple.parse(dateStr);
/*  18 */     } catch (Exception e) {
/*  19 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String convert2String(Date date, String format) {
/*  24 */     SimpleDateFormat formater = new SimpleDateFormat(format);
/*     */     try {
/*  26 */       return formater.format(date);
/*  27 */     } catch (Exception e) {
/*  28 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Timestamp convertSqlTime(Date date) {
/*  33 */     Timestamp timestamp = new Timestamp(date.getTime());
/*  34 */     return timestamp;
/*     */   }
/*     */   
/*     */   public static java.sql.Date convertSqlDate(Date date) {
/*  38 */     java.sql.Date Datetamp = new java.sql.Date(date.getTime());
/*  39 */     return Datetamp;
/*     */   }
/*     */   
/*     */   public static String getCurrentDate(String format) {
/*  43 */     return (new SimpleDateFormat(format)).format(new Date());
/*     */   }
/*     */   
/*     */   public static String getStrDate(Date date, String format) {
/*  47 */     return (new SimpleDateFormat(format)).format(date);
/*     */   }
/*     */ 
/*     */   
/*     */   public static long getTimestamp() {
/*  52 */     return System.currentTimeMillis();
/*     */   }
/*     */   
/*     */   public static int getDaysOfMonth(int year, int month) {
/*  56 */     Calendar calendar = Calendar.getInstance();
/*  57 */     calendar.set(year, month - 1, 1);
/*  58 */     return calendar.getActualMaximum(5);
/*     */   }
/*     */   
/*     */   public static int getYear(Date date) {
/*  62 */     Calendar calendar = Calendar.getInstance();
/*  63 */     calendar.setTime(date);
/*  64 */     return calendar.get(1);
/*     */   }
/*     */   
/*     */   public static int getMonth(Date date) {
/*  68 */     Calendar calendar = Calendar.getInstance();
/*  69 */     calendar.setTime(date);
/*  70 */     return calendar.get(2) + 1;
/*     */   }
/*     */   
/*     */   public static int getDay(Date date) {
/*  74 */     Calendar calendar = Calendar.getInstance();
/*  75 */     calendar.setTime(date);
/*  76 */     return calendar.get(5);
/*     */   }
/*     */   
/*     */   public static int getHour(Date date) {
/*  80 */     Calendar calendar = Calendar.getInstance();
/*  81 */     calendar.setTime(date);
/*  82 */     return calendar.get(10);
/*     */   }
/*     */   
/*     */   public static int getMinute(Date date) {
/*  86 */     Calendar calendar = Calendar.getInstance();
/*  87 */     calendar.setTime(date);
/*  88 */     return calendar.get(12);
/*     */   }
/*     */   
/*     */   public static int getSecond(Date date) {
/*  92 */     Calendar calendar = Calendar.getInstance();
/*  93 */     calendar.setTime(date);
/*  94 */     return calendar.get(13);
/*     */   }
/*     */   
/*     */   public static int getWeekDay(Date date) {
/*  98 */     Calendar calendar = Calendar.getInstance();
/*  99 */     calendar.setTime(date);
/* 100 */     int dayOfWeek = calendar.get(7);
/* 101 */     return dayOfWeek - 1;
/*     */   }
/*     */   
/*     */   public static int getMaxWeekNumOfYear(int year) {
/* 105 */     Calendar c = new GregorianCalendar();
/* 106 */     c.set(year, 11, 31, 23, 59, 59);
/* 107 */     return getWeekNumOfYear(c.getTime());
/*     */   }
/*     */   
/*     */   public static int getWeekNumOfYear(Date date) {
/* 111 */     Calendar c = new GregorianCalendar();
/* 112 */     c.setFirstDayOfWeek(2);
/* 113 */     c.setMinimalDaysInFirstWeek(7);
/* 114 */     c.setTime(date);
/* 115 */     return c.get(3);
/*     */   }
/*     */   
/*     */   public static Date getFirstDayOfWeek(Date date) {
/* 119 */     Calendar c = new GregorianCalendar();
/* 120 */     c.setFirstDayOfWeek(2);
/* 121 */     c.setTime(date);
/* 122 */     c.set(7, c.getFirstDayOfWeek());
/* 123 */     return c.getTime();
/*     */   }
/*     */   
/*     */   public static Date getLastDayOfWeek(Date date) {
/* 127 */     Calendar c = new GregorianCalendar();
/* 128 */     c.setFirstDayOfWeek(2);
/* 129 */     c.setTime(date);
/* 130 */     c.set(7, c.getFirstDayOfWeek() + 6);
/* 131 */     return c.getTime();
/*     */   }
/*     */   
/*     */   public static Date getFirstDayOfWeek(int year, int week) {
/* 135 */     Calendar calFirst = Calendar.getInstance();
/* 136 */     calFirst.set(year, 0, 7);
/* 137 */     Date firstDate = getFirstDayOfWeek(calFirst.getTime());
/*     */     
/* 139 */     Calendar firstDateCal = Calendar.getInstance();
/* 140 */     firstDateCal.setTime(firstDate);
/*     */     
/* 142 */     Calendar c = new GregorianCalendar();
/* 143 */     c.set(1, year);
/* 144 */     c.set(2, 0);
/* 145 */     c.set(5, firstDateCal.get(5));
/*     */     
/* 147 */     Calendar cal = (GregorianCalendar)c.clone();
/* 148 */     cal.add(5, (week - 1) * 7);
/* 149 */     firstDate = getFirstDayOfWeek(cal.getTime());
/*     */     
/* 151 */     return firstDate;
/*     */   }
/*     */   
/*     */   public static Date getLastDayOfWeek(int year, int week) {
/* 155 */     Calendar calLast = Calendar.getInstance();
/* 156 */     calLast.set(year, 0, 7);
/* 157 */     Date firstDate = getLastDayOfWeek(calLast.getTime());
/*     */     
/* 159 */     Calendar firstDateCal = Calendar.getInstance();
/* 160 */     firstDateCal.setTime(firstDate);
/*     */     
/* 162 */     Calendar c = new GregorianCalendar();
/* 163 */     c.set(1, year);
/* 164 */     c.set(2, 0);
/* 165 */     c.set(5, firstDateCal.get(5));
/*     */     
/* 167 */     Calendar cal = (GregorianCalendar)c.clone();
/* 168 */     cal.add(5, (week - 1) * 7);
/* 169 */     Date lastDate = getLastDayOfWeek(cal.getTime());
/*     */     
/* 171 */     return lastDate;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Date add(Date date, int calendarField, int amount) {
/* 176 */     if (date == null) {
/* 177 */       throw new IllegalArgumentException("The date must not be null");
/*     */     }
/* 179 */     Calendar c = Calendar.getInstance();
/* 180 */     c.setTime(date);
/* 181 */     c.add(calendarField, amount);
/* 182 */     return c.getTime();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Date addYears(Date date, int amount) {
/* 187 */     return add(date, 1, amount);
/*     */   }
/*     */   
/*     */   public static Date addMonths(Date date, int amount) {
/* 191 */     return add(date, 2, amount);
/*     */   }
/*     */   
/*     */   public static Date addWeeks(Date date, int amount) {
/* 195 */     return add(date, 3, amount);
/*     */   }
/*     */   
/*     */   public static Date addDays(Date date, int amount) {
/* 199 */     return add(date, 5, amount);
/*     */   }
/*     */   
/*     */   public static Date addHours(Date date, int amount) {
/* 203 */     return add(date, 11, amount);
/*     */   }
/*     */   
/*     */   public static Date addMinutes(Date date, int amount) {
/* 207 */     return add(date, 12, amount);
/*     */   }
/*     */   
/*     */   public static Date addSeconds(Date date, int amount) {
/* 211 */     return add(date, 13, amount);
/*     */   }
/*     */   
/*     */   public static Date addMilliseconds(Date date, int amount) {
/* 215 */     return add(date, 14, amount);
/*     */   }
/*     */   
/*     */   public static long diffTimes(Date before, Date after) {
/* 219 */     return after.getTime() - before.getTime();
/*     */   }
/*     */   
/*     */   public static long diffSecond(Date before, Date after) {
/* 223 */     return (after.getTime() - before.getTime()) / 1000L;
/*     */   }
/*     */   
/*     */   public static int diffMinute(Date before, Date after) {
/* 227 */     return (int)(after.getTime() - before.getTime()) / 1000 / 60;
/*     */   }
/*     */   
/*     */   public static int diffHour(Date before, Date after) {
/* 231 */     return (int)(after.getTime() - before.getTime()) / 1000 / 60 / 60;
/*     */   }
/*     */   
/*     */   public static int diffDay(Date before, Date after) {
/* 235 */     return Integer.parseInt(String.valueOf((after.getTime() - before.getTime()) / 86400000L));
/*     */   }
/*     */   
/*     */   public static int diffMonth(Date before, Date after) {
/* 239 */     int monthAll = 0;
/* 240 */     int yearsX = diffYear(before, after);
/* 241 */     Calendar c1 = Calendar.getInstance();
/* 242 */     Calendar c2 = Calendar.getInstance();
/* 243 */     c1.setTime(before);
/* 244 */     c2.setTime(after);
/* 245 */     int monthsX = c2.get(2) - c1.get(2);
/* 246 */     monthAll = yearsX * 12 + monthsX;
/* 247 */     int daysX = c2.get(5) - c1.get(5);
/* 248 */     if (daysX > 0) {
/* 249 */       monthAll++;
/*     */     }
/* 251 */     return monthAll;
/*     */   }
/*     */   public static int diffMonthIgnoreDay(Date before, Date after) {
/* 254 */     int monthAll = 0;
/* 255 */     int yearsX = diffYear(before, after);
/* 256 */     Calendar c1 = Calendar.getInstance();
/* 257 */     Calendar c2 = Calendar.getInstance();
/* 258 */     c1.setTime(before);
/* 259 */     c2.setTime(after);
/* 260 */     int monthsX = c2.get(2) - c1.get(2);
/* 261 */     monthAll = yearsX * 12 + monthsX;
/* 262 */     return monthAll;
/*     */   }
/*     */   public static int diffYear(Date before, Date after) {
/* 265 */     return getYear(after) - getYear(before);
/*     */   }
/*     */   
/*     */   public static Date setEndDay(Date date) {
/* 269 */     Calendar calendar = Calendar.getInstance();
/* 270 */     calendar.setTime(date);
/* 271 */     calendar.set(11, 23);
/* 272 */     calendar.set(12, 59);
/* 273 */     calendar.set(13, 59);
/* 274 */     return calendar.getTime();
/*     */   }
/*     */   
/*     */   public static Date setStartDay(Date date) {
/* 278 */     Calendar calendar = Calendar.getInstance();
/* 279 */     calendar.setTime(date);
/* 280 */     calendar.set(11, 0);
/* 281 */     calendar.set(12, 0);
/* 282 */     calendar.set(13, 0);
/* 283 */     return calendar.getTime();
/*     */   }
/*     */   
/*     */   public static List getDaysOfMonths4StartEnd(Date startDate, Date endDate) {
/* 287 */     List<int[]> list = new ArrayList();
/* 288 */     int monthNumber = diffMonthIgnoreDay(startDate, endDate) + 1;
/* 289 */     int startDay = getDay(startDate);
/* 290 */     int endDay = getDay(endDate);
/* 291 */     for (int i = 0; i < monthNumber; i++) {
/* 292 */       Date current = addMonths(startDate, i);
/* 293 */       int year = getYear(current);
/* 294 */       int month = getMonth(current);
/* 295 */       int days = getDaysOfMonth(year, month);
/* 296 */       if (i == 0) {
/* 297 */         days = days - startDay + 1;
/* 298 */       } else if (i == monthNumber - 1) {
/* 299 */         days = endDay;
/*     */       } 
/* 301 */       int[] arr = { year, month, days };
/* 302 */       list.add(arr);
/*     */     } 
/* 304 */     return list;
/*     */   }
/*     */   
/*     */   public static int getDayOfCurrentDate() {
/* 308 */     Date date = new Date();
/* 309 */     return getDay(date);
/*     */   }
/*     */   
/*     */   public static String getFirstDayOfThisMonth(int month, String format) {
/* 313 */     Calendar calendar = Calendar.getInstance();
/* 314 */     calendar.add(2, month);
/* 315 */     calendar.set(5, 1);
/* 316 */     SimpleDateFormat dateFormat = new SimpleDateFormat(format);
/* 317 */     return dateFormat.format(calendar.getTime());
/*     */   }
/*     */   
/*     */   public static double calcDiffTimes(Date before, Date after) {
/* 321 */     long times = (after.getTime() - before.getTime()) / 1000L;
/* 322 */     BigDecimal bigTimes = new BigDecimal(times);
/* 323 */     return bigTimes.divide(new BigDecimal(3600), 1, 1).doubleValue();
/*     */   }
/*     */   
/*     */   public static Date dateFormat(Date date, String format) {
/* 327 */     SimpleDateFormat sdf = new SimpleDateFormat(format);
/* 328 */     String sdate = sdf.format(date);
/* 329 */     return convert2Date(sdate, format);
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\DateUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */