package com.kingdee.eas.custom.businessbills.client;

import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSUuid;

public class FilterUtil {
	
	public static void  addFilter(BOSUuid cuId,String bizName,KDBizPromptBox promptBox){
		String id = cuId==null?"":cuId.toString();
		EntityViewInfo entity = new EntityViewInfo(); 
    	FilterInfo filter = new FilterInfo();
    	//设置过滤条件 
    	filter.getFilterItems().add(new FilterItemInfo(bizName,true,CompareType.EQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("cu.id",id,CompareType.EQUALS));
    	filter.setMaskString("#0 and #1");
    	entity.setFilter(filter); 
    	promptBox.setEntityViewInfo(entity);
	}
}
