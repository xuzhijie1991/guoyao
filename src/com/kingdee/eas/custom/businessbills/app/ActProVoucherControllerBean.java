package com.kingdee.eas.custom.businessbills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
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

import com.kingdee.eas.fi.gl.VoucherInfo;
import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.base.botp.BOTBillOperStateEnum;
import com.kingdee.eas.base.permission.ContextUtils;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.bos.metadata.bot.BOTRelationInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ActProVoucherControllerBean extends AbstractActProVoucherControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.businessbills.app.ActProVoucherControllerBean");

    
    @Override
    protected void _reverseSave(Context ctx, IObjectPK srcBillPK,
    		IObjectValue srcBillVO, BOTBillOperStateEnum billOperStateEnun,
    		IObjectValue relationInfo, IObjectValue destBillVO)
    		throws BOSException, EASBizException {
    	super._reverseSave(ctx, srcBillPK, srcBillVO, billOperStateEnun, relationInfo,destBillVO);
    	
    }
    @Override
    protected void _reverseSave(Context ctx, IObjectPK pk, IObjectValue model)
    		throws BOSException, EASBizException {
    	super._reverseSave(ctx, pk, model);
    }
    
    @Override
    protected void _reverseSave(Context ctx, IObjectPK srcBillPK,
    		IObjectValue srcBillVO, BOTBillOperStateEnum billOperStateEnum,
    		IObjectValue relationInfo) throws BOSException, EASBizException {
    	//凭证生成后预制证数据状态反写
       	ActProVoucherInfo actProVoucher = (ActProVoucherInfo)srcBillVO;
    	boolean isVoucher = "2652E01E".equals(((BOTRelationInfo) relationInfo).getDestEntityID());
    	//凭证反写
    	if (isVoucher) {
    		if(billOperStateEnum.compareTo(BOTBillOperStateEnum.DELETE) == 0  ){
        		actProVoucher.setVoucherState(voucherState.pro);
    			actProVoucher.setCreatVoucherUserName("");
    			//修改状态
    			SelectorItemCollection sc = new SelectorItemCollection();
    			sc.add(new SelectorItemInfo("voucherState"));
    			sc.add(new SelectorItemInfo("creatVoucherUserName"));
        	}else{
        		actProVoucher.setVoucherState(voucherState.vouchered);
    			actProVoucher.setCreatVoucherUserName(((UserInfo)ctx.get("UserInfo")).getName());
    			//修改状态
    			SelectorItemCollection sc = new SelectorItemCollection();
    			sc.add(new SelectorItemInfo("voucherState"));
    			sc.add(new SelectorItemInfo("creatVoucherUserName"));
        	}
    	}
    	super._reverseSave(ctx, srcBillPK, srcBillVO, billOperStateEnum, relationInfo);
 
    }
}