/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Map;

import javax.swing.JLabel;

import org.apache.log4j.Logger;
import org.jfree.ui.HorizontalAlignment;

import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.kdf.util.style.Styles;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.commonquery.client.CommonQueryDialog;
import com.kingdee.eas.base.commonquery.client.CustomerQueryPanel;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.scm.common.client.SCMPromptBoxFactory;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class IncomeSummaryListUI extends AbstractIncomeSummaryListUI
{
    private static final Logger logger = CoreUIObject.getLogger(IncomeSummaryListUI.class);
    CustomerQueryPanel filterUI;
    private KDWorkButton btnMulStartMonth = new KDWorkButton();
    private KDWorkButton btnMulEndMonth = new KDWorkButton();
    /**
     * output class constructor
     */
    public IncomeSummaryListUI() throws Exception
    {
        super();
        tblMain.setAutoResize(false);
        tblMain.getColumn("company.number").setWidth(40);
        tblMain.getColumn("tenant.name").setWidth(170);
        tblMain.getColumn("bizType.name").setWidth(40);
        tblMain.getColumn("incomeType").setWidth(70);
        tblMain.getColumn("bizNumber.number").setWidth(130);
        tblMain.getColumn("startDate").setWidth(75);
        tblMain.getColumn("departureDate").setWidth(75);
        tblMain.getColumn("status").setWidth(40);
        tblMain.getColumn("endMonth").setWidth(75);
        tblMain.getColumn("startMonth").setWidth(75);
        tblMain.getColumn("noTaxAmount").setWidth(95);
        tblMain.getColumn("adjustAmount").setWidth(95);
        tblMain.getColumn("difference").setWidth(95);
        tblMain.getColumn("distributionSum").setWidth(95);
        tblMain.getColumn("remark").setWidth(125);
        tblMain.getColumn("startDate").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("departureDate").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("status").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("endMonth").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("startMonth").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        tblMain.getColumn("endMonth").setWidth(80);
        tblMain.getColumn("startMonth").setWidth(80);
        this.stopMonth.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        this.startMonth.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        this.editBiz.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        this.kDIncomeCount.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
    }
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	//    	this.toolBar.setVisible(false);
    	//this.menuBar.setVisible(false);
    	this.tblMain.getColumn("endMonth").setWidth(75);
        this.tblMain.getColumn("startMonth").setWidth(75);
    	this.actionAttachment.setVisible(false);
    	this.actionAuditResult.setVisible(false);
    	this.actionAddNew.setVisible(false);
    	this.startMonth.setEnabled(true);
    	this.editBiz.setEnabled(true);
    	this.stopMonth.setEnabled(false);
    	this.stopMonth.setVisible(false);
    	this.tblMain.getGroupManager().setGroup(false);
    	this.tblMain.refresh();
    	this.actionRemove.setVisible(true);
    	this.btnMulStartMonth.setVisible(true);
    	this.btnMulStartMonth.setEnabled(true);
    	this.btnMulStartMonth.setName("btnMulStartMonth");
    	this.btnMulStartMonth.setText("批量起息");
    	this.btnMulStartMonth.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
    	this.btnMulStartMonth.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					mulStartMonth();
				} catch (Exception e1) {
					MsgBox.showError("批量起息失败：" + e1.getMessage());
				}
			}
		});
    	this.btnMulEndMonth.setVisible(true);
    	this.btnMulEndMonth.setEnabled(true);
    	this.btnMulEndMonth.setName("btnMulEndMonth");
    	this.btnMulEndMonth.setText("批量停息");
    	this.btnMulEndMonth.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
    	this.btnMulEndMonth.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					stopMonth_actionPerformed(e);
				} catch (Exception e1) {
					MsgBox.showError("批量起息失败：" + e1.getMessage());
				}
			}
		});
    }
    
    @Override
    protected FilterInfo getDefaultFilterForQuery() {
    	FilterInfo filter = new FilterInfo();
    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
    	String id=companyFI.getId().toString();
    	String longName = companyFI.getLongNumber().toString()+"%";
    	//是否是虚体 
    	//是：true 否：false 
    	if(!companyFI.isIsBizUnit()){
    		filter.getFilterItems().add(new FilterItemInfo("CU.longNumber" ,longName , CompareType.LIKE));
    	}else{
    		filter.getFilterItems().add(new FilterItemInfo("CU.id" ,id , CompareType.EQUALS));
    	}
    	return filter;
//    	return super.getDefaultFilterForQuery();
    }
    @Override
    public void initUIToolBarLayout() {
    	// TODO Auto-generated method stub
    	super.initUIToolBarLayout();
    	this.toolBar.add(btnMulStartMonth, 5);
    	this.toolBar.add(btnMulEndMonth, 4);
    }
    @Override
    public void loadFields() {
    	// TODO Auto-generated method stub
    	//this.tblMain.reLayoutAndPaint();
    	super.loadFields();
    }
    @Override
    protected String getEditUIModal() {
    	return "com.kingdee.eas.base.uiframe.client.UINewTabFactory";
    }
    
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

