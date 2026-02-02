/*     */ package com.kingdee.eas.custom.cbudget.app;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.custom.cbudget.bo.AdminOrgBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGClaimBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGClaimEntryBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGInquiryBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGInquiryEntryBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.GetBudgetBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.PartTimeBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.PersonBo;
/*     */ import com.kingdee.eas.custom.cbudget.util.JsonUtil;
/*     */ import com.kingdee.eas.custom.cbudget.util.NewBgAppUtil;
/*     */ import com.kingdee.eas.custom.cbudget.util.NewClaimAppUtil;
/*     */ import com.kingdee.eas.custom.cbudget.util.NewInquiryAppUtil;
/*     */ import com.kingdee.eas.custom.cbudget.util.NewOrgAppUtil;
/*     */ import com.kingdee.eas.custom.cbudget.util.NewPersonAppUtil;
/*     */ import com.kingdee.eas.custom.cbudget.util.NewResultAppUtil;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
import org.apache.log4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WSBudgetFacadeControllerBean
/*     */   extends AbstractWSBudgetFacadeControllerBean
/*     */ {
/*  30 */   private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.cbudget.app.WSBudgetFacadeControllerBean");
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _getBudget(Context ctx, String getBudgetBo) throws BOSException, EASBizException {
/*     */     try {
/*  37 */       logger.error(getBudgetBo);
/*  38 */       NewResultAppUtil.interfaceLog(ctx, "getBudget", getBudgetBo);
/*  39 */       GetBudgetBo bo = (GetBudgetBo)JsonUtil.jsonToBean(getBudgetBo, GetBudgetBo.class);
/*  40 */       return NewBgAppUtil.getBalance(ctx, bo);
/*  41 */     } catch (Exception e) {
/*  42 */       e.printStackTrace();
/*  43 */       logger.error(e);
/*  44 */       return new String[] { "0", "接口调用错误：" + e.getMessage(), "", "", "" };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _inquiryAdd(Context ctx, String inquiryBo) throws BOSException, EASBizException {
/*     */     try {
/*  52 */       logger.error(inquiryBo);
/*  53 */       NewResultAppUtil.interfaceLog(ctx, "inquiryAdd", inquiryBo);
/*  54 */       return _innerInquiryAdd(ctx, inquiryBo);
/*  55 */     } catch (Exception e) {
/*  56 */       e.printStackTrace();
/*  57 */       logger.error(e);
/*  58 */       return new String[] { "0", "接口调用错误：" + e.getMessage() };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _innerInquiryAdd(Context ctx, String inquiryBo) throws BOSException, EASBizException {
/*  65 */     Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
/*  66 */     classMap.put("BGInquiryEntryBoList", BGInquiryEntryBo.class);
/*  67 */     BGInquiryBo bo = (BGInquiryBo)JsonUtil.jsonToBean(inquiryBo, BGInquiryBo.class, classMap);
/*  68 */     return NewInquiryAppUtil.inquiryAdd(ctx, bo);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _inquiryAudit(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/*  75 */       logger.error(oaBillId);
/*  76 */       NewResultAppUtil.interfaceLog(ctx, "inquiryAudit", oaBillId);
/*  77 */       return _innerInquiryAudit(ctx, oaBillId);
/*  78 */     } catch (Exception e) {
/*  79 */       e.printStackTrace();
/*  80 */       logger.error(e);
/*  81 */       return new String[] { "0", "接口调用错误：" + e.getMessage(), "" };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _innerInquiryAudit(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*  88 */     return NewInquiryAppUtil.inquiryAudit(ctx, oaBillId);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _inquiryClose(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/*  95 */       logger.error(oaBillId);
/*  96 */       NewResultAppUtil.interfaceLog(ctx, "inquiryClose", oaBillId);
/*  97 */       return _innerInquiryClose(ctx, oaBillId);
/*  98 */     } catch (Exception e) {
/*  99 */       e.printStackTrace();
/* 100 */       logger.error(e);
/* 101 */       return new String[] { "0", "接口调用错误：" + e.getMessage(), "" };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _innerInquiryClose(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 108 */     return NewInquiryAppUtil.inquiryClose(ctx, oaBillId);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _inquiryReject(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 115 */       logger.error(oaBillId);
/* 116 */       NewResultAppUtil.interfaceLog(ctx, "inquiryReject", oaBillId);
/* 117 */       return _innerInquiryReject(ctx, oaBillId);
/* 118 */     } catch (Exception e) {
/* 119 */       e.printStackTrace();
/* 120 */       logger.error(e);
/* 121 */       return new String[] { "0", "接口调用错误：" + e.getMessage(), "" };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _innerInquiryReject(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 128 */     return NewInquiryAppUtil.inquiryReject(ctx, oaBillId);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _claimAdd(Context ctx, String claimBo) throws BOSException, EASBizException {
/*     */     try {
/* 135 */       logger.error(claimBo);
/* 136 */       NewResultAppUtil.interfaceLog(ctx, "claimAdd", claimBo);
/* 137 */       return _innerClaimAdd(ctx, claimBo);
/* 138 */     } catch (Exception e) {
/* 139 */       e.printStackTrace();
/* 140 */       logger.error(e);
/* 141 */       return new String[] { "0", "接口调用错误：" + e.getMessage(), "" };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _innerClaimAdd(Context ctx, String claimBo) throws BOSException, EASBizException {
/* 148 */     Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
/* 149 */     classMap.put("BGClaimEntryBoList", BGClaimEntryBo.class);
/* 150 */     BGClaimBo bo = (BGClaimBo)JsonUtil.jsonToBean(claimBo, BGClaimBo.class, classMap);
/* 151 */     return NewClaimAppUtil.claimAdd(ctx, bo);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _addAdminOrg(Context ctx, String adminOrgBo) throws BOSException, EASBizException {
/*     */     try {
/* 158 */       logger.error(adminOrgBo);
/* 159 */       NewResultAppUtil.interfaceLog(ctx, "addAdminOrg", adminOrgBo);
/* 160 */       return _innerAddAdminOrg(ctx, adminOrgBo);
/* 161 */     } catch (Exception e) {
/* 162 */       e.printStackTrace();
/* 163 */       logger.error(e);
/* 164 */       return new String[] { "0", "接口调用错误：" + e.getMessage(), "" };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _innerAddAdminOrg(Context ctx, String adminOrgBo) throws BOSException, EASBizException {
/* 171 */     AdminOrgBo bo = (AdminOrgBo)JsonUtil.jsonToBean(adminOrgBo, AdminOrgBo.class);
/* 172 */     return NewOrgAppUtil.addAdminOrg(ctx, bo);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _addPerson(Context ctx, String personBo) throws BOSException, EASBizException {
/*     */     try {
/* 179 */       logger.error(personBo);
/* 180 */       NewResultAppUtil.interfaceLog(ctx, "addPerson", personBo);
/* 181 */       return _innerAddPerson(ctx, personBo);
/* 182 */     } catch (Exception e) {
/* 183 */       e.printStackTrace();
/* 184 */       logger.error(e);
/* 185 */       return new String[] { "0", "接口调用错误：" + e.getMessage(), "" };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _innerAddPerson(Context ctx, String personBo) throws BOSException, EASBizException {
/* 192 */     PersonBo bo = (PersonBo)JsonUtil.jsonToBean(personBo, PersonBo.class);
/* 193 */     return NewPersonAppUtil.addPerson(ctx, bo);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _addPartTime(Context ctx, String partTimeBo) throws BOSException, EASBizException {
/*     */     try {
/* 200 */       logger.error(partTimeBo);
/* 201 */       NewResultAppUtil.interfaceLog(ctx, "addPartTime", partTimeBo);
/* 202 */       return _innerAddPartTime(ctx, partTimeBo);
/* 203 */     } catch (Exception e) {
/* 204 */       e.printStackTrace();
/* 205 */       logger.error(e);
/* 206 */       return new String[] { "0", "接口调用错误：" + e.getMessage(), "" };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected String[] _innerAddPartTime(Context ctx, String partTimeBo) throws BOSException, EASBizException {
/* 213 */     PartTimeBo bo = (PartTimeBo)JsonUtil.jsonToBean(partTimeBo, PartTimeBo.class);
/* 214 */     return NewPersonAppUtil.addPartTime(ctx, bo);
/*     */   }
/*     */ }
