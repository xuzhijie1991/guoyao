package com.kingdee.eas.tm.im.client;

import java.awt.event.ActionEvent;

import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;

public class MakeInvoiceEditUICTEx extends MakeInvoiceEditUI{

	public MakeInvoiceEditUICTEx() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	@Override
	public void actionRedInvoice_actionPerformed(ActionEvent e)
			throws Exception {
		// TODO Auto-generated method stub
		try {
			DeiUtil.isDei(editData.getId().toString());
		} catch (Exception e4) {
			MsgBox.showInfo(e4.getMessage());
			SysUtil.abort();
		}
		super.actionRedInvoice_actionPerformed(e);
	}
}
