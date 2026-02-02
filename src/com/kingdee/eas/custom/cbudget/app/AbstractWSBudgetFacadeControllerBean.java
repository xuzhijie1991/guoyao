/*     */ package com.kingdee.eas.custom.cbudget.app;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
/*     */ import com.kingdee.bos.metadata.MetaDataPK;
/*     */ import com.kingdee.bos.service.ServiceContext;
/*     */ import com.kingdee.bos.util.BOSObjectType;
/*     */ import com.kingdee.eas.common.EASBizException;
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
/*     */ 
/*     */ public abstract class AbstractWSBudgetFacadeControllerBean
/*     */   extends AbstractBizControllerBean
/*     */   implements WSBudgetFacadeController
/*     */ {
/*     */   protected BOSObjectType getBOSType() {
/*  36 */     return new BOSObjectType("72FDE0E6");
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getBudget(Context ctx, String getBudgetBo) throws BOSException, EASBizException {
/*     */     try {
/*  42 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("5b981aa7-76d7-4864-828f-a4d2c4b74b8c"), new Object[] { ctx, getBudgetBo });
/*  43 */       invokeServiceBefore(svcCtx);
/*  44 */       if (!svcCtx.invokeBreak()) {
/*  45 */         String[] retValue = _getBudget(ctx, getBudgetBo);
/*  46 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/*  48 */       invokeServiceAfter(svcCtx);
/*  49 */       return (String[])svcCtx.getMethodReturnValue();
/*  50 */     } catch (BOSException ex) {
/*  51 */       setRollbackOnly();
/*  52 */       throw ex;
/*  53 */     } catch (EASBizException ex0) {
/*  54 */       setRollbackOnly();
/*  55 */       throw ex0;
/*     */     } finally {
/*  57 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _getBudget(Context ctx, String getBudgetBo) throws BOSException, EASBizException {
/*  62 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] inquiryAdd(Context ctx, String bGInquiryBo) throws BOSException, EASBizException {
/*     */     try {
/*  68 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("cdc77a1e-d017-448b-b35f-c4f7fe0c438e"), new Object[] { ctx, bGInquiryBo });
/*  69 */       invokeServiceBefore(svcCtx);
/*  70 */       if (!svcCtx.invokeBreak()) {
/*  71 */         String[] retValue = _inquiryAdd(ctx, bGInquiryBo);
/*  72 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/*  74 */       invokeServiceAfter(svcCtx);
/*  75 */       return (String[])svcCtx.getMethodReturnValue();
/*  76 */     } catch (BOSException ex) {
/*  77 */       setRollbackOnly();
/*  78 */       throw ex;
/*  79 */     } catch (EASBizException ex0) {
/*  80 */       setRollbackOnly();
/*  81 */       throw ex0;
/*     */     } finally {
/*  83 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _inquiryAdd(Context ctx, String bGInquiryBo) throws BOSException, EASBizException {
/*  88 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] inquiryAudit(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/*  94 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("df9d004f-948f-49f1-b6c7-7d19a2fa7373"), new Object[] { ctx, oaBillId });
/*  95 */       invokeServiceBefore(svcCtx);
/*  96 */       if (!svcCtx.invokeBreak()) {
/*  97 */         String[] retValue = _inquiryAudit(ctx, oaBillId);
/*  98 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 100 */       invokeServiceAfter(svcCtx);
/* 101 */       return (String[])svcCtx.getMethodReturnValue();
/* 102 */     } catch (BOSException ex) {
/* 103 */       setRollbackOnly();
/* 104 */       throw ex;
/* 105 */     } catch (EASBizException ex0) {
/* 106 */       setRollbackOnly();
/* 107 */       throw ex0;
/*     */     } finally {
/* 109 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _inquiryAudit(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 114 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] inquiryReject(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 120 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("419ba721-d655-4e19-bfb9-552680e1991a"), new Object[] { ctx, oaBillId });
/* 121 */       invokeServiceBefore(svcCtx);
/* 122 */       if (!svcCtx.invokeBreak()) {
/* 123 */         String[] retValue = _inquiryReject(ctx, oaBillId);
/* 124 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 126 */       invokeServiceAfter(svcCtx);
/* 127 */       return (String[])svcCtx.getMethodReturnValue();
/* 128 */     } catch (BOSException ex) {
/* 129 */       setRollbackOnly();
/* 130 */       throw ex;
/* 131 */     } catch (EASBizException ex0) {
/* 132 */       setRollbackOnly();
/* 133 */       throw ex0;
/*     */     } finally {
/* 135 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _inquiryReject(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 140 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] inquiryClose(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 146 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("2df9bdc7-3687-4e07-af80-c5a9ec7ad402"), new Object[] { ctx, oaBillId });
/* 147 */       invokeServiceBefore(svcCtx);
/* 148 */       if (!svcCtx.invokeBreak()) {
/* 149 */         String[] retValue = _inquiryClose(ctx, oaBillId);
/* 150 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 152 */       invokeServiceAfter(svcCtx);
/* 153 */       return (String[])svcCtx.getMethodReturnValue();
/* 154 */     } catch (BOSException ex) {
/* 155 */       setRollbackOnly();
/* 156 */       throw ex;
/* 157 */     } catch (EASBizException ex0) {
/* 158 */       setRollbackOnly();
/* 159 */       throw ex0;
/*     */     } finally {
/* 161 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _inquiryClose(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 166 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] claimAdd(Context ctx, String bGClaimBo) throws BOSException, EASBizException {
/*     */     try {
/* 172 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("750498e4-90f3-419d-8052-3d241a815457"), new Object[] { ctx, bGClaimBo });
/* 173 */       invokeServiceBefore(svcCtx);
/* 174 */       if (!svcCtx.invokeBreak()) {
/* 175 */         String[] retValue = _claimAdd(ctx, bGClaimBo);
/* 176 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 178 */       invokeServiceAfter(svcCtx);
/* 179 */       return (String[])svcCtx.getMethodReturnValue();
/* 180 */     } catch (BOSException ex) {
/* 181 */       setRollbackOnly();
/* 182 */       throw ex;
/* 183 */     } catch (EASBizException ex0) {
/* 184 */       setRollbackOnly();
/* 185 */       throw ex0;
/*     */     } finally {
/* 187 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _claimAdd(Context ctx, String bGClaimBo) throws BOSException, EASBizException {
/* 192 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] addAdminOrg(Context ctx, String adminOrgBo) throws BOSException, EASBizException {
/*     */     try {
/* 198 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("fa2a06c7-dc6c-4bc3-930b-e9a3c8b6ad97"), new Object[] { ctx, adminOrgBo });
/* 199 */       invokeServiceBefore(svcCtx);
/* 200 */       if (!svcCtx.invokeBreak()) {
/* 201 */         String[] retValue = _addAdminOrg(ctx, adminOrgBo);
/* 202 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 204 */       invokeServiceAfter(svcCtx);
/* 205 */       return (String[])svcCtx.getMethodReturnValue();
/* 206 */     } catch (BOSException ex) {
/* 207 */       setRollbackOnly();
/* 208 */       throw ex;
/* 209 */     } catch (EASBizException ex0) {
/* 210 */       setRollbackOnly();
/* 211 */       throw ex0;
/*     */     } finally {
/* 213 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _addAdminOrg(Context ctx, String adminOrgBo) throws BOSException, EASBizException {
/* 218 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] addPerson(Context ctx, String personBo) throws BOSException, EASBizException {
/*     */     try {
/* 224 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("47af1c58-92ed-4c0a-b4af-24826dafeff8"), new Object[] { ctx, personBo });
/* 225 */       invokeServiceBefore(svcCtx);
/* 226 */       if (!svcCtx.invokeBreak()) {
/* 227 */         String[] retValue = _addPerson(ctx, personBo);
/* 228 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 230 */       invokeServiceAfter(svcCtx);
/* 231 */       return (String[])svcCtx.getMethodReturnValue();
/* 232 */     } catch (BOSException ex) {
/* 233 */       setRollbackOnly();
/* 234 */       throw ex;
/* 235 */     } catch (EASBizException ex0) {
/* 236 */       setRollbackOnly();
/* 237 */       throw ex0;
/*     */     } finally {
/* 239 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _addPerson(Context ctx, String personBo) throws BOSException, EASBizException {
/* 244 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] addPartTime(Context ctx, String partTimeBo) throws BOSException, EASBizException {
/*     */     try {
/* 250 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("b2fe836b-3751-4f6f-b864-83716f3e8795"), new Object[] { ctx, partTimeBo });
/* 251 */       invokeServiceBefore(svcCtx);
/* 252 */       if (!svcCtx.invokeBreak()) {
/* 253 */         String[] retValue = _addPartTime(ctx, partTimeBo);
/* 254 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 256 */       invokeServiceAfter(svcCtx);
/* 257 */       return (String[])svcCtx.getMethodReturnValue();
/* 258 */     } catch (BOSException ex) {
/* 259 */       setRollbackOnly();
/* 260 */       throw ex;
/* 261 */     } catch (EASBizException ex0) {
/* 262 */       setRollbackOnly();
/* 263 */       throw ex0;
/*     */     } finally {
/* 265 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _addPartTime(Context ctx, String partTimeBo) throws BOSException, EASBizException {
/* 270 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] innerAddAdminOrg(Context ctx, String adminOrgBo) throws BOSException, EASBizException {
/*     */     try {
/* 276 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("3c282856-2f2e-4661-85b2-898944a58d8c"), new Object[] { ctx, adminOrgBo });
/* 277 */       invokeServiceBefore(svcCtx);
/* 278 */       if (!svcCtx.invokeBreak()) {
/* 279 */         String[] retValue = _innerAddAdminOrg(ctx, adminOrgBo);
/* 280 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 282 */       invokeServiceAfter(svcCtx);
/* 283 */       return (String[])svcCtx.getMethodReturnValue();
/* 284 */     } catch (BOSException ex) {
/* 285 */       setRollbackOnly();
/* 286 */       throw ex;
/* 287 */     } catch (EASBizException ex0) {
/* 288 */       setRollbackOnly();
/* 289 */       throw ex0;
/*     */     } finally {
/* 291 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _innerAddAdminOrg(Context ctx, String adminOrgBo) throws BOSException, EASBizException {
/* 296 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] innerAddPartTime(Context ctx, String partTimeBo) throws BOSException, EASBizException {
/*     */     try {
/* 302 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("b94ea0d2-c163-4eba-8321-ff01327f6f87"), new Object[] { ctx, partTimeBo });
/* 303 */       invokeServiceBefore(svcCtx);
/* 304 */       if (!svcCtx.invokeBreak()) {
/* 305 */         String[] retValue = _innerAddPartTime(ctx, partTimeBo);
/* 306 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 308 */       invokeServiceAfter(svcCtx);
/* 309 */       return (String[])svcCtx.getMethodReturnValue();
/* 310 */     } catch (BOSException ex) {
/* 311 */       setRollbackOnly();
/* 312 */       throw ex;
/* 313 */     } catch (EASBizException ex0) {
/* 314 */       setRollbackOnly();
/* 315 */       throw ex0;
/*     */     } finally {
/* 317 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _innerAddPartTime(Context ctx, String partTimeBo) throws BOSException, EASBizException {
/* 322 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] innerAddPerson(Context ctx, String personBo) throws BOSException, EASBizException {
/*     */     try {
/* 328 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("54dc50ca-c3c7-4a94-854f-65abfc2fb871"), new Object[] { ctx, personBo });
/* 329 */       invokeServiceBefore(svcCtx);
/* 330 */       if (!svcCtx.invokeBreak()) {
/* 331 */         String[] retValue = _innerAddPerson(ctx, personBo);
/* 332 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 334 */       invokeServiceAfter(svcCtx);
/* 335 */       return (String[])svcCtx.getMethodReturnValue();
/* 336 */     } catch (BOSException ex) {
/* 337 */       setRollbackOnly();
/* 338 */       throw ex;
/* 339 */     } catch (EASBizException ex0) {
/* 340 */       setRollbackOnly();
/* 341 */       throw ex0;
/*     */     } finally {
/* 343 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _innerAddPerson(Context ctx, String personBo) throws BOSException, EASBizException {
/* 348 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] innerClaimAdd(Context ctx, String bGClaimBo) throws BOSException, EASBizException {
/*     */     try {
/* 354 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("343129b0-16e3-4dd6-a771-8edc506fb83d"), new Object[] { ctx, bGClaimBo });
/* 355 */       invokeServiceBefore(svcCtx);
/* 356 */       if (!svcCtx.invokeBreak()) {
/* 357 */         String[] retValue = _innerClaimAdd(ctx, bGClaimBo);
/* 358 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 360 */       invokeServiceAfter(svcCtx);
/* 361 */       return (String[])svcCtx.getMethodReturnValue();
/* 362 */     } catch (BOSException ex) {
/* 363 */       setRollbackOnly();
/* 364 */       throw ex;
/* 365 */     } catch (EASBizException ex0) {
/* 366 */       setRollbackOnly();
/* 367 */       throw ex0;
/*     */     } finally {
/* 369 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _innerClaimAdd(Context ctx, String bGClaimBo) throws BOSException, EASBizException {
/* 374 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] innerInquiryClose(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 380 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("7a7a90b4-a128-474e-860f-3be9f986a460"), new Object[] { ctx, oaBillId });
/* 381 */       invokeServiceBefore(svcCtx);
/* 382 */       if (!svcCtx.invokeBreak()) {
/* 383 */         String[] retValue = _innerInquiryClose(ctx, oaBillId);
/* 384 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 386 */       invokeServiceAfter(svcCtx);
/* 387 */       return (String[])svcCtx.getMethodReturnValue();
/* 388 */     } catch (BOSException ex) {
/* 389 */       setRollbackOnly();
/* 390 */       throw ex;
/* 391 */     } catch (EASBizException ex0) {
/* 392 */       setRollbackOnly();
/* 393 */       throw ex0;
/*     */     } finally {
/* 395 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _innerInquiryClose(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 400 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] innerInquiryReject(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 406 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("38f3891c-308f-46fa-840f-55e9d4f41a17"), new Object[] { ctx, oaBillId });
/* 407 */       invokeServiceBefore(svcCtx);
/* 408 */       if (!svcCtx.invokeBreak()) {
/* 409 */         String[] retValue = _innerInquiryReject(ctx, oaBillId);
/* 410 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 412 */       invokeServiceAfter(svcCtx);
/* 413 */       return (String[])svcCtx.getMethodReturnValue();
/* 414 */     } catch (BOSException ex) {
/* 415 */       setRollbackOnly();
/* 416 */       throw ex;
/* 417 */     } catch (EASBizException ex0) {
/* 418 */       setRollbackOnly();
/* 419 */       throw ex0;
/*     */     } finally {
/* 421 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _innerInquiryReject(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 426 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] innerInquiryAudit(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 432 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("fa27e26d-c7c6-432c-86d3-6ad58ebfa446"), new Object[] { ctx, oaBillId });
/* 433 */       invokeServiceBefore(svcCtx);
/* 434 */       if (!svcCtx.invokeBreak()) {
/* 435 */         String[] retValue = _innerInquiryAudit(ctx, oaBillId);
/* 436 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 438 */       invokeServiceAfter(svcCtx);
/* 439 */       return (String[])svcCtx.getMethodReturnValue();
/* 440 */     } catch (BOSException ex) {
/* 441 */       setRollbackOnly();
/* 442 */       throw ex;
/* 443 */     } catch (EASBizException ex0) {
/* 444 */       setRollbackOnly();
/* 445 */       throw ex0;
/*     */     } finally {
/* 447 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _innerInquiryAudit(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 452 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] innerInquiryAdd(Context ctx, String bGInquiryBo) throws BOSException, EASBizException {
/*     */     try {
/* 458 */       ServiceContext svcCtx = createServiceContext(new MetaDataPK("22127a13-ebd2-47a2-9af4-92a7ccef15e5"), new Object[] { ctx, bGInquiryBo });
/* 459 */       invokeServiceBefore(svcCtx);
/* 460 */       if (!svcCtx.invokeBreak()) {
/* 461 */         String[] retValue = _innerInquiryAdd(ctx, bGInquiryBo);
/* 462 */         svcCtx.setMethodReturnValue(retValue);
/*     */       } 
/* 464 */       invokeServiceAfter(svcCtx);
/* 465 */       return (String[])svcCtx.getMethodReturnValue();
/* 466 */     } catch (BOSException ex) {
/* 467 */       setRollbackOnly();
/* 468 */       throw ex;
/* 469 */     } catch (EASBizException ex0) {
/* 470 */       setRollbackOnly();
/* 471 */       throw ex0;
/*     */     } finally {
/* 473 */       cleanUpServiceState();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String[] _innerInquiryAdd(Context ctx, String bGInquiryBo) throws BOSException, EASBizException {
/* 478 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\app\AbstractWSBudgetFacadeControllerBean.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */