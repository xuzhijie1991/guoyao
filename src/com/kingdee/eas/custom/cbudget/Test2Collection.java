/*    */ package com.kingdee.eas.custom.cbudget;
/*    */ 
/*    */ import com.kingdee.bos.dao.AbstractObjectCollection;
/*    */ import com.kingdee.bos.dao.IObjectCollection;
/*    */ import com.kingdee.bos.dao.IObjectValue;
/*    */ 
/*    */ public class Test2Collection
/*    */   extends AbstractObjectCollection {
/*    */   public Test2Collection() {
/* 10 */     super(Test2Info.class);
/*    */   }
/*    */   
/*    */   public boolean add(Test2Info item) {
/* 14 */     return addObject((IObjectValue)item);
/*    */   }
/*    */   
/*    */   public boolean addCollection(Test2Collection item) {
/* 18 */     return addObjectCollection((IObjectCollection)item);
/*    */   }
/*    */   
/*    */   public boolean remove(Test2Info item) {
/* 22 */     return removeObject((IObjectValue)item);
/*    */   }
/*    */   
/*    */   public Test2Info get(int index) {
/* 26 */     return (Test2Info)getObject(index);
/*    */   }
/*    */   
/*    */   public Test2Info get(Object key) {
/* 30 */     return (Test2Info)getObject(key);
/*    */   }
/*    */   
/*    */   public void set(int index, Test2Info item) {
/* 34 */     setObject(index, (IObjectValue)item);
/*    */   }
/*    */   
/*    */   public boolean contains(Test2Info item) {
/* 38 */     return containsObject((IObjectValue)item);
/*    */   }
/*    */   
/*    */   public boolean contains(Object key) {
/* 42 */     return containsKey(key);
/*    */   }
/*    */   
/*    */   public int indexOf(Test2Info item) {
/* 46 */     return indexOf((IObjectValue)item);
/*    */   }
/*    */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\Test2Collection.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */