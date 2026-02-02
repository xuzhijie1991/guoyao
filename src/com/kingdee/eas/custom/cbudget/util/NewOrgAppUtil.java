/*     */ package com.kingdee.eas.custom.cbudget.util;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.util.BOSUuid;
/*     */ import com.kingdee.eas.base.permission.UserInfo;
/*     */ import com.kingdee.eas.basedata.org.AdminOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.BizParentAndDelegateInfo;
/*     */ import com.kingdee.eas.basedata.org.FullOrgUnitFactory;
/*     */ import com.kingdee.eas.basedata.org.FullOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.OUPartAdminInfo;
/*     */ import com.kingdee.eas.basedata.org.OrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.OrgUnitLayerTypeInfo;
/*     */ import com.kingdee.eas.basedata.org.OrgUnitRelationCollection;
/*     */ import com.kingdee.eas.basedata.org.PositionFactory;
/*     */ import com.kingdee.eas.basedata.org.PositionInfo;
/*     */ import com.kingdee.eas.basedata.org.helper.OrgTypeHelper;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.custom.cbudget.bo.AdminOrgBo;
/*     */ import com.kingdee.eas.framework.CoreBaseInfo;
/*     */ import com.kingdee.util.NumericExceptionSubItem;
/*     */ import java.sql.Timestamp;
/*     */ 
/*     */ public class NewOrgAppUtil {
/*     */   public static String[] addAdminOrg(Context ctx, AdminOrgBo adminOrgBo) throws BOSException, EASBizException {
/*  27 */     String id = innerAddAdminOrg(ctx, adminOrgBo);
/*  28 */     return new String[] { "1", "", id };
/*     */   }
/*     */   
/*     */   private static String innerAddAdminOrg(Context ctx, AdminOrgBo adminOrgBo) throws BOSException, EASBizException {
/*  32 */     Timestamp currentTime = new Timestamp(System.currentTimeMillis());
/*  33 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
/*     */     
/*  35 */     if (StringUtil.isEmpty4JSON(adminOrgBo.getNumber())) {
/*  36 */       throw new CustomException(new NumericExceptionSubItem(
/*  37 */             "800", "Number不能为空"));
/*     */     }
/*     */     
/*  40 */     AdminOrgUnitInfo adminOrgUnitInfo = CommonUtil.getAdminOrgUnitInfoByNumberOnlyId(ctx, adminOrgBo.getNumber());
/*  41 */     if (adminOrgUnitInfo != null) {
/*  42 */       throw new CustomException(new NumericExceptionSubItem(
/*  43 */             "800", "系统中已存在Number相同的部门，不能重复添加"));
/*     */     }
/*     */     
/*  46 */     if (StringUtil.isEmpty4JSON(adminOrgBo.getName())) {
/*  47 */       throw new CustomException(new NumericExceptionSubItem(
/*  48 */             "800", "Name不能为空"));
/*     */     }
/*     */     
/*  51 */     if (StringUtil.isEmpty4JSON(adminOrgBo.getParentNumber())) {
/*  52 */       throw new CustomException(new NumericExceptionSubItem(
/*  53 */             "800", "ParentNumber不能为空"));
/*     */     }
/*     */     
/*  56 */     AdminOrgUnitInfo parentAdminOrgUnitInfo = CommonUtil.getAdminOrgUnitInfoByNumberOnlyId(ctx, adminOrgBo.getParentNumber());
/*  57 */     if (parentAdminOrgUnitInfo == null) {
/*  58 */       throw new CustomException(new NumericExceptionSubItem(
/*  59 */             "800", "找不到ParentNumber对应的上级部门"));
/*     */     }
/*  61 */     FullOrgUnitInfo parentFullOrgUnitInfo = CommonUtil.getFullOrgUnitInfoByNumberOnlyIdWithCU(ctx, adminOrgBo.getParentNumber());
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
/*  74 */     FullOrgUnitInfo info = new FullOrgUnitInfo();
/*  75 */     info.setId(BOSUuid.create(info.getBOSType()));
/*  76 */     info.setCreator(userInfo);
/*  77 */     info.setCreateTime(currentTime);
/*  78 */     info.setLastUpdateUser(userInfo);
/*  79 */     info.setLastUpdateTime(currentTime);
/*  80 */     info.setNumber(adminOrgBo.getNumber());
/*  81 */     info.setName(adminOrgBo.getName());
/*     */     
/*  83 */     BizParentAndDelegateInfo pdValueInfo = new BizParentAndDelegateInfo();
/*  84 */     pdValueInfo.setAdminParent((OrgUnitInfo)parentAdminOrgUnitInfo);
/*     */     
/*  86 */     info.setParent(parentFullOrgUnitInfo);
/*  87 */     info.setCU(parentFullOrgUnitInfo.getCU());
/*     */     
/*  89 */     OrgUnitLayerTypeInfo orgUnitLayerTypeInfo = CommonUtil.getOrgUnitLayerTypeInfoForDepartment(ctx);
/*  90 */     OUPartAdminInfo uUPartAdminInfo = new OUPartAdminInfo();
/*  91 */     uUPartAdminInfo.setUnitLayerType(orgUnitLayerTypeInfo);
/*     */     
/*  93 */     info.setIsAdminOrgUnit(true);
/*  94 */     info.setPartAdmin(uUPartAdminInfo);
/*  95 */     info.put("PDValueInfo", pdValueInfo);
/*  96 */     OrgUnitRelationCollection delegateCol = pdValueInfo.getDelegateCollection();
/*  97 */     delegateCol.copyNewToOld();
/*  98 */     info.setSyncOldValue(false);
/*  99 */     info.setOrgTypeStr(OrgTypeHelper.createOrgTypeStr(info));
/*     */     
/* 101 */     IObjectPK pk = FullOrgUnitFactory.getLocalInstance(ctx).addnew((CoreBaseInfo)info);
/*     */ 
/*     */     
/* 104 */     String posName = ParamUtil.getSystemParameterValue(ctx, "CBG_DEFAULT_POS_NAME");
/* 105 */     if (StringUtil.isEmpty4JSON(posName)) {
/* 106 */       throw new EASBizException(new NumericExceptionSubItem(
/* 107 */             "800", "默认职位名称没有配置，请联系管理员"));
/*     */     }
/* 109 */     PositionInfo parentPosInfo = CommonUtil.getPositionInfoByName(ctx, posName, parentAdminOrgUnitInfo);
/* 110 */     if (parentPosInfo == null) {
/* 111 */       throw new EASBizException(new NumericExceptionSubItem(
/* 112 */             "800", "上级组织没有默认职位，无法创建"));
/*     */     }
/*     */     
/* 115 */     AdminOrgUnitInfo currentAdminOrg = CommonUtil.getAdminOrgUnitInfoByNumberOnlyId(ctx, adminOrgBo.getNumber());
/* 116 */     PositionInfo posInfo = new PositionInfo();
/* 117 */     posInfo.setCreator(userInfo);
/* 118 */     posInfo.setCreateTime(currentTime);
/* 119 */     posInfo.setLastUpdateUser(userInfo);
/* 120 */     posInfo.setLastUpdateTime(currentTime);
/* 121 */     posInfo.setAdminOrgUnit(currentAdminOrg);
/* 122 */     posInfo.setParent(parentPosInfo);
/* 123 */     posInfo.setNumber("ORG-" + adminOrgBo.getNumber());
/* 124 */     posInfo.setName(posName);
/* 125 */     PositionFactory.getLocalInstance(ctx).addnew((CoreBaseInfo)posInfo);
/*     */     
/* 127 */     return pk.getKeyValue("id").toString();
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\NewOrgAppUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */