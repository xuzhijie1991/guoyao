package com.kingdee.eas.base.permission.client;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.kingdee.bos.ctrl.kdf.data.event.RequestRowSetEvent;
import com.kingdee.eas.base.permission.client.SecurityListUI;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;

public class SecurityListUICTEx extends SecurityListUI {

	public SecurityListUICTEx() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public void onLoad() throws Exception {
		// TODO Auto-generated method stub
		super.onLoad();
	}
	@Override
	public void onShow() throws Exception {
		super.onShow();

		tblMain.removeRow(4);
		tblMain.removeRow(4);
	}
	
}
