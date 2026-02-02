/*     */ package com.kingdee.eas.custom.cbudget.app;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.dao.IObjectCollection;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.dao.IObjectValue;
/*     */ import com.kingdee.bos.metadata.MetaDataPK;
/*     */ import com.kingdee.bos.metadata.entity.EntityViewInfo;
/*     */ import com.kingdee.bos.metadata.entity.SelectorItemCollection;
/*     */ import com.kingdee.bos.service.IServiceContext;
/*     */ import com.kingdee.bos.service.ServiceContext;
/*     */ import com.kingdee.bos.util.BOSObjectType;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Collection;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Info;
/*     */ import com.kingdee.eas.framework.CoreBaseCollection;
/*     */ import com.kingdee.eas.framework.DataBaseCollection;
/*     */ import com.kingdee.eas.framework.ObjectBaseCollection;
/*     */ import com.kingdee.eas.framework.app.DataBaseControllerBean;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractTest2ControllerBean
/*     */   extends DataBaseControllerBean
/*     */   implements Test2Controller
/*     */ {
/*     */   protected BOSObjectType getBOSType() {
/*  46 */     return new BOSObjectType("0DE519B5");
/*     */   }
/*     */ 
/*     */   
/*     */   public Test2Info getTest2Info(Context ctx, IObjectPK pk) throws BOSException, EASBizException {
/*     */     try {
/*  52 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("c2128c78-91b5-41e9-afd4-48f844a77d17"), new Object[] { ctx, pk });
/*  53 */       invokeServiceBefore(svcCtx);
/*  54 */       if (!svcCtx.invokeBreak()) {
/*  55 */         Test2Info retValue = (Test2Info)_getValue(ctx, pk);
/*  56 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/*  58 */       invokeServiceAfter(svcCtx);
/*     */       
/*  60 */       return (Test2Info)svcCtx.getMethodReturnValue();
/*  61 */     } catch (BOSException ex) {
/*  62 */       throw ex;
/*  63 */     } catch (EASBizException ex0) {
/*  64 */       throw ex0;
/*     */     } finally {
/*  66 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected IObjectValue _getValue(Context ctx, IObjectPK pk) throws BOSException, EASBizException {
/*  71 */     return super._getValue(ctx, pk);
/*     */   }
/*     */ 
/*     */   
/*     */   public Test2Info getTest2Info(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException {
/*     */     try {
/*  77 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("13fb5260-5570-48bc-9f05-e0f5ebdafda0"), new Object[] { ctx, pk, selector });
/*  78 */       invokeServiceBefore(svcCtx);
/*  79 */       if (!svcCtx.invokeBreak()) {
/*  80 */         Test2Info retValue = (Test2Info)_getValue(ctx, pk, selector);
/*  81 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/*  83 */       invokeServiceAfter(svcCtx);
/*     */       
/*  85 */       return (Test2Info)svcCtx.getMethodReturnValue();
/*  86 */     } catch (BOSException ex) {
/*  87 */       throw ex;
/*  88 */     } catch (EASBizException ex0) {
/*  89 */       throw ex0;
/*     */     } finally {
/*  91 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected IObjectValue _getValue(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException {
/*  96 */     return super._getValue(ctx, pk, selector);
/*     */   }
/*     */ 
/*     */   
/*     */   public Test2Info getTest2Info(Context ctx, String oql) throws BOSException, EASBizException {
/*     */     try {
/* 102 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("90b5f200-127f-452c-bc1d-f4ab54c885b4"), new Object[] { ctx, oql });
/* 103 */       invokeServiceBefore(svcCtx);
/* 104 */       if (!svcCtx.invokeBreak()) {
/* 105 */         Test2Info retValue = (Test2Info)_getValue(ctx, oql);
/* 106 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 108 */       invokeServiceAfter(svcCtx);
/*     */       
/* 110 */       return (Test2Info)svcCtx.getMethodReturnValue();
/* 111 */     } catch (BOSException ex) {
/* 112 */       throw ex;
/* 113 */     } catch (EASBizException ex0) {
/* 114 */       throw ex0;
/*     */     } finally {
/* 116 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected IObjectValue _getValue(Context ctx, String oql) throws BOSException, EASBizException {
/* 121 */     return super._getValue(ctx, oql);
/*     */   }
/*     */ 
/*     */   
/*     */   public Test2Collection getTest2Collection(Context ctx) throws BOSException {
/*     */     try {
/* 127 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("b009f8f7-e645-4a30-98d6-7269ff37529f"), new Object[] { ctx });
/* 128 */       invokeServiceBefore(svcCtx);
/* 129 */       if (!svcCtx.invokeBreak()) {
/* 130 */         Test2Collection retValue = (Test2Collection)_getCollection(ctx, (IServiceContext)svcCtx);
/* 131 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 133 */       invokeServiceAfter(svcCtx);
/*     */       
/* 135 */       return (Test2Collection)svcCtx.getMethodReturnValue();
/* 136 */     } catch (BOSException ex) {
/* 137 */       throw ex;
/*     */     } finally {
/* 139 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected IObjectCollection _getCollection(Context ctx, IServiceContext svcCtx) throws BOSException {
/* 144 */     return super._getCollection(ctx, svcCtx);
/*     */   }
/*     */ 
/*     */   
/*     */   public Test2Collection getTest2Collection(Context ctx, EntityViewInfo view) throws BOSException {
/*     */     try {
/* 150 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("886e694d-234a-45ec-80bf-765252cb8acf"), new Object[] { ctx, view });
/* 151 */       invokeServiceBefore(svcCtx);
/* 152 */       if (!svcCtx.invokeBreak()) {
/* 153 */         Test2Collection retValue = (Test2Collection)_getCollection(ctx, (IServiceContext)svcCtx, view);
/* 154 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 156 */       invokeServiceAfter(svcCtx);
/*     */       
/* 158 */       return (Test2Collection)svcCtx.getMethodReturnValue();
/* 159 */     } catch (BOSException ex) {
/* 160 */       throw ex;
/*     */     } finally {
/* 162 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected IObjectCollection _getCollection(Context ctx, IServiceContext svcCtx, EntityViewInfo view) throws BOSException {
/* 167 */     return super._getCollection(ctx, svcCtx, view);
/*     */   }
/*     */ 
/*     */   
/*     */   public Test2Collection getTest2Collection(Context ctx, String oql) throws BOSException {
/*     */     try {
/* 173 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("083c137d-1680-4bcb-8e17-82ef6cabd528"), new Object[] { ctx, oql });
/* 174 */       invokeServiceBefore(svcCtx);
/* 175 */       if (!svcCtx.invokeBreak()) {
/* 176 */         Test2Collection retValue = (Test2Collection)_getCollection(ctx, (IServiceContext)svcCtx, oql);
/* 177 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 179 */       invokeServiceAfter(svcCtx);
/*     */       
/* 181 */       return (Test2Collection)svcCtx.getMethodReturnValue();
/* 182 */     } catch (BOSException ex) {
/* 183 */       throw ex;
/*     */     } finally {
/* 185 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected IObjectCollection _getCollection(Context ctx, IServiceContext svcCtx, String oql) throws BOSException {
/* 190 */     return super._getCollection(ctx, svcCtx, oql);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataBaseCollection getDataBaseCollection(Context ctx) throws BOSException {
/* 195 */     return (DataBaseCollection)getTest2Collection(ctx).cast(DataBaseCollection.class);
/*     */   }
/*     */   
/*     */   public DataBaseCollection getDataBaseCollection(Context ctx, EntityViewInfo view) throws BOSException {
/* 199 */     return (DataBaseCollection)getTest2Collection(ctx, view).cast(DataBaseCollection.class);
/*     */   }
/*     */   
/*     */   public DataBaseCollection getDataBaseCollection(Context ctx, String oql) throws BOSException {
/* 203 */     return (DataBaseCollection)getTest2Collection(ctx, oql).cast(DataBaseCollection.class);
/*     */   }
/*     */   
/*     */   public ObjectBaseCollection getObjectBaseCollection(Context ctx) throws BOSException {
/* 207 */     return (ObjectBaseCollection)getTest2Collection(ctx).cast(ObjectBaseCollection.class);
/*     */   }
/*     */   
/*     */   public ObjectBaseCollection getObjectBaseCollection(Context ctx, EntityViewInfo view) throws BOSException {
/* 211 */     return (ObjectBaseCollection)getTest2Collection(ctx, view).cast(ObjectBaseCollection.class);
/*     */   }
/*     */   
/*     */   public ObjectBaseCollection getObjectBaseCollection(Context ctx, String oql) throws BOSException {
/* 215 */     return (ObjectBaseCollection)getTest2Collection(ctx, oql).cast(ObjectBaseCollection.class);
/*     */   }
/*     */   
/*     */   public CoreBaseCollection getCoreBaseCollection(Context ctx) throws BOSException {
/* 219 */     return (CoreBaseCollection)getTest2Collection(ctx).cast(CoreBaseCollection.class);
/*     */   }
/*     */   
/*     */   public CoreBaseCollection getCoreBaseCollection(Context ctx, EntityViewInfo view) throws BOSException {
/* 223 */     return (CoreBaseCollection)getTest2Collection(ctx, view).cast(CoreBaseCollection.class);
/*     */   }
/*     */   
/*     */   public CoreBaseCollection getCoreBaseCollection(Context ctx, String oql) throws BOSException {
/* 227 */     return (CoreBaseCollection)getTest2Collection(ctx, oql).cast(CoreBaseCollection.class);
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\app\AbstractTest2ControllerBean.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */