/*     */ package com.kingdee.eas.custom.cbudget.util;
/*     */ 
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import net.sf.json.JsonConfig;
/*     */ 
/*     */ 
/*     */ public class JsonUtil
/*     */ {
/*     */   public static <T> T jsonToBean(String jsonString, Class<T> beanCalss) {
/*  18 */     JSONObject jsonObject = JSONObject.fromObject(jsonString);
/*  19 */     T bean = (T)JSONObject.toBean(jsonObject, beanCalss);
/*  20 */     return bean;
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> T jsonToBean(String jsonString, Class<T> beanCalss, Map<String, Class<?>> classMap) {
/*  25 */     JSONObject jsonObject = JSONObject.fromObject(jsonString);
/*  26 */     T bean = (T)JSONObject.toBean(jsonObject, beanCalss, classMap);
/*  27 */     return bean;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String beanToJson(Object bean) {
/*  32 */     JSONObject json = JSONObject.fromObject(bean);
/*  33 */     return json.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String beanToJson(Object bean, String[] _nory_changes, boolean nory) {
/*  38 */     JSONObject json = null;
/*     */     
/*  40 */     if (nory) {
/*     */       
/*  42 */       Field[] fields = bean.getClass().getDeclaredFields();
/*  43 */       String str = ""; byte b; int i; Field[] arrayOfField1;
/*  44 */       for (i = (arrayOfField1 = fields).length, b = 0; b < i; ) { Field field = arrayOfField1[b];
/*     */         
/*  46 */         str = String.valueOf(str) + ":" + field.getName(); b++; }
/*     */       
/*  48 */       fields = bean.getClass().getSuperclass().getDeclaredFields();
/*  49 */       for (i = (arrayOfField1 = fields).length, b = 0; b < i; ) { Field field = arrayOfField1[b];
/*     */         
/*  51 */         str = String.valueOf(str) + ":" + field.getName(); b++; }
/*     */       
/*  53 */       str = String.valueOf(str) + ":"; String[] arrayOfString;
/*  54 */       for (i = (arrayOfString = _nory_changes).length, b = 0; b < i; ) { String s = arrayOfString[b];
/*  55 */         str = str.replace(":" + s + ":", ":"); b++; }
/*     */       
/*  57 */       json = JSONObject.fromObject(bean, configJson(str.split(":")));
/*     */     }
/*     */     else {
/*     */       
/*  61 */       json = JSONObject.fromObject(bean, configJson(_nory_changes));
/*     */     } 
/*     */     
/*  64 */     return json.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   private static JsonConfig configJson(String[] excludes) {
/*  69 */     JsonConfig jsonConfig = new JsonConfig();
/*     */     
/*  71 */     jsonConfig.setExcludes(excludes);
/*     */     
/*  73 */     jsonConfig.setIgnoreDefaultExcludes(false);
/*     */     
/*  75 */     return jsonConfig;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String beanListToJson(List beans) {
/*  80 */     StringBuffer rest = new StringBuffer();
/*     */     
/*  82 */     rest.append("[");
/*     */     
/*  84 */     int size = beans.size();
/*     */     
/*  86 */     for (int i = 0; i < size; i++)
/*     */     {
/*  88 */       rest.append(String.valueOf(beanToJson(beans.get(i))) + ((i < size - 1) ? "," : ""));
/*     */     }
/*     */     
/*  91 */     rest.append("]");
/*     */     
/*  93 */     return rest.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String beanListToJson(List beans, String[] _nory_changes, boolean nory) {
/*  98 */     StringBuffer rest = new StringBuffer();
/*     */     
/* 100 */     rest.append("[");
/*     */     
/* 102 */     int size = beans.size();
/*     */     
/* 104 */     for (int i = 0; i < size; i++) {
/*     */       try {
/* 106 */         rest.append(beanToJson(beans.get(i), _nory_changes, nory));
/* 107 */         if (i < size - 1) {
/* 108 */           rest.append(",");
/*     */         }
/* 110 */       } catch (Exception e) {
/* 111 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */     
/* 115 */     rest.append("]");
/*     */     
/* 117 */     return rest.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Map jsonToMap(String jsonString) {
/* 122 */     JSONObject jsonObject = JSONObject.fromObject(jsonString);
/* 123 */     Iterator<String> keyIter = jsonObject.keys();
/*     */     
/* 125 */     Map<Object, Object> valueMap = new HashMap<Object, Object>();
/*     */     
/* 127 */     while (keyIter.hasNext()) {
/*     */       
/* 129 */       String key = keyIter.next();
/* 130 */       Object value = jsonObject.get(key).toString();
/* 131 */       valueMap.put(key, value);
/*     */     } 
/*     */     
/* 134 */     return valueMap;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String mapToJson(Map<String, ?> map, String[] _nory_changes, boolean nory) {
/* 139 */     String s_json = "{";
/*     */     
/* 141 */     Set<String> key = map.keySet();
/* 142 */     for (Iterator<String> it = key.iterator(); it.hasNext(); ) {
/* 143 */       String s = it.next();
/* 144 */       if (map.get(s) != null)
/*     */       {
/* 146 */         if (map.get(s) instanceof List) {
/* 147 */           s_json = String.valueOf(s_json) + s + ":" + beanListToJson((List)map.get(s), _nory_changes, nory);
/*     */         } else {
/*     */           
/* 150 */           JSONObject json = JSONObject.fromObject(map);
/* 151 */           s_json = String.valueOf(s_json) + s + ":" + json.toString();
/*     */         } 
/*     */       }
/* 154 */       if (it.hasNext()) {
/* 155 */         s_json = String.valueOf(s_json) + ",";
/*     */       }
/*     */     } 
/*     */     
/* 159 */     s_json = String.valueOf(s_json) + "}";
/* 160 */     return s_json;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Object[] jsonToObjectArray(String jsonString) {
/* 165 */     JSONArray jsonArray = JSONArray.fromObject(jsonString);
/*     */     
/* 167 */     return jsonArray.toArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String listToJson(List<?> list) {
/* 172 */     JSONArray jsonArray = JSONArray.fromObject(list);
/*     */     
/* 174 */     return jsonArray.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> List<T> jsonToBeanList(String jsonString, Class<T> beanClass) {
/* 179 */     JSONArray jsonArray = JSONArray.fromObject(jsonString);
/*     */     
/* 181 */     int size = jsonArray.size();
/* 182 */     List<Object> list = new ArrayList(size);
/*     */     
/* 184 */     for (int i = 0; i < size; i++) {
/*     */       
/* 186 */       JSONObject jsonObject = jsonArray.getJSONObject(i);
/* 187 */       Object bean = JSONObject.toBean(jsonObject, beanClass);
/* 188 */       list.add(bean);
/*     */     } 
/*     */     
/* 191 */     return (List)list;
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> List<T> jsonToBeanList(String jsonString, Class<T> beanClass, Map<String, Class<?>> classMap) {
/* 196 */     JSONArray jsonArray = JSONArray.fromObject(jsonString);
/*     */     
/* 198 */     int size = jsonArray.size();
/* 199 */     List<Object> list = new ArrayList(size);
/*     */     
/* 201 */     for (int i = 0; i < size; i++) {
/*     */       
/* 203 */       JSONObject jsonObject = jsonArray.getJSONObject(i);
/* 204 */       Object bean = JSONObject.toBean(jsonObject, beanClass, classMap);
/* 205 */       list.add(bean);
/*     */     } 
/*     */     
/* 208 */     return (List)list;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String[] jsonToStringArray(String jsonString) {
/* 213 */     JSONArray jsonArray = JSONArray.fromObject(jsonString);
/* 214 */     String[] stringArray = new String[jsonArray.size()];
/* 215 */     int size = jsonArray.size();
/*     */     
/* 217 */     for (int i = 0; i < size; i++)
/*     */     {
/* 219 */       stringArray[i] = jsonArray.getString(i);
/*     */     }
/*     */     
/* 222 */     return stringArray;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Long[] jsonToLongArray(String jsonString) {
/* 227 */     JSONArray jsonArray = JSONArray.fromObject(jsonString);
/* 228 */     int size = jsonArray.size();
/* 229 */     Long[] longArray = new Long[size];
/*     */     
/* 231 */     for (int i = 0; i < size; i++)
/*     */     {
/* 233 */       longArray[i] = Long.valueOf(jsonArray.getLong(i));
/*     */     }
/*     */     
/* 236 */     return longArray;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Integer[] jsonToIntegerArray(String jsonString) {
/* 241 */     JSONArray jsonArray = JSONArray.fromObject(jsonString);
/* 242 */     int size = jsonArray.size();
/* 243 */     Integer[] integerArray = new Integer[size];
/*     */     
/* 245 */     for (int i = 0; i < size; i++)
/*     */     {
/* 247 */       integerArray[i] = Integer.valueOf(jsonArray.getInt(i));
/*     */     }
/*     */     
/* 250 */     return integerArray;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Double[] jsonToDoubleArray(String jsonString) {
/* 255 */     JSONArray jsonArray = JSONArray.fromObject(jsonString);
/* 256 */     int size = jsonArray.size();
/* 257 */     Double[] doubleArray = new Double[size];
/*     */     
/* 259 */     for (int i = 0; i < size; i++)
/*     */     {
/* 261 */       doubleArray[i] = Double.valueOf(jsonArray.getDouble(i));
/*     */     }
/*     */     
/* 264 */     return doubleArray;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\JsonUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */