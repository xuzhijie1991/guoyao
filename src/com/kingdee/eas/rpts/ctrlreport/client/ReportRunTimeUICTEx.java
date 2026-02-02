package com.kingdee.eas.rpts.ctrlreport.client;

import java.util.Map;

import com.kingdee.bos.ctrl.swing.KDWorkButton;

public class ReportRunTimeUICTEx extends ReportRunTimeUI {
	//public boolean mbForInvoieRemark=false;
	//public KDWorkButton ckdwbRemark=null;
	public ReportRunTimeUICTEx() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public void onLoad() throws Exception {
		if ("发票信息表".equals(getUIContext().get("MainMenuName"))&&true)
			mbForInvoieRemark=true;
		// TODO Auto-generated method stub
		super.onLoad();
		if (mbForInvoieRemark)
			Init4Invoice();
	}
	public void Init4Invoice()
	{
		//ckdwbRemark=new KDWorkButton("保存备注");
		//toolBar.add(ckdwbRemark);
	}

}
