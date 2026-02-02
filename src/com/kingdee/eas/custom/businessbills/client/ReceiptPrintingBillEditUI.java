/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.event.*;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.basedata.assistant.PrintIntegrationCollection;
import com.kingdee.eas.basedata.assistant.PrintIntegrationFactory;
import com.kingdee.eas.basedata.assistant.util.CommonPrintIntegrationDataProvider;
import com.kingdee.eas.basedata.assistant.util.PrintIntegrationManager;
import com.kingdee.eas.custom.businessbills.IReceiptPrintingBill;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.util.UtilClass;
import com.kingdee.eas.fi.arap.util.MultiDataSourceDataProviderProxy;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.DefaultNoteDataProvider;
import com.kingdee.bos.ctrl.swing.StringUtils;

/**
 * output class name
 */
public class ReceiptPrintingBillEditUI extends AbstractReceiptPrintingBillEditUI
{
    /**
	 * 串号
	 */
	private static final long serialVersionUID = -4478459963349159173L;
	private static final Logger logger = CoreUIObject.getLogger(ReceiptPrintingBillEditUI.class);
    
    /**
     * output class constructor
     */
    public ReceiptPrintingBillEditUI() throws Exception
    {
        super();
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
     * output actionPrint_actionPerformed
     */
    public void actionPrint_actionPerformed(ActionEvent e) throws Exception
    {
    	invokePrintFunction(true);
    	updatePrintCount();
    }
    
    
    protected void invokePrintFunction(boolean isPrint){
    	/*
    	 * 在打印之前更新单据编号，业务日期（控制在当天）
    	 * @author weishengli
    	 * @date 2020.03.12 11:30
    	 * @description 税务老师要求开票和开收据对应的日期要匹配，同时收据和发票一样，显示的日期均为开具当天的信息
    	 */
    	updataNumberAndBizDate(editData.getString("id"),new Date());
    	//数据集合
    	ArrayList idList = new ArrayList();
    	if (editData != null && !StringUtils.isEmpty(editData.getString("id"))) {
    		idList.add(editData.getString("id"));
    	}
    	if (idList == null || idList.size() == 0 || getTDQueryPK() == null || getTDFileName() == null){
    		return;
    	}
    	//打印次数的控制
    	MultiDataSourceDataProviderProxy data = new MultiDataSourceDataProviderProxy();
    	DefaultNoteDataProvider Pdata = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.DefaultNoteDataProvider(idList,getTDQueryPK());
    	com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper appHlp = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper();
    	CommonPrintIntegrationDataProvider printQueryData=new CommonPrintIntegrationDataProvider(editData.getBOSType().toString(),PrintIntegrationManager.getPrintQueryPK());
    	PrintIntegrationManager.initPrint(appHlp, editData.getBOSType(), idList, getTDFileName(),"com.kingdee.eas.scm.common.SCMResource", true);
    	data.putAbstractPrint("MainQuery", Pdata);
    	data.put("PrintQuery", printQueryData);
    	if(isPrint){
    		appHlp.print(getTDFileName(), data, javax.swing.SwingUtilities.getWindowAncestor(this));
    	}
    	else{
    		appHlp.printPreview(getTDFileName(), data, javax.swing.SwingUtilities.getWindowAncestor(this));
    	}
    	
    	
    }
    
    
	private void updatePrintCount()throws Exception{
		//更新打印次数
		if(this.editData.getId()!=null){
			PrintIntegrationCollection pi = PrintIntegrationFactory.getRemoteInstance().getPrintIntegrationCollection("where printBillID='"+this.editData.getId()+"'");
			if(pi.size()>0){
				this.editData.setIsPrint(true);
				this.editData.setPrintNumber(pi.get(0).getPrintedNumber());
				SelectorItemCollection sc=new SelectorItemCollection();
				sc.add("isPrint");sc.add("printNumber");
				ReceiptPrintingBillFactory.getRemoteInstance().updatePartial(this.editData, sc);
				this.chkisPrint.setSelected(true);
				((IReceiptPrintingBill)getBizInterface()).afterPrint(this.editData);
			}        
		}
    }
    
	/**
     * 更新编号和业务日期
     * @author weishengli
     * @date 2020-03-12 11:30
     * @param 收据ID
     * @param currentDate	当天
     */
    private void updataNumberAndBizDate(String id, Date currentDate) {
    	try {
    		//收据集合
    		ReceiptPrintingBillCollection receiptPrintingBillCollection = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("where id = '"+id+"'");
    		if(receiptPrintingBillCollection.size() > 0){
    			//收据对象
    			ReceiptPrintingBillInfo receiptPrintingBillInfo = receiptPrintingBillCollection.get(0);
    			//更新之前判断是否打印，如果已有打印，则单据编号不再重新生成
    			boolean isPrint = receiptPrintingBillInfo.isIsPrint();
    			if(!isPrint){
    				//提示信息
    				boolean alertReturn = UtilClass.alertReturn("是否确认打印，如果确认且之前未打印过，则会按照当天时间更新对应的编号以及业务日期...");
    				if(alertReturn){
    					logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·开始...");
    					//新编号
    					String newNumber = UtilClass.getNewNumber(null, receiptPrintingBillInfo);
    					//数据库更新
    					receiptPrintingBillInfo.setNumber(newNumber);
    					receiptPrintingBillInfo.setBizDate(currentDate);
    					//更新字段
    					SelectorItemCollection sc=new SelectorItemCollection();
    					sc.add("number");
    					sc.add("bizDate");
    					ReceiptPrintingBillFactory.getRemoteInstance().updatePartial(receiptPrintingBillInfo, sc);
    					logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·成功...");
    				}
    			}else{
    				logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·取消，该单据已打印，不用重新生成编号及日期...");
    			}
    		}
    		logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·结束！");
		} catch (Exception e) {
			logger.error("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·失败，原因："+e.getMessage()+"！");
		}
	}
	
    /**
     * output actionPrintPreview_actionPerformed
     */
    public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception
    {
    	invokePrintFunction(false);
    	updatePrintCount();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory.getRemoteInstance();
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
        com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo objectValue = new com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
        return objectValue;
    }

}