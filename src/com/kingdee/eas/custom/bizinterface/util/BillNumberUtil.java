package com.kingdee.eas.custom.bizinterface.util;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.framework.CoreBillBaseInfo;
import com.kingdee.bos.Context;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;

/**
 * 获取单据编码规则并生成新编码工具类
 * @author weishengli 
 *
 */
public class BillNumberUtil {
	/**
	 * 获取单据下一个编码（当前编码规则）
	 * @param ctx
	 * @param info
	 * @return
	 */
	public static String getNewNumber(Context ctx,CoreBillBaseInfo info){
		String number = "";
		ICodingRuleManager iCodingRuleManager = null;
		CtrlUnitInfo currentCtrlUnit = ContextUtil.getCurrentCtrlUnit(ctx);
		/*OrgUnitInfo orgUnit = ContextUtil.getCurrentOrgUnit(ctx);
	   if(orgUnit == null) return null;*/
		if(currentCtrlUnit == null){
			return null;
		}
		try {
			iCodingRuleManager = CodingRuleManagerFactory.getLocalInstance(ctx);
			if(iCodingRuleManager.isExist(info, currentCtrlUnit.getId().toString())){
				number = iCodingRuleManager.getNumber(info, currentCtrlUnit.getId().toString());
			}else{
				return null;
			}
		} catch (EASBizException e) {
			e.printStackTrace();
		} catch (BOSException e) {
			e.printStackTrace();
		}

		return number;
	}
}
