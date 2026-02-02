/**
 * output package name
 */
package com.kingdee.eas.custom.gl.dei.tool.client;

import java.awt.event.*;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.client.f7.NewCompanyF7;
import com.kingdee.eas.cp.bc.ExpenseAccountBill;
import com.kingdee.eas.cp.bc.ExpenseAccountBillInfo;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class CheckLogin4CompanyUI extends AbstractCheckLogin4CompanyUI
{
    private static final Logger logger = CoreUIObject.getLogger(CheckLogin4CompanyUI.class);
    
    /**
     * output class constructor
     */
    public CheckLogin4CompanyUI() throws Exception
    {
        super();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	initCompanyF7();
    	bindEvent();
    }

	private void bindEvent() {
		// TODO Auto-generated method stub
		this.btnOK.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					btnOK();
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
					MsgBox.showError(e1.getMessage());
				} catch (UnsupportedEncodingException e2) {
					// TODO Auto-generated catch block
					e2.printStackTrace();
					MsgBox.showError(e2.getMessage());
				}
			}

			

		});
		
		this.btnQueryLimit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					queryLimit();
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
					MsgBox.showError(e1.getMessage());
				} catch (UnsupportedEncodingException e2) {
					// TODO Auto-generated catch block
					e2.printStackTrace();
					MsgBox.showError(e2.getMessage());
				}
			}

			

		});
	}
	
	
	private void queryLimit() throws BOSException, UnsupportedEncodingException {
		// TODO Auto-generated method stub
		Object companyObj = this.company.getValue();
		String taxNo = this.taxNumber.getText();
		if (companyObj == null && StringUtils.isEmpty(taxNo)) {
			MsgBox.showWarning("请选择公司或者输入税号");
			return;
		}
		if (companyObj != null) {
			CompanyOrgUnitInfo company = (CompanyOrgUnitInfo)companyObj;
			String companyID = company.getId().toString();
			CompanyOrgUnitInfo unitInfo = CompanyOrgUnitFactory.getRemoteInstance().getCompanyOrgUnitCollection("select id, name, taxNumber where id = '" + companyID + "'").get(0);
			String taxNumber = unitInfo.getTaxNumber();
			String companyName = unitInfo.getName();
			if (StringUtils.isEmpty(taxNumber)) {
				MsgBox.showWarning("请前往维护" + companyName + "的税号，或者手动输入税号进行查询");
				return;
			}
			taxNo = taxNumber;
		} 
		JSONObject param = new JSONObject();
		param.put("taxpayerId", taxNo.trim());
		String responStr = DegitalElecInvoiceFacadeFactory.getRemoteInstance().callXH("CREDITLINE.QUERY", JSONObject.toJSONString(param));
		JSONObject result = (JSONObject) JSONObject.parseObject(responStr);
		Boolean success = result.getBoolean("success");
		if (success) {
			String dataTemp = result.getString("data");
			JSONObject json = JSONObject.parseObject(DeiUtil.getDecodeBase64(null, dataTemp));
			BigDecimal totalVolume = json.getBigDecimal("totalVolume");
			BigDecimal availableVolume = json.getBigDecimal("availableVolume");
			MsgBox.showInfo("查询成功，总额度" + totalVolume + "，可用额度" + availableVolume);
		} else {
			String msg = result.getString("message");
			MsgBox.showInfo(msg);
		}
		
	}
	
	private void btnOK() throws BOSException, UnsupportedEncodingException {
		// TODO Auto-generated method stub
		Object companyObj = this.company.getValue();
		String taxNo = this.taxNumber.getText();
		if (companyObj == null && StringUtils.isEmpty(taxNo)) {
			MsgBox.showWarning("请选择公司或者输入税号");
			return;
		}
		if (companyObj != null) {
			CompanyOrgUnitInfo company = (CompanyOrgUnitInfo)companyObj;
			String companyID = company.getId().toString();
			CompanyOrgUnitInfo unitInfo = CompanyOrgUnitFactory.getRemoteInstance().getCompanyOrgUnitCollection("select id, name, taxNumber where id = '" + companyID + "'").get(0);
			String taxNumber = unitInfo.getTaxNumber();
			String companyName = unitInfo.getName();
			if (StringUtils.isEmpty(taxNumber)) {
				MsgBox.showWarning("请前往维护" + companyName + "的税号，或者手动输入税号进行查询");
				return;
			}
			taxNo = taxNumber;
		} 
		JSONObject param = new JSONObject();
		param.put("taxpayerId", taxNo.trim());
		param.put("checkAuth", true);
		String responStr = DegitalElecInvoiceFacadeFactory.getRemoteInstance().callXH("ALLE.LOGIN.CHECK", JSONObject.toJSONString(param));
		JSONObject result = (JSONObject) JSONObject.parseObject(responStr);
		Boolean success = result.getBoolean("success");
		if (success) {
			
			String dataTemp = result.getString("data");
			JSONObject json = JSONObject.parseObject(DeiUtil.getDecodeBase64(null, dataTemp));
			int selected = this.isOpenUrl.getSelected();
			if (selected == 16) {
				Boolean needAuth = json.getBoolean("needAuth");
				if (!needAuth) {
					MsgBox.showInfo("已登录税局");
					return;
				} else {
					MsgBox.showInfo("未登录，请登录并且认证");
				}
			}
	    	String baseUrl = json.getString("loginWebUrl");
			FrameWorkUtils.openByDefaultBrowser(baseUrl );
		} else {
			String msg = result.getString("message");
			MsgBox.showInfo(msg);
		}
		
	}
	private void initCompanyF7() {
		// TODO Auto-generated method stub
		NewCompanyF7 comF7 = new NewCompanyF7(this);
		comF7.setNeedConsiderFaultTree(false);
		comF7.setMultiSelect(false);
		this.company.setEditable(true);
        this.company.setEditFormat("$number$");
        this.company.setCommitFormat("$number$");
        this.company.setDisplayFormat("$name$");
		this.company.setSelector(comF7);
		this.company.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyQuery");
	}
    
    
}