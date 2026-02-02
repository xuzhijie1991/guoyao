/**
 * output package name
 */
package com.kingdee.eas.custom.gl.ebd.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;
import com.kingdee.bos.ctrl.kdf.table.KDTable;

/**
 * 费用细分所在地映射维护
 */
public class CostMapEditUI extends AbstractCostMapEditUI
{
	private static final Logger logger = CoreUIObject.getLogger(CostMapEditUI.class);

	/**
	 * output class constructor
	 */
	public CostMapEditUI() throws Exception
	{
		super();
	}


	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		kdtEntrys_detailPanel.setTitle("明细数据");
	}


	/**
	 * output loadFields method
	 */
	public void loadFields()
	{
		super.loadFields();
	}

	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}


	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.gl.ebd.CostMapFactory.getRemoteInstance();
	}

	/**
	 * output createNewDetailData method
	 */
	protected IObjectValue createNewDetailData(KDTable table)
	{

		return null;
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.gl.ebd.CostMapInfo objectValue = new com.kingdee.eas.custom.gl.ebd.CostMapInfo();
		objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));

		return objectValue;
	}

}