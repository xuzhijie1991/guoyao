/**
 * output package name
 */
package com.kingdee.eas.custom.gl.dei.basedata.client;

import java.awt.event.ActionEvent;

import org.apache.log4j.Logger;

import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;

/**
 * output class name
 */
public class ParamsConfigListUI extends AbstractParamsConfigListUI {
	private static final Logger logger = CoreUIObject
			.getLogger(ParamsConfigListUI.class);

	/**
	 * output class constructor
	 */
	public ParamsConfigListUI() throws Exception {
		super();
	}

	/**
	 * output storeFields method
	 */
	public void storeFields() {
		super.storeFields();
	}

	@Override
	public void actionRefresh_actionPerformed(ActionEvent e) throws Exception {
		// TODO Auto-generated method stub
		super.actionRefresh_actionPerformed(e);
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface()
			throws Exception {
		return com.kingdee.eas.custom.gl.dei.basedata.ParamsConfigFactory
				.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData() {
		com.kingdee.eas.custom.gl.dei.basedata.ParamsConfigInfo objectValue = new com.kingdee.eas.custom.gl.dei.basedata.ParamsConfigInfo();

		return objectValue;
	}

}