/*    *//**
     * 获取自定义查询框
     * @return
     * @throws Exception
     */
    private CustomerQueryPanel getFilerUI()throws Exception {
    	filterUI = new IncomeSummaryFilterUI();
    	return filterUI;
	}
    
    /**
     * 列表界面打开是否打开过滤
     */
    @Override
    protected boolean initDefaultFilter() {
    	return true;
    }
    
    /**
     * 获取自定义查询界面
     */
    @Override
    protected CommonQueryDialog initCommonQueryDialog() {
    	CommonQueryDialog abc = super.initCommonQueryDialog();
    	abc.setWidth(500);
    	abc.setHeight(400);
    	try {
    		SCMPromptBoxFactory scmF7Factory =
    			new SCMPromptBoxFactory(getFilerUI(), getMainBizOrgType());
    		abc.setPromptBoxFactory(scmF7Factory);
    		abc.addUserPanel(getFilerUI());
    	} catch (Exception e) {
    	}
    	return abc;
    }
    
    //修改按钮弹出界面
    @Override
    protected void editBiz_actionPerformed(ActionEvent e) throws Exception {
    	Map map = new UIContext(this);
    	show(map, "SUMEdit","收入汇总修改");
    	super.editBiz_actionPerformed(e);
    }
    
    //起息按钮弹出页面
    @Override
    protected void startMonth_actionPerformed(ActionEvent e) throws Exception {
    	Map map = new UIContext(this);
    	int[] rows = KDTableUtil.getSelectedRows(tblMain);
    	Object objNumber = null;
    	Object objnoTaxAmount = null;
    	Object objadjustAmount = null;
    	Object objdistributionSum = null;
    	if(rows.length>0){
    		objNumber = tblMain.getRow(rows[0]).getCell("bizNumber.number").getValue();
    		objnoTaxAmount = tblMain.getRow(rows[0]).getCell("noTaxAmount").getValue();
    		objadjustAmount = tblMain.getRow(rows[0]).getCell("adjustAmount").getValue();
    		objdistributionSum = tblMain.getRow(rows[0]).getCell("distributionSum").getValue();
    	}else{
    		throw new EASBizException(new NumericExceptionSubItem("","请至少选择一条数据"));
    		
    	}
    	String amount = "";
    	amount = objnoTaxAmount == null?"0":objnoTaxAmount.toString();
    	map.put("noTaxAmount", new BigDecimal(amount));
    	amount = objadjustAmount == null?"0":objadjustAmount.toString();
    	map.put("adjustAmount", new BigDecimal(amount));
    	amount = objdistributionSum == null?"0":objdistributionSum.toString();
    	map.put("distributionSum", new BigDecimal(amount));
    	String number = objNumber == null?"":objNumber.toString();
    	map.put("number", number);
    	show(map, "start","收入汇总起息");
    	super.startMonth_actionPerformed(e);
    }
    private void mulStartMonth() throws UIException {
		// TODO Auto-generated method stub
    	Map map = new UIContext(this);
    	show(map, "mulStart","收入汇总起息");
	}
    @Override
    protected void stopMonth_actionPerformed(ActionEvent e) throws Exception {
    	Map map = new UIContext(this);
    	show(map, "stop","收入汇总停息");
    	super.stopMonth_actionPerformed(e);
    }

	private void show(Map map, String param,String title) throws UIException {
		//向弹出界面传入参数
		map.put("bizParam", param);
    	IUIWindow uiWindow = null;
    	//新建弹出界面
    	uiWindow = UIFactory.createUIFactory(UIFactoryName.NEWWIN).create(
    			"com.kingdee.eas.custom.bills.client.IncomeSummaryUpdateUI", map, null, OprtState.VIEW);
    	if(uiWindow!=null){
    		//设置弹出窗口title
    		uiWindow.getUIObject().setUITitle(title);
    		uiWindow.show();
    	}
	}
    
	
    protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
    	if(e.getClickCount()>=2){
    		return;
    	}
        super.tblMain_tableClicked(e);
    }

    //测算收入分布按钮逻辑
    @Override
    protected void kDIncomeCount_actionPerformed(ActionEvent e)
    		throws Exception {
    	int[] rows = KDTableUtil.getSelectedRows(tblMain);
    	if(rows.length<=0){
    		throw new EASBizException(new NumericExceptionSubItem("","请至少选择一条数据"));
    	}
    	Object obj = tblMain.getRow(rows[0]).getCell("bizNumber.number").getValue();
    	String number = obj == null?"":obj.toString();
    	TenantContractCollection contractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,AssEntrys.*,OtherEntrys.*,CashEntry.*,RevCalEntry.* where number = '"+number+"' and isLast = 1");
    	if(contractCollection.size()<=0){
    		throw new EASBizException(new NumericExceptionSubItem("","未找到对应合同数据"));
    	}
    	final TenantContractInfo tenantContractInfo = contractCollection.get(0);
		LongTimeDialog  dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("测算收入分布");
		((JLabel)dialog.getContentPane().getComponent(1)).setText("正在测算收入分布......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				StringBuffer errorMsg = new StringBuffer();
				try {
					tenantContractInfo.put("culateIncome", true);
					TenantContractFactory.getRemoteInstance().submit(tenantContractInfo);
				} catch (Exception e2) {
					final Writer result = new StringWriter();
					final PrintWriter print = new PrintWriter(result);
					e2.printStackTrace(print);
					return errorMsg.append(result.toString());
				}
				return errorMsg;
			}
			public void afterExec(Object obj) throws Exception {
				//反馈信息
				StringBuffer isSuccess = (StringBuffer) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "测算收入分布失败，请查看详细信息！", isSuccess.toString(), 5);
				}else{
					MsgBox.showInfo("收入分布测算成功！");
				}
			}
		});
		dialog.show();
    	super.kDIncomeCount_actionPerformed(e);
    }
    
    
    @Override
    protected void getRowSetBeforeFillTable(IRowSet rowSet) {
    	try {
			//rowSet.beforeFirst();
			while (rowSet.next()) {
				Object  departureDate = rowSet.getObject("departureDate");
				String status = rowSet.getString("status")==null?"":rowSet.getString("status");
				if(departureDate!=null||"停息".equals(status)||"".equals(status)){
					rowSet.updateString("difference", null);
				}	
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	super.getRowSetBeforeFillTable(rowSet);
    }
   

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.IncomeSummaryFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.IncomeSummaryInfo objectValue = new com.kingdee.eas.custom.bills.IncomeSummaryInfo();
		
        return objectValue;
    }

}