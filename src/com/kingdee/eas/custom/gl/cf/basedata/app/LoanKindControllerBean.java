package com.kingdee.eas.custom.gl.cf.basedata.app;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.basedata.ILoanKind;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindCollection;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindFactory;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class LoanKindControllerBean extends AbstractLoanKindControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.cf.basedata.app.LoanKindControllerBean");
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	LoanKindInfo billInfo = (LoanKindInfo) model;
    	String name = billInfo.getName();
    	String number = billInfo.getNumber();
    	if (StringUtils.isEmpty(name) || StringUtils.isEmpty(number)) {
    		throw new EASBizException(new NumericExceptionSubItem("", "请维护借款品种的名称和编码"));
    	}
    	BOSUuid billId = billInfo.getId();
    	ILoanKind localInstance = LoanKindFactory.getLocalInstance(ctx);
    	String oql = "where (name = '" + name +"' or number = '" + number + "')";
    	if (billId != null) {
    		oql = oql + " and id != '" + billId.toString() +"'";
    	}
    	LoanKindCollection collection = localInstance.getLoanKindCollection(oql);
		if (collection != null && collection.size() > 0) {
			throw new EASBizException(new NumericExceptionSubItem("", "借款品种编码为" + number +"或者名称为" + name + "已经维护，请勿重复添加"));
    	}
    	System.out.println("单据ID:" + billId);
    	return super._submit(ctx, model);
    }
}