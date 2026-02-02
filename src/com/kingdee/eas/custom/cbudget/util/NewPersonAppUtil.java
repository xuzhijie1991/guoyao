/*     */ package com.kingdee.eas.custom.cbudget.util;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.util.BOSUuid;
/*     */ import com.kingdee.eas.base.permission.UserInfo;
/*     */ import com.kingdee.eas.basedata.org.AdminOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.PositionInfo;
/*     */ import com.kingdee.eas.basedata.org.PositionMemberFactory;
/*     */ import com.kingdee.eas.basedata.org.PositionMemberInfo;
/*     */ import com.kingdee.eas.basedata.person.Genders;
/*     */ import com.kingdee.eas.basedata.person.PersonFactory;
/*     */ import com.kingdee.eas.basedata.person.PersonInfo;
/*     */ import com.kingdee.eas.basedata.person.PersonStates;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.custom.cbudget.bo.PartTimeBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.PersonBo;
/*     */ import com.kingdee.eas.framework.CoreBaseInfo;
/*     */ import com.kingdee.eas.hr.base.EmployeeTypeInfo;
/*     */ import com.kingdee.util.NumericExceptionSubItem;
/*     */ import java.sql.Timestamp;
/*     */ 
/*     */ public class NewPersonAppUtil {
/*     */   public static String[] addPerson(Context ctx, PersonBo personBo) throws BOSException, EASBizException {
/*  26 */     String id = innerAddPerson(ctx, personBo);
/*  27 */     return new String[] { "1", "", id };
/*     */   }
/*     */   
/*     */   private static String innerAddPerson(Context ctx, PersonBo personBo) throws BOSException, EASBizException {
/*  31 */     Timestamp currentTime = new Timestamp(System.currentTimeMillis());
/*  32 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
/*     */     
/*  34 */     if (StringUtil.isEmpty4JSON(personBo.getNumber())) {
/*  35 */       throw new CustomException(new NumericExceptionSubItem(
/*  36 */             "800", "Number不能为空"));
/*     */     }
/*     */     
/*  39 */     PersonInfo pInfo = CommonUtil.getPersonInfoByNumber(ctx, personBo.getNumber());
/*  40 */     if (pInfo != null) {
/*  41 */       throw new CustomException(new NumericExceptionSubItem(
/*  42 */             "800", "系统中已存在此编码的职员"));
/*     */     }
/*     */     
/*  45 */     if (StringUtil.isEmpty4JSON(personBo.getName())) {
/*  46 */       throw new CustomException(new NumericExceptionSubItem(
/*  47 */             "800", "Name不能为空"));
/*     */     }
/*     */     
/*  50 */     if (personBo.getGender() != 1 && personBo.getGender() != 2) {
/*  51 */       throw new CustomException(new NumericExceptionSubItem(
/*  52 */             "800", "Gender只能是固定值1或2"));
/*     */     }
/*     */     
/*  55 */     if (personBo.getBirth() == null)
/*     */     {
/*     */       
/*  58 */       personBo.setBirth(DateUtil.convert2Date("1900-01-01", "yyyy-mm-dd"));
/*     */     }
/*     */     
/*  61 */     if (StringUtil.isEmpty4JSON(personBo.getOrgUnit())) {
/*  62 */       throw new CustomException(new NumericExceptionSubItem(
/*  63 */             "800", "OrgUnit不能为空"));
/*     */     }
/*     */     
/*  66 */     AdminOrgUnitInfo orgUnit = CommonUtil.getAdminOrgUnitInfoByNumber(ctx, personBo.getOrgUnit());
/*  67 */     if (orgUnit == null) {
/*  68 */       throw new CustomException(new NumericExceptionSubItem(
/*  69 */             "800", "系统中找不到orgUnit对应的部门"));
/*     */     }
/*     */     
/*  72 */     String posName = ParamUtil.getSystemParameterValue(ctx, "CBG_DEFAULT_POS_NAME");
/*  73 */     if (StringUtil.isEmpty4JSON(posName)) {
/*  74 */       throw new CustomException(new NumericExceptionSubItem(
/*  75 */             "800", "默认职位名称没有配置，请联系管理员"));
/*     */     }
/*  77 */     PositionInfo posInfo = CommonUtil.getPositionInfoByName(ctx, posName, orgUnit);
/*  78 */     if (posInfo == null) {
/*  79 */       throw new CustomException(new NumericExceptionSubItem(
/*  80 */             "800", "该部门下没有默认职位，请联系管理员"));
/*     */     }
/*     */     
/*  83 */     EmployeeTypeInfo empType = CommonUtil.getDefaultEmployeeType(ctx);
/*     */     
/*  85 */     PersonInfo personInfo = new PersonInfo();
/*  86 */     personInfo.setId(BOSUuid.create(personInfo.getBOSType()));
/*  87 */     personInfo.setCreator(userInfo);
/*  88 */     personInfo.setCreateTime(currentTime);
/*  89 */     personInfo.setLastUpdateUser(userInfo);
/*  90 */     personInfo.setLastUpdateTime(currentTime);
/*  91 */     personInfo.setNumber(personBo.getNumber());
/*  92 */     personInfo.setName(personBo.getName());
/*  93 */     personInfo.setEmployeeType(empType);
/*  94 */     personInfo.setState(PersonStates.Enable);
/*     */     
/*  96 */     personInfo.setBirthday(personBo.getBirth());
/*  97 */     personInfo.setGender(Genders.getEnum(personBo.getGender()));
/*     */     
/*  99 */     PositionMemberInfo pmInfo = new PositionMemberInfo();
/* 100 */     pmInfo.setId(BOSUuid.create(pmInfo.getBOSType()));
/* 101 */     pmInfo.setPosition(posInfo);
/* 102 */     pmInfo.setPerson(personInfo);
/* 103 */     pmInfo.setIsPrimary(true);
/* 104 */     pmInfo.put("NO_CHECK", "TRUE");
/*     */     
/* 106 */     IObjectPK pk = PersonFactory.getLocalInstance(ctx).addnew((CoreBaseInfo)personInfo);
/* 107 */     PositionMemberFactory.getLocalInstance(ctx).addnew((CoreBaseInfo)pmInfo);
/* 108 */     return pk.getKeyValue("id").toString();
/*     */   }
/*     */   
/*     */   public static String[] addPartTime(Context ctx, PartTimeBo partTimeBo) throws BOSException, EASBizException {
/* 112 */     String id = innerAddPartTime(ctx, partTimeBo);
/* 113 */     return new String[] { "1", "", id };
/*     */   }
/*     */   
/*     */   private static String innerAddPartTime(Context ctx, PartTimeBo partTimeBo) throws BOSException, EASBizException {
/* 117 */     Timestamp currentTime = new Timestamp(System.currentTimeMillis());
/* 118 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
/*     */     
/* 120 */     if (StringUtil.isEmpty4JSON(partTimeBo.getNumber())) {
/* 121 */       throw new CustomException(new NumericExceptionSubItem(
/* 122 */             "800", "Number不能为空"));
/*     */     }
/*     */     
/* 125 */     PersonInfo personInfo = CommonUtil.getPersonInfoByNumberOnlyId(ctx, partTimeBo.getNumber());
/* 126 */     if (personInfo == null) {
/* 127 */       throw new CustomException(new NumericExceptionSubItem(
/* 128 */             "800", "系统中找不到Number对应的职员"));
/*     */     }
/*     */     
/* 131 */     if (StringUtil.isEmpty4JSON(partTimeBo.getOrgUnit())) {
/* 132 */       throw new CustomException(new NumericExceptionSubItem(
/* 133 */             "800", "Number不能为空"));
/*     */     }
/*     */     
/* 136 */     AdminOrgUnitInfo adminOrg = CommonUtil.getAdminOrgUnitInfoByNumberOnlyId(ctx, partTimeBo.getOrgUnit());
/* 137 */     if (adminOrg == null) {
/* 138 */       throw new CustomException(new NumericExceptionSubItem(
/* 139 */             "800", "系统中找不到OrgUnit对应的部门"));
/*     */     }
/*     */     
/* 142 */     String posName = ParamUtil.getSystemParameterValue(ctx, "CBG_DEFAULT_POS_NAME");
/* 143 */     if (StringUtil.isEmpty4JSON(posName)) {
/* 144 */       throw new CustomException(new NumericExceptionSubItem(
/* 145 */             "800", "默认职位名称没有配置，请联系管理员"));
/*     */     }
/* 147 */     PositionInfo posInfo = CommonUtil.getPositionInfoByName(ctx, posName, adminOrg);
/* 148 */     if (posInfo == null) {
/* 149 */       throw new CustomException(new NumericExceptionSubItem(
/* 150 */             "800", "该部门下没有默认职位，请联系管理员"));
/*     */     }
/*     */     
/* 153 */     PositionMemberInfo pmInfo = new PositionMemberInfo();
/* 154 */     pmInfo.setId(BOSUuid.create(pmInfo.getBOSType()));
/* 155 */     pmInfo.setPosition(posInfo);
/* 156 */     pmInfo.setPerson(personInfo);
/* 157 */     pmInfo.setIsPrimary(false);
/* 158 */     pmInfo.put("NO_CHECK", "TRUE");
/*     */     
/* 160 */     IObjectPK pk = PositionMemberFactory.getLocalInstance(ctx).addnew((CoreBaseInfo)pmInfo);
/* 161 */     return pk.getKeyValue("id").toString();
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\NewPersonAppUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */