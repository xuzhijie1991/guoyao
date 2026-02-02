/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.custom.gl.cf.BillTypeEnum;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.framework.report.util.RptParams;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;

/**
 * output class name
 */
public class ArcVoucherMgPlatformFilterUI extends
		AbstractArcVoucherMgPlatformFilterUI {
	private static final Logger logger = CoreUIObject
			.getLogger(ArcVoucherMgPlatformFilterUI.class);

	/**
	 * output class constructor
	 */
	public ArcVoucherMgPlatformFilterUI() throws Exception {
		super();
		String checkViewSql = "SELECT 1 AS isExistView FROM sys.views WHERE name='cv_zc_acrVoucher'";
		IRowSet rsView = null;
		try {
			rsView = SQLExecutorFactory.getRemoteInstance(checkViewSql).executeSQL();
		} catch (BOSException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		if (rsView != null && rsView.size() <= 0) {
			MsgBox.showInfo("cv_zc_acrVoucher视图未初始化，请检查！");
			SysUtil.abort();
		}
	}

	/**
	 * output storeFields method
	 */
	public void storeFields() {
		super.storeFields();
	}

	@Override
	public void onLoad() throws Exception {
		// TODO Auto-generated method stub
		super.onLoad();
		//删除单体银行提款变更
		billType.removeItemAt(2);
		btnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				billType.setSelectedItem(BillTypeEnum.NULL);
				number.setText(null);
				contractNum.setText(null);
				isGenVoucher.setSelected(false);
				isSameIndustry.setSelectedItem(YesOrNoEnum.NULL);
				isPledge.setSelectedItem(YesOrNoEnum.NULL);
				isBail.setSelectedItem(YesOrNoEnum.NULL);
				loanType.setSelectedItem(LoanTypeEnum.NULL);
				cbDataSource.setSelectedItem(DataSouceEnum.NULL);
				isGD.setSelected(false);
			}
		});
		
		
	}
	@Override
	public RptParams getCustomCondition() {
		// TODO Auto-generated method stub
		RptParams biRptParam = new RptParams();
		biRptParam.setObject("billType", this.billType.getSelectedItem());
		biRptParam.setObject("number", this.number.getText());
		biRptParam.setObject("contractNum", this.contractNum.getText());
		biRptParam.setObject("isSameIndustry", this.isSameIndustry.getSelectedItem());
		biRptParam.setObject("isPledge", this.isPledge.getSelectedItem());
		biRptParam.setObject("isBail", this.isBail.getSelectedItem());
		biRptParam.setObject("isGenVoucher", this.isGenVoucher.getSelected());
		biRptParam.setObject("loanType", this.loanType.getSelectedItem());
		biRptParam.setObject("dataSource", this.cbDataSource.getSelectedItem());
		biRptParam.setObject("isGD", this.isGD.getSelected());
		return biRptParam;
	}

	@Override
	public void onInit(RptParams arg0) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setCustomCondition(RptParams arg0) {
		// TODO Auto-generated method stub
		
	}
	
}