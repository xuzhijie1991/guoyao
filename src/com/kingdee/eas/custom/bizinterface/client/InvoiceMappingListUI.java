/**
 * output package name
 */
package com.kingdee.eas.custom.bizinterface.client;

import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.basedata.Invoice4EleasingFacadeFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.EleasingFacadeFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.tm.im.MakeInvoiceCollection;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqCollection;
import com.kingdee.eas.tm.im.MakeInvoiceReqFactory;
import com.kingdee.eas.util.AbortException;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class InvoiceMappingListUI extends AbstractInvoiceMappingListUI
{
    private static final Logger logger = CoreUIObject.getLogger(InvoiceMappingListUI.class);
    KDWorkButton btnRepairMapping = new KDWorkButton();
    KDWorkButton btnRerunJson = new KDWorkButton();
    /**
     * output class constructor
     */
    public InvoiceMappingListUI() throws Exception
    {
        super();
        
        btnRepairMapping.setVisible(true);
        btnRepairMapping.setEnabled(true);
        btnRepairMapping.setName("btnRepairMapping");
        btnRepairMapping.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        btnRepairMapping.setText("修复开票映射表数据");
        btnRepairMapping.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				checkSelected();
				ArrayList<?> selectedIdValues = getSelectedIdValues();
				if(selectedIdValues.size() == 0) {
					MsgBox.showError("至少选择一条数据");
					SysUtil.abort();
				} else if (selectedIdValues.size() > 1) {
					MsgBox.showError("只能选择一条数据");
					SysUtil.abort();
				}
				try {
					repair(selectedIdValues.get(0).toString());
				} catch (BOSException ex) {
					MsgBox.showError(ex.getMessage());
				} catch (EASBizException ex) {
					MsgBox.showError(ex.getMessage());
				}
			}
		});
        
        btnRerunJson.setVisible(true);
        btnRerunJson.setEnabled(true);
        btnRerunJson.setName("btnRerunJson");
        btnRerunJson.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        btnRerunJson.setText("手工执行税务报文");
        btnRerunJson.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				try {
					rerun();
				} catch (BOSException ex) {
					MsgBox.showError(ex.getMessage());
				} catch (EASBizException ex) {
					MsgBox.showError(ex.getMessage());
				}
			}
		});
    }
    
    @Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnRepairMapping);
		this.toolBar.add(btnRerunJson);
    }
    
    private void rerun() throws BOSException,EASBizException {
    	//
    	IUIWindow uiWindow = UIFactory.createUIFactory(
    			UIFactoryName.MODEL).create(
    					"com.kingdee.eas.custom.bizinterface.client.InvoiceMappingDialog",new HashMap());
    	InvoiceMappingDialog dialog = (InvoiceMappingDialog)uiWindow.getUIObject();
    	uiWindow.show();
    	Map<String, String> pageData = dialog.getPageData();
    	if(pageData == null || pageData.get("taxJson") == null || "".equals(pageData.get("taxJson"))) {
    		return;
    	}
    	String al = "{" + 
    "\"bizSysNo\": \"eleasing\", " +
"\"data\": [{'measureUnit':'期','amountPrincipal':'50000','customer':'【夏】开票任务生成时点验证','currency':'RMB','amount':'50000','amountInterest':'0','costType':'RE','quantity':'1','contractNumber':'PL2024002916-01','InvoiceDescripiton':'','taxNumber':'113101052B28632567','invoiceType':'DINVOCE','period':'1','produceName':'口腔数字印模仪','bankNumber':'310106198010015074','planid':'ff808081900b462501900b68197d01b6','bizID':'DEV20c0a5206','price':'50000','bankAmount':'世博大道分行','address':'开票地址','company':'国药控股华北（天津）融资租赁有限公司','bizTypeNumber':'INV','specification':'S1P-2','payType':'电汇','bizType':'DR','recOrgName':'【夏】开票任务生成时点验证','rowNum':'1','telNumber':'021-10000001'}]"
 + "}";
    	String taxJson = pageData.get("taxJson");
    	JSONObject json = null;
		try {
			json = (JSONObject)JSONObject.parse(taxJson);
		} catch (Exception e) {
			System.out.println(al);
			MsgBox.showError(taxJson + "报文解析异常，请输入正确的json格式报文");
    		return;
		}
		if (json == null) {
			MsgBox.showError("报文解析内容为空");
    		return;
		}
    	JSONArray details = null;
		try {
			details = json.getJSONArray("data");
		} catch (Exception e) {
			MsgBox.showError("data解析异常，请输入数组报文");
    		return;
		}
    	if (details == null) {
    		MsgBox.showError("请输入data内容");
    		return;
    	}
    	String bizSysNo = json.getString("bizSysNo");
    	//
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	String formatDateStr = sdf.format(new Date());
    	String result = Invoice4EleasingFacadeFactory.getRemoteInstance()
    		.creatMakeInvoiceReq(details.toJSONString(), formatDateStr, false, "EAS手工执行", bizSysNo);
    	MsgBox.showInfo(result);
    	try {
    		this.refreshList();
    	} catch (Exception ex) {
    		ex.printStackTrace();
    	}
    }
    
    private void repair(String id) throws BOSException,EASBizException {
    	InvoiceMappingCollection imc = InvoiceMappingFactory.getRemoteInstance()
    		.getInvoiceMappingCollection("where id='" + id + "'");
    	if(imc.size() == 0) {
    		MsgBox.showError("数据库找不到数据");
    		SysUtil.abort();
    	}
    	InvoiceMappingInfo info = imc.get(0);
    	if(info.getInvoiceTaskId() == null || "".equals(info.getInvoiceTaskId())) {
    		MsgBox.showError("开票任务ID为空，无法修复");
    		SysUtil.abort();
    	}
    	if(info.getMoreInvoiceEntry().size() != 1) {
    		MsgBox.showError("明细行不是一行数据，无法修复");
    		SysUtil.abort();
    	}
    	InvoiceMappingMoreInvoiceEntryInfo entry = info.getMoreInvoiceEntry().get(0);
    	if(entry.getInvoiceReqID() == null) {
    		MsgBox.showError("第一行数据申请单ID为空，无法修复");
    		SysUtil.abort();
    	}
//    	if(entry.getSeq() != 1) {
//    		MsgBox.showError("第一行数据SEQ必须是1，请先更正");
//    		SysUtil.abort();
//    	}
    	MakeInvoiceReqCollection reqColl = MakeInvoiceReqFactory.getRemoteInstance()
    		.getMakeInvoiceReqCollection("select id,invoiceNo where id='"+entry.getInvoiceReqID()+"'");
    	if(reqColl.size() == 0) {
    		MsgBox.showError("根据申请单ID找不到申请单，无法修复");
    		SysUtil.abort();
    	}
    	List<String> reqFapiaoList = new ArrayList<String>();
    	String reqFapiao = reqColl.get(0).getInvoiceNo();
    	String[] reqFapiaoArr = reqFapiao.split(";");
    	for(int i = 0; i < reqFapiaoArr.length; i ++) {
    		reqFapiaoList.add(reqFapiaoArr[i]);
    	}
    	//
    	MakeInvoiceCollection invColl = MakeInvoiceFactory.getRemoteInstance()
    		.getMakeInvoiceCollection("select id,invoiceNo where oldeleasinginvoiceid='"+info.getInvoiceTaskId()+"'");
    	if(invColl.size() == 0) {
    		MsgBox.showError("根据开票任务ID没有找到开票单，无法修复");
    		SysUtil.abort();
    	}
    	List<String> miFapiaoList = new ArrayList<String>();
    	for(int i = 0; i < invColl.size(); i ++) {
    		MakeInvoiceInfo mkInfo = invColl.get(i);
    		miFapiaoList.add(mkInfo.getInvoiceNo());
    	}
    	//
    	if(reqFapiaoList.size() != miFapiaoList.size()) {
    		MsgBox.showError("申请单中的发票数量与开票单不对应，无法修复");
    		SysUtil.abort();
    	}
    	for(int i = 0; i < reqFapiaoList.size(); i ++) {
    		String reqFP = reqFapiaoList.get(i);
    		if(!miFapiaoList.contains(reqFP)) {
    			MsgBox.showError("申请单中的发票数量与开票单不对应，无法修复");
        		SysUtil.abort();
    		}
    	}
    	//
    	List<Object> ssParamList = new ArrayList<Object>();
    	ssParamList.add(entry.getId().toString());
    	String ss = "/*dialect*/ update T_BIZ_InvoiceMMIE set fseq=1 where fid=?";
    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(ss, ssParamList.toArray());
    	//
    	for(int i = 1; i < miFapiaoList.size(); i ++) {
    		ssParamList.clear();
    		BOSUuid uuid = BOSUuid.create((new InvoiceMappingMoreInvoiceEntryInfo()).getBOSType());
    		ssParamList.add(uuid.toString());
    		ssParamList.add(i+1);
    		ssParamList.add(info.getId().toString());
    		ssParamList.add(entry.getInvoiceReqID());
    		ssParamList.add(entry.getInvoiceReqCreatTime());
    		ss = "/*dialect*/ insert into T_BIZ_InvoiceMMIE(fid,fseq,fparentid,finvoicereqid,finvoicereqcreattime) values(?,?,?,?,?)";
    		FMIsqlFacadeFactory.getRemoteInstance().executeSql(ss, ssParamList.toArray());
    	}
    	//
    	List<Object> paramList = new ArrayList<Object>();
    	paramList.add(info.getInvoiceTaskId());
    	//
    	StringBuilder sql = new StringBuilder();
		sql.append(" /*dialect*/ ");
		sql.append(" update ime ");
		sql.append(" set ime.FInvoiceID=i.开票单ID, ");
		sql.append(" 	ime.FinvoiceCreatTime=i.开票单创建时间, ");
		sql.append(" 	ime.FInvoiceDone_Code=i.发票代码, ");
		sql.append(" 	ime.FInvoiceDone_Number=i.发票号码, ");
		sql.append(" 	ime.FInvoiceDownloadURL=i.发票下载地址, ");
		sql.append(" 	ime.FInvoiceDoneCreatTime=i.开票完成时间 ");
		sql.append(" from T_BIZ_InvoiceMMIE ime ");
		sql.append(" inner join T_BIZ_InvoiceMapping im on ime.fparentid=im.fid ");
		sql.append(" inner join ( ");
		sql.append(" 	select 开票单ID,开票单创建时间,发票代码,发票号码,发票下载地址,开票完成时间,seq,cfoldeleasinginvoiceid from ");
		sql.append(" 	( ");
		sql.append(" 		select fid as 开票单ID,FCREATETIME as 开票单创建时间, ");
		sql.append(" 		FINVOICENUMBER as 发票代码,FINVOICENO as 发票号码, ");
		sql.append(" 		FINVOICEURL as 发票下载地址,FINVOICEDATE as 开票完成时间, ");
		sql.append(" 		row_number() over (order by FCREATETIME) as seq, ");
		sql.append(" 		cfoldeleasinginvoiceid ");
		sql.append(" 		from T_IM_MakeInvoice ");
		sql.append(" 		where cfoldeleasinginvoiceid=? ");
		sql.append(" 	) T  ");
		sql.append(" ) i on i.cfoldeleasinginvoiceid=im.FINVOICETASKID and i.seq=ime.fseq ");
    	FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql.toString(), paramList.toArray());
    	//
    	MsgBox.showInfo("修复完成");
    	try {
    		this.refreshList();
    	} catch (Exception ex) {
    		ex.printStackTrace();
    	}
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
     * output menuItemImportData_actionPerformed method
     */
    protected void menuItemImportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.menuItemImportData_actionPerformed(e);
    }

    /**
     * output actionPageSetup_actionPerformed
     */
    public void actionPageSetup_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPageSetup_actionPerformed(e);
    }

    /**
     * output actionExitCurrent_actionPerformed
     */
    public void actionExitCurrent_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExitCurrent_actionPerformed(e);
    }

    /**
     * output actionHelp_actionPerformed
     */
    public void actionHelp_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionHelp_actionPerformed(e);
    }

    /**
     * output actionAbout_actionPerformed
     */
    public void actionAbout_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAbout_actionPerformed(e);
    }

    /**
     * output actionOnLoad_actionPerformed
     */
    public void actionOnLoad_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionOnLoad_actionPerformed(e);
    }

    /**
     * output actionSendMessage_actionPerformed
     */
    public void actionSendMessage_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSendMessage_actionPerformed(e);
    }

    /**
     * output actionCalculator_actionPerformed
     */
    public void actionCalculator_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCalculator_actionPerformed(e);
    }

    /**
     * output actionExport_actionPerformed
     */
    public void actionExport_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExport_actionPerformed(e);
    }

    /**
     * output actionExportSelected_actionPerformed
     */
    public void actionExportSelected_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExportSelected_actionPerformed(e);
    }

    /**
     * output actionRegProduct_actionPerformed
     */
    public void actionRegProduct_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRegProduct_actionPerformed(e);
    }

    /**
     * output actionPersonalSite_actionPerformed
     */
    public void actionPersonalSite_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPersonalSite_actionPerformed(e);
    }

    /**
     * output actionProcductVal_actionPerformed
     */
    public void actionProcductVal_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionProcductVal_actionPerformed(e);
    }

    /**
     * output actionExportSave_actionPerformed
     */
    public void actionExportSave_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExportSave_actionPerformed(e);
    }

    /**
     * output actionExportSelectedSave_actionPerformed
     */
    public void actionExportSelectedSave_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExportSelectedSave_actionPerformed(e);
    }

    /**
     * output actionKnowStore_actionPerformed
     */
    public void actionKnowStore_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionKnowStore_actionPerformed(e);
    }

    /**
     * output actionAnswer_actionPerformed
     */
    public void actionAnswer_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAnswer_actionPerformed(e);
    }

    /**
     * output actionRemoteAssist_actionPerformed
     */
    public void actionRemoteAssist_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRemoteAssist_actionPerformed(e);
    }

    /**
     * output actionPopupCopy_actionPerformed
     */
    public void actionPopupCopy_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPopupCopy_actionPerformed(e);
    }

    /**
     * output actionHTMLForMail_actionPerformed
     */
    public void actionHTMLForMail_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionHTMLForMail_actionPerformed(e);
    }

    /**
     * output actionExcelForMail_actionPerformed
     */
    public void actionExcelForMail_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExcelForMail_actionPerformed(e);
    }

    /**
     * output actionHTMLForRpt_actionPerformed
     */
    public void actionHTMLForRpt_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionHTMLForRpt_actionPerformed(e);
    }

    /**
     * output actionExcelForRpt_actionPerformed
     */
    public void actionExcelForRpt_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExcelForRpt_actionPerformed(e);
    }

    /**
     * output actionLinkForRpt_actionPerformed
     */
    public void actionLinkForRpt_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionLinkForRpt_actionPerformed(e);
    }

    /**
     * output actionPopupPaste_actionPerformed
     */
    public void actionPopupPaste_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPopupPaste_actionPerformed(e);
    }

    /**
     * output actionToolBarCustom_actionPerformed
     */
    public void actionToolBarCustom_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionToolBarCustom_actionPerformed(e);
    }

    /**
     * output actionCloudFeed_actionPerformed
     */
    public void actionCloudFeed_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCloudFeed_actionPerformed(e);
    }

    /**
     * output actionCloudShare_actionPerformed
     */
    public void actionCloudShare_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCloudShare_actionPerformed(e);
    }

    /**
     * output actionCloudScreen_actionPerformed
     */
    public void actionCloudScreen_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCloudScreen_actionPerformed(e);
    }

    /**
     * output actionXunTongFeed_actionPerformed
     */
    public void actionXunTongFeed_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionXunTongFeed_actionPerformed(e);
    }

    /**
     * output actionAddNew_actionPerformed
     */
    public void actionAddNew_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAddNew_actionPerformed(e);
    }

    /**
     * output actionView_actionPerformed
     */
    public void actionView_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionView_actionPerformed(e);
    }

    /**
     * output actionEdit_actionPerformed
     */
    public void actionEdit_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionEdit_actionPerformed(e);
    }

    /**
     * output actionRemove_actionPerformed
     */
    public void actionRemove_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRemove_actionPerformed(e);
    }

    /**
     * output actionRefresh_actionPerformed
     */
    public void actionRefresh_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRefresh_actionPerformed(e);
    }

    /**
     * output actionPrint_actionPerformed
     */
    public void actionPrint_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPrint_actionPerformed(e);
    }

    /**
     * output actionPrintPreview_actionPerformed
     */
    public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPrintPreview_actionPerformed(e);
    }

    /**
     * output actionLocate_actionPerformed
     */
    public void actionLocate_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionLocate_actionPerformed(e);
    }

    /**
     * output actionQuery_actionPerformed
     */
    public void actionQuery_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionQuery_actionPerformed(e);
    }

    /**
     * output actionImportData_actionPerformed
     */
    public void actionImportData_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionImportData_actionPerformed(e);
    }

    /**
     * output actionAttachment_actionPerformed
     */
    public void actionAttachment_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAttachment_actionPerformed(e);
    }

    /**
     * output actionExportData_actionPerformed
     */
    public void actionExportData_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionExportData_actionPerformed(e);
    }

    /**
     * output actionToExcel_actionPerformed
     */
    public void actionToExcel_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionToExcel_actionPerformed(e);
    }

    /**
     * output actionStartWorkFlow_actionPerformed
     */
    public void actionStartWorkFlow_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionStartWorkFlow_actionPerformed(e);
    }

    /**
     * output actionPublishReport_actionPerformed
     */
    public void actionPublishReport_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPublishReport_actionPerformed(e);
    }

    /**
     * output actionCancel_actionPerformed
     */
    public void actionCancel_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCancel_actionPerformed(e);
    }

    /**
     * output actionCancelCancel_actionPerformed
     */
    public void actionCancelCancel_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCancelCancel_actionPerformed(e);
    }

    /**
     * output actionQueryScheme_actionPerformed
     */
    public void actionQueryScheme_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionQueryScheme_actionPerformed(e);
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo objectValue = new com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo();
		
        return objectValue;
    }

}