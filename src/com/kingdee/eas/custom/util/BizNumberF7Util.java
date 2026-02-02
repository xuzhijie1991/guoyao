package com.kingdee.eas.custom.util;

import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.ui.face.IUIObject;
import com.kingdee.eas.fm.common.client.FMDefaultQueryProcessor;

public class BizNumberF7Util extends FMDefaultQueryProcessor{


	public IUIObject owner;
	
	public void BizNumberF7Util() {
		
	}
 
	public BizNumberF7Util(IUIObject owner) {
		this.owner = owner;
	}
 
	/**
	 * 通用过滤时，如果选取了损益期间
	 * 将损益期间按照组织进行过滤
	 */
	public void process() throws Exception {
 
		super.process();
		Object editor = getEditor();
		if (!(editor instanceof KDBizPromptBox)) return;
		KDBizPromptBox f7 = (KDBizPromptBox) editor;
		String query = f7.getQueryInfo();
		if (query == null || query.trim().length() == 0) {
			return;
		}
 
		if ("com\\kingdee\\eas\\custom\\businessbills\\app\\TenantContractQuery".equalsIgnoreCase(query)) {
			EntityViewInfo view = new EntityViewInfo();
			FilterInfo filter = new FilterInfo();
			filter.getFilterItems().add(new FilterItemInfo("isLast", true));
			view.setFilter(filter);
			f7.setEntityViewInfo(view);
			
		}
 
	}
}
