/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.custom.gl.cf.ArcVoucherCFFacadeFactory;
import com.kingdee.eas.custom.gl.cf.utils.GenerateVoucherTempUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class SingleBankApplyListUI extends AbstractSingleBankApplyListUI
{
    private static final Logger logger = CoreUIObject.getLogger(SingleBankApplyListUI.class);
 
    
    KDWorkButton btnGenerateProVoucher = new KDWorkButton();
    
    /**
     * output class constructor
     */
    public SingleBankApplyListUI() throws Exception
    {
        super();
        btnGenerateProVoucher.setVisible(true);
		btnGenerateProVoucher.setEnabled(true);
		btnGenerateProVoucher.setName("btnGenerateProVoucher");
		btnGenerateProVoucher.setText("生成预制证");
		btnGenerateProVoucher.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnGenerateProVoucher.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("生成预制证");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在生成预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
						for (int i = 0; i < selectedIdValues.size(); i++) {
							String billId = selectedIdValues.get(i).toString();
							String tempTypeStr = ArcVoucherCFFacadeFactory.getRemoteInstance().getDefaultTemplateNum(billId);
							String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(billId, null, tempTypeStr,null);
							if (generateVoucherTemp.length() > 0) {
								errorMsg.append(generateVoucherTemp);
							}
							
						}
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分单据生成预制证失败，请查看详细信息！", isSuccess.toString(), 5);
						}else{
							MsgBox.showInfo("生成预制证成功！");
						}
					}
				});
				dialog.show();
			}
		});
    }

    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	ClientUtils.listNumberFormat(tblMain, new String[]{"amount", "loanAmount"});
    	ClientUtils.setWidth150(tblMain, new String[]{"number", "createTime", "bank.name"});
    	ClientUtils.setWidth200(tblMain, new String[]{"account.name", "accountNum", "company.name"});
    	ClientUtils.setWidthCustom(tblMain, new String[]{"contractNum", "loanNum"}, 230);
    	ClientUtils.setWidthCustom(tblMain, new String[] { "isSameIndustry",
				"isPledge", "isBail", "period.number", "isAccrue", "currency.name", "loanType", "loanKind" }, 70);
    }
    @Override
    protected void beforeExcutQuery(EntityViewInfo arg0) {
    	// TODO Auto-generated method stub
    	SorterItemInfo sorter = new SorterItemInfo("createTime");
    	sorter.setSortType(SortType.DESCEND);
    	arg0.getSorter().add(sorter);
    	super.beforeExcutQuery(arg0);
    }
    
    @Override
    public void initUIToolBarLayout() {
    	// TODO Auto-generated method stub
    	super.initUIToolBarLayout();
//        this.toolBar.add(btnGenerateProVoucher);
    }
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output tblMain_tableClicked method
     */
    protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
        super.tblMain_tableClicked(e);
    }

    /**
     * output tblMain_tableSelectChanged method
     */
    protected void tblMain_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
    {
        super.tblMain_tableSelectChanged(e);
    }

    /**
     * output menuItemImportData_actionPerformed method
     */
    protected void menuItemImportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.menuItemImportData_actionPerformed(e);
    }


    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.SingleBankApplyFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.SingleBankApplyInfo objectValue = new com.kingdee.eas.custom.gl.cf.SingleBankApplyInfo();
		
        return objectValue;
    }
    @Override
	protected FilterInfo getDefaultFilterForQuery() {
		FilterInfo filter = new FilterInfo();
    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
    	String id=companyFI.getId().toString();
    	String longNumber = companyFI.getLongNumber().toString()+"%";
    	//是否是虚体 
    	//是：true 否：false 
    	if(!companyFI.isIsBizUnit()){
    		filter.getFilterItems().add(new FilterItemInfo("company.longNumber" ,longNumber , CompareType.LIKE));
    	}else{
    		filter.getFilterItems().add(new FilterItemInfo("company.id" ,id , CompareType.EQUALS));
    	}
    	return filter;
	}
}