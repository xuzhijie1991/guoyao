package com.kingdee.eas.custom.gl.cf.basedata.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.sql.SQLException;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;
import com.kingdee.bos.sql.ParserException;

import com.kingdee.eas.framework.app.DataBaseControllerBean;
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyCollection;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyEntryCollection;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyEntryInfo;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyFactory;
import com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyInfo;
import com.kingdee.eas.custom.gl.cf.facade.AccruedInterestFacadeHelper;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;

import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ActProTemplateMappingCompanyControllerBean extends AbstractActProTemplateMappingCompanyControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.cf.basedata.app.ActProTemplateMappingCompanyControllerBean");
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	ActProTemplateMappingCompanyInfo billInfo = (ActProTemplateMappingCompanyInfo) model;
    	check(ctx, billInfo);
    	initBaseInfo(ctx, billInfo);
    	return super._save(ctx, model);
    }
    
	@Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	ActProTemplateMappingCompanyInfo billInfo = (ActProTemplateMappingCompanyInfo) model;
    	check(ctx, billInfo);
    	initBaseInfo(ctx, billInfo);
    	return super._submit(ctx, model);
    }
	private void initBaseInfo(Context ctx,
			ActProTemplateMappingCompanyInfo billInfo) {
		// TODO Auto-generated method stub
		PrefabricatedCertMappingInfo template = billInfo.getTemplate();
		String number = template.getNumber();
		String name = template.getTemplateName();
		billInfo.setNumber(number);
		billInfo.setName(name);
	}
    private void check(Context ctx, ActProTemplateMappingCompanyInfo billInfo) throws EASBizException, BOSException{
    	PrefabricatedCertMappingInfo template = billInfo.getTemplate();
    	if (template == null) {
    		throw new EASBizException(new NumericExceptionSubItem("", "预制证模板为必填项"));
    	}
    	String condition = "where template.id = '" + template.getId().toString() + "'";
    	if (billInfo.getId() != null) {
    		condition = condition + " and id != '" + billInfo.getId().toString() + "'";
    	}
    	IActProTemplateMappingCompany instance = ActProTemplateMappingCompanyFactory.getLocalInstance(ctx);
    	ActProTemplateMappingCompanyCollection col = instance.getActProTemplateMappingCompanyCollection(condition);
    	if (col.size() > 0) {
    		throw new EASBizException(new NumericExceptionSubItem("", "预制证模板已存在，请重新维护"));
    	}
    	String billType = template.getDescription();
    	ActProTemplateMappingCompanyEntryCollection entry = billInfo.getEntry();
    	StringBuilder sb = new StringBuilder();
		
    	for (int i = 0; i < entry.size(); i++) {
    		ActProTemplateMappingCompanyEntryInfo entryInfo = entry.get(i);
    		CompanyOrgUnitInfo unitInfo = entryInfo.getCompany();
    		if (unitInfo == null) {
    			sb.append("第").append(entryInfo.getSeq()).append("行的公司未填写;");
    			continue;
    		}
    		if (entryInfo.isDisable()) {
    			continue;
    		}
    		
    		String sql = "/*dialect*/select a.fnumber number from T_BAS_ActPTMC a " + 
    			"left join T_BAS_ActPTMCE b " + 
    			"on a.fid = b.fparentid " + 
    			"left join T_BAS_PrefabricatedCertMapping c " + 
    			"on a.FTemplateID = c.fid " + 
    			"where c.FDESCRIPTION_l2  = '" + billType + "' and a.fid <> '" + billInfo.getId().toString() + "' " + 
    			"and b.FCompanyID = '" + unitInfo.getId().toString() + "' and b.FDisable = 0";
    		IRowSet rowSet = DbUtil.executeQuery(ctx, sql);
    		try {
				while (rowSet.next()) {
					sb.append("第").append(entryInfo.getSeq()).append("行的公司已经维护").append(billType).append("单据的配置，配置表编码为：").append(rowSet.getString("number")).append(";");
				}
			} catch (SQLException e1) {
				throw new EASBizException(new NumericExceptionSubItem("", "明细查询异常：" + e1.getMessage()));
			}
    	}
    	if (!StringUtils.isEmpty(sb.toString())) {
    		throw new EASBizException(new NumericExceptionSubItem("", "明细检查异常，请先处理：" + sb.toString()));
    	}
    }
}