package com.kingdee.eas.custom.gl.autovoucher.util;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.base.permission.IPermission;
import com.kingdee.eas.base.permission.PermissionFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;

public class AVCommonUtils {

	
	public static boolean isHasPer(String itemStr) {
		String userId = SysContext.getSysContext().getCurrentUserInfo().getId()
				.toString();
		String orgId = SysContext.getSysContext().getCurrentOrgUnit().getId()
				.toString();
		try {
			IPermission permission = PermissionFactory.getRemoteInstance();
			return permission.hasFunctionPermission(new ObjectUuidPK(userId),
					new ObjectUuidPK(orgId), itemStr);
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
}
