/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.event.*;

import org.apache.log4j.Logger;
import org.apache.taglibs.standard.lang.jpath.adapter.Convert;

import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.ctrl.swing.KDDatePicker;
import com.kingdee.bos.ctrl.swing.KDFormattedTextField;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.ep.client.editor.kdtable.KDTTableView;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Frame;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.JLabel;
/**
 * output class name
 */
public class RentChangeUI extends AbstractRentChangeUI
{
    private static final Logger logger = CoreUIObject.getLogger(RentChangeUI.class);
    
    /**
     * output class constructor
     */
    public RentChangeUI() throws Exception
    {
        super();
    }
    private TenantContractInfo tinfo=null;
    private BigDecimal taxRate=BigDecimal.ZERO;
    protected void initUI(){
        KDWorkButton btnAddRowinfo = new KDWorkButton();
        KDWorkButton btnInsertRowinfo = new KDWorkButton();
        KDWorkButton btnDeleteRowinfo = new KDWorkButton();

        actionAddLine.putValue("SmallIcon", EASResource.getIcon("imgTbtn_addline"));
        btnAddRowinfo = (KDWorkButton)contTable.add(actionAddLine);
        btnAddRowinfo.setText("展期");
        btnAddRowinfo.setSize(new Dimension(140, 19));

       // actionInsertLine.putValue("SmallIcon", EASResource.getIcon("imgTbtn_insert"));
       // btnInsertRowinfo = (KDWorkButton)contTable.add(actionInsertLine);
       // btnInsertRowinfo.setText("插入行");
       // btnInsertRowinfo.setSize(new Dimension(140, 19));

        actionRemoveLine.putValue("SmallIcon", EASResource.getIcon("imgTbtn_deleteline"));
        btnDeleteRowinfo = (KDWorkButton)contTable.add(actionRemoveLine);
        btnDeleteRowinfo.setText("提前还款");
        btnDeleteRowinfo.setSize(new Dimension(140, 19));
        
        
        kDTable1.checkParsed();
        
        KDDatePicker kdtRentEntry_appDate_DatePicker = new KDDatePicker();
        kdtRentEntry_appDate_DatePicker.setName("kdtRentEntry_appDate_DatePicker");
        kdtRentEntry_appDate_DatePicker.setVisible(true);
        kdtRentEntry_appDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtRentEntry_appDate_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_appDate_DatePicker);
        this.kDTable1.getColumn("appDate").setEditor(kdtRentEntry_appDate_CellEditor);
    	
        KDFormattedTextField kdtRentEntry_appRent_TextField = new KDFormattedTextField();
        kdtRentEntry_appRent_TextField.setName("kdtRentEntry_appRent_TextField");
        kdtRentEntry_appRent_TextField.setVisible(true);
        kdtRentEntry_appRent_TextField.setEditable(true);
        kdtRentEntry_appRent_TextField.setHorizontalAlignment(2);
        kdtRentEntry_appRent_TextField.setDataType(1);
        	kdtRentEntry_appRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_appRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_appRent_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentEntry_appRent_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_appRent_TextField);
        this.kDTable1.getColumn("appRent").setEditor(kdtRentEntry_appRent_CellEditor);
        this.kDTable1.getColumn("appRent").setWidth(80);
        
        KDFormattedTextField kdtRentEntry_appPrincipal_TextField = new KDFormattedTextField();
        kdtRentEntry_appPrincipal_TextField.setName("kdtRentEntry_appPrincipal_TextField");
        kdtRentEntry_appPrincipal_TextField.setVisible(true);
        kdtRentEntry_appPrincipal_TextField.setEditable(true);
        kdtRentEntry_appPrincipal_TextField.setHorizontalAlignment(2);
        kdtRentEntry_appPrincipal_TextField.setDataType(1);
        	kdtRentEntry_appPrincipal_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_appPrincipal_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_appPrincipal_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentEntry_appPrincipal_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_appPrincipal_TextField);
        this.kDTable1.getColumn("appPrincipal").setEditor(kdtRentEntry_appPrincipal_CellEditor);
        this.kDTable1.getColumn("appPrincipal").setWidth(80);
        
        KDFormattedTextField kdtRentEntry_appInterest_TextField = new KDFormattedTextField();
        kdtRentEntry_appInterest_TextField.setName("kdtRentEntry_appInterest_TextField");
        kdtRentEntry_appInterest_TextField.setVisible(true);
        kdtRentEntry_appInterest_TextField.setEditable(true);
        kdtRentEntry_appInterest_TextField.setHorizontalAlignment(2);
        kdtRentEntry_appInterest_TextField.setDataType(1);
        	kdtRentEntry_appInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_appInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_appInterest_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentEntry_appInterest_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_appInterest_TextField);
        this.kDTable1.getColumn("appInterest").setEditor(kdtRentEntry_appInterest_CellEditor);
        this.kDTable1.getColumn("appInterest").setWidth(80);
        
        KDFormattedTextField kdtRentEntry_noTaxInterest_TextField = new KDFormattedTextField();
        kdtRentEntry_noTaxInterest_TextField.setName("kdtRentEntry_noTaxInterest_TextField");
        kdtRentEntry_noTaxInterest_TextField.setVisible(true);
        kdtRentEntry_noTaxInterest_TextField.setEditable(true);
        kdtRentEntry_noTaxInterest_TextField.setHorizontalAlignment(2);
        kdtRentEntry_noTaxInterest_TextField.setDataType(1);
        	kdtRentEntry_noTaxInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_noTaxInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_noTaxInterest_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentEntry_noTaxInterest_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_noTaxInterest_TextField);
        this.kDTable1.getColumn("noTaxAppInterest").setEditor(kdtRentEntry_noTaxInterest_CellEditor);
        KDDatePicker kdtRentEntry_revDate_DatePicker = new KDDatePicker();
        kdtRentEntry_revDate_DatePicker.setName("kdtRentEntry_revDate_DatePicker");
        kdtRentEntry_revDate_DatePicker.setVisible(true);
        kdtRentEntry_revDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtRentEntry_revDate_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revDate_DatePicker);
        this.kDTable1.getColumn("revDate").setEditor(kdtRentEntry_revDate_CellEditor);
        this.kDTable1.getColumn("revDate").setWidth(80);
        
        KDFormattedTextField kdtRentEntry_revRent_TextField = new KDFormattedTextField();
        kdtRentEntry_revRent_TextField.setName("kdtRentEntry_revRent_TextField");
        kdtRentEntry_revRent_TextField.setVisible(true);
        kdtRentEntry_revRent_TextField.setEditable(true);
        kdtRentEntry_revRent_TextField.setHorizontalAlignment(2);
        kdtRentEntry_revRent_TextField.setDataType(1);
        	kdtRentEntry_revRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_revRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_revRent_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentEntry_revRent_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revRent_TextField);
        this.kDTable1.getColumn("revRent").setEditor(kdtRentEntry_revRent_CellEditor);
        this.kDTable1.getColumn("revRent").setWidth(80);
        
        KDFormattedTextField kdtRentEntry_revBalance_TextField = new KDFormattedTextField();
        kdtRentEntry_revBalance_TextField.setName("kdtRentEntry_revBalance_TextField");
        kdtRentEntry_revBalance_TextField.setVisible(true);
        kdtRentEntry_revBalance_TextField.setEditable(true);
        kdtRentEntry_revBalance_TextField.setHorizontalAlignment(2);
        kdtRentEntry_revBalance_TextField.setDataType(1);
        	kdtRentEntry_revBalance_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_revBalance_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_revBalance_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentEntry_revBalance_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revBalance_TextField);
        this.kDTable1.getColumn("balance").setEditor(kdtRentEntry_revBalance_CellEditor);
        this.kDTable1.getColumn("balance").setWidth(80);
        
        KDFormattedTextField kdtRentEntry_revPunish_TextField = new KDFormattedTextField();
        kdtRentEntry_revPunish_TextField.setName("kdtRentEntry_revPunish_TextField");
        kdtRentEntry_revPunish_TextField.setVisible(true);
        kdtRentEntry_revPunish_TextField.setEditable(true);
        kdtRentEntry_revPunish_TextField.setHorizontalAlignment(2);
        kdtRentEntry_revPunish_TextField.setDataType(1);
        	kdtRentEntry_revPunish_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_revPunish_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_revPunish_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentEntry_revPunish_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revPunish_TextField);
        this.kDTable1.getColumn("revPunish").setEditor(kdtRentEntry_revPunish_CellEditor);
        this.kDTable1.getColumn("revPunish").setWidth(80);
        
        KDFormattedTextField kdtRentEntry_taxRateStr_TextField = new KDFormattedTextField();
        kdtRentEntry_taxRateStr_TextField.setName("kdtRentEntry_taxRateStr_TextField");
        kdtRentEntry_taxRateStr_TextField.setVisible(true);
        kdtRentEntry_taxRateStr_TextField.setEditable(true);
        kdtRentEntry_taxRateStr_TextField.setHorizontalAlignment(2);
        kdtRentEntry_taxRateStr_TextField.setDataType(1);
        
        kdtRentEntry_taxRateStr_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        kdtRentEntry_taxRateStr_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRentEntry_taxRateStr_TextField.setPrecision(0);
        KDTDefaultCellEditor kdtRentEntry_taxRateStr_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_taxRateStr_TextField);
  
        this.kDTable1.getColumn("taxRate").setEditor(kdtRentEntry_taxRateStr_CellEditor);
        this.kDTable1.getColumn("taxRate").setWidth(40);
        
        
        this.kDTable1.getColumn("issue").setWidth(30);
        //	this.kDTable1.getColumn("issue").getStyleAttributes().setLocked(true);
    }
    
    protected boolean myCheck(){
        boolean rs=true;
    	if(dateChangeDate.getValue()==null){
    	MsgBox.showWarning("请填写变更日期");
    	dateChangeDate.requestFocusInWindow();
    		rs= false;
    		return rs;
    	}
    	
    	else if(!(dateChangeDate.getValue() instanceof Date)){
    		MsgBox.showWarning("请填写正确的变更日期");
        	dateChangeDate.requestFocusInWindow();
        		rs= false;
        		return rs;
    	}
    	kDTable1.checkParsed();
    	for(int i=0;i<kDTable1.getRowCount();i++)
    	{
    		IRow row = kDTable1.getRow(i);
    		try{
    		String issue=Convert.toString(row.getCell("issue").getValue());
    		if(issue==null||issue.trim().equals("")){
    			throw new Exception("第"+(i+1)+"行期次不能为空");
    		}
    		String appDate=Convert.toString(row.getCell("appDate").getValue());
  		if(appDate==null||appDate.trim().equals("")){
  			throw new Exception("第"+(i+1)+"行应收日期不能为空");
    		}
    		String appRent=Convert.toString(row.getCell("appRent").getValue());
  		if(appRent==null||appRent.trim().equals("")){
  			throw new Exception("第"+(i+1)+"行应收租金不能为空");	
    		}
    		String appPrinciple=Convert.toString(row.getCell("appPrincipal").getValue());
  		if(appPrinciple==null||appPrinciple.trim().equals("")){
  			throw new Exception("第"+(i+1)+"行应收本金不能为空");	
    		}
    		String appInterest=Convert.toString(row.getCell("appInterest").getValue());
  		if(appInterest==null||appInterest.trim().equals("")){
  			throw new Exception("第"+(i+1)+"行应收利息不能为空");
    		}
    		}catch(Exception e){
    		MsgBox.showWarning("校验出错："+e.getMessage());
    		rs=false;
    		break;
    		}
    	}
    	
    	
    	
    	return rs;
    }
    @Override
    public void actionAddLine_actionPerformed(ActionEvent e) throws Exception {
    	// TODO Auto-generated method stub
    	super.actionAddLine_actionPerformed(e);
    	
    	
    	String newIssue=Integer.toString(kDTable1.getRowCount()+1);
    	if(kDTable1.getRowCount()==0){
    		newIssue="1";
    	}
    	else{
    	String maxIssue=(String)kDTable1.getRow(kDTable1.getRowCount()-1).getCell("issue").getValue();
    	if(maxIssue!=null){
    		try{
    		int newMax=Integer.parseInt(maxIssue)+1;
    		newIssue=Integer.toString(newMax);
    		}catch(Exception ee){
    			
    		}
    	}
    	}
    	IRow row =kDTable1.addRow();
    	row.getCell("issue").setValue(newIssue);
    	row.getCell("taxRate").setValue(taxRate.setScale(0,RoundingMode.HALF_EVEN));
    }
    
    @Override
    public void actionInsertLine_actionPerformed(ActionEvent e)
    		throws Exception {
        IRow row = null;
        if (kDTable1.getSelectManager().size() > 0) {
          int top = kDTable1.getSelectManager().getActiveRowIndex();
     
            row = kDTable1.addRow(top);
     
        } else {
          row = kDTable1.addRow();
        }
    }
    
    @Override
    public void actionRemoveLine_actionPerformed(ActionEvent e)
    		throws Exception {
         if(kDTable1.getRowCount()>0){
        	 
        	Object revRentObj= kDTable1.getRow(kDTable1.getRowCount()-1).getCell("revRent").getValue(); 
        	if(revRentObj!=null)
        	{
        		if(revRentObj instanceof BigDecimal){
        			if(((BigDecimal)revRentObj).compareTo(BigDecimal.ZERO)!=0){
        				MsgBox.showWarning("该租金计划已经收款，不能删除");
        				return;
        			}
        		}
        		
        	}
         }
        kDTable1.removeRow(kDTable1.getRowCount()-1);
     
      
    }
    
   
    
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
       super.onLoad();
       
       initUI();
       actionAddLine.setEnabled(true);
       actionInsertLine.setEnabled(true);
       actionRemoveLine.setEnabled(true);
       

       
       this.setUITitle("租金变更");
       
       if(this.getUIContext().containsKey("contractId")){
    	   String contractId=(String)this.getUIContext().get("contractId");
    	   TenantContractCollection tc=TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,AssEntrys.*,AssEntrys.costType.*,OtherEntrys.*,RevCalEntry.*,CashEntry.* where id='"+contractId+"'");
    	   if(tc.size()>0){
    		   tinfo=tc.get(0);
    	   }
    	 }
       
       
       
         if(tinfo!=null)
         {
        	 
        	 dateChangeDate.setValue(null);
        	 dateChangeDate.setEditable(false);
				TaxRateCollection taxCollect = TaxRateFactory.getRemoteInstance().getTaxRateCollection("select *,taxRate.* where bizType = '"+tinfo.getTenBizType().getId().toString()+"' and costType.name = '租金' and startUsing = 1");
				if(taxCollect.size()<=0){
					MsgBox.showWarning("找不到业务类型为:"+tinfo.getTenBizType()+"，款项类型为:租金或罚息的税率");
					this.uiWindow.close();
				}
				else{
				taxRate = taxCollect.get(0).getTax();
				// Richard-2023-Start
				// 租金不需要处理
				// Richard-2023-End
				}
        	 
        	 
        	 TenantContractEntryCollection entrys = tinfo.getEntrys();
        	 entrys.sort("seq");
        	 kDTable1.checkParsed();
        	 
        	 kDTable1.removeRows();
        	 
        	 for(int i=0;i<entrys.size();i++)
        	 {
        		 TenantContractEntryInfo tei=entrys.get(i);
        		 IRow row = kDTable1.addRow(); 
        		 
        		 row.getCell("entryId").setValue(tei.getId());
        		 row.getCell("issue").setValue(tei.getIssue());
        		 row.getCell("taxRate").setValue(tei.getTaxRateStr()==null?null:tei.getTaxRateStr().setScale(0,RoundingMode.HALF_EVEN));
        		 row.getCell("appDate").setValue(tei.getAppDate());
        		 row.getCell("appRent").setValue(tei.getAppRent()==null?null:tei.getAppRent().setScale(2,RoundingMode.HALF_EVEN));
        		 row.getCell("appPrincipal").setValue(tei.getAppPrincipal()==null?null:tei.getAppPrincipal().setScale(2,RoundingMode.HALF_EVEN));
        		 row.getCell("appInterest").setValue(tei.getAppInterest()==null?null:tei.getAppInterest().setScale(2,RoundingMode.HALF_EVEN));
        		 row.getCell("noTaxAppInterest").setValue(tei.getNoTaxInterest()==null?null:tei.getNoTaxInterest().setScale(2,RoundingMode.HALF_EVEN));
        		 row.getCell("revRent").setValue(tei.getRevRent());
        		 row.getCell("revDate").setValue(tei.getRevDate());
        		 row.getCell("balance").setValue(tei.getNotRent()==null?null:tei.getNotRent().setScale(2,RoundingMode.HALF_EVEN));
        		 row.getCell("revPunish").setValue(tei.getRevPunish()==null?null:tei.getRevPunish().setScale(2,RoundingMode.HALF_EVEN));	
        		 if(tei.getRevRent()!=null&&tei.getRevRent().compareTo(BigDecimal.ZERO)!=0){
        		 row.getStyleAttributes().setBackground(new Color(255, 255, 220));
        		 }
        		 
        	 }        	 
         }
         else{
        	 this.uiWindow.close();
         }
       
       
         
       
    }
    @Override
    public void loadFields() {
    	// TODO Auto-generated method stub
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
     * output kDTable1_editStopped method
     */
    protected void kDTable1_editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    	if(e.getRowIndex()>0)
    	{
        	Object revRentObj= kDTable1.getRow(e.getRowIndex()).getCell("revRent").getValue(); 
        	if(revRentObj!=null)
        	{
        		if(revRentObj instanceof BigDecimal){
        			if(((BigDecimal)revRentObj).compareTo(BigDecimal.ZERO)!=0){
        				MsgBox.showWarning("该租金计划已经收款，不能修改");
        				kDTable1.getRow(e.getRowIndex()).getCell(e.getColIndex()).setValue(e.getOldValue());
        				return;
        			}
        		}
        		
        	}
    		
    		
    	}
    	
    	if(e.getValue()!=null){
    	if(kDTable1.getColumn(e.getColIndex()).getKey().equals("appInterest")){
    		BigDecimal interest=(BigDecimal)e.getValue();
    		if(interest!=null)
    		{
    		BigDecimal noTax=	interest.multiply(new BigDecimal(100)).divide(taxRate.add(new BigDecimal(100)), 2, RoundingMode.HALF_EVEN);
    			
    		kDTable1.getRow(e.getRowIndex()).getCell("noTaxAppInterest").setValue(noTax);
    		}
    		
    		
    	}
    	else if(kDTable1.getColumn(e.getColIndex()).getKey().equals("appRent")){
    		
    		kDTable1.getRow(e.getRowIndex()).getCell("balance").setValue(e.getValue());
    	}
    	}
        super.kDTable1_editStopped(e);
        
    }

    /**
     * output btnConfirm_actionPerformed method
     */
    protected void btnConfirm_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.btnConfirm_actionPerformed(e);
       
        int rs=MsgBox.showConfirm2("是否确认完成租金变更？");
        if(rs!=0){
        	return;
        }
        
       if(!myCheck()){
    	   return;
       }

        
       kDTable1.checkParsed(); 
       
        if(tinfo!=null)
        {
        	
        	LongTimeDialog  dialog = new LongTimeDialog(new Frame());
    		dialog.setTitle("租金变更");
    		
    		
    		((JLabel)dialog.getContentPane().getComponent(1)).setText("正在处理租金变更......");
    		dialog.setLongTimeTask(new ILongTimeTask() {
    			public Object exec() throws Exception {
        	
        	
        	TenantContractEntryCollection list=new TenantContractEntryCollection();
        	for(int i=0;i<kDTable1.getRowCount();i++)
        	{
                    IRow row = kDTable1.getRow(i);  
                    
                    String key=row.getCell("issue").getValue()==null?"":row.getCell("issue").getValue().toString();
        		    int index=-1;
                    for(int j=0;j<tinfo.getEntrys().size();j++){
        		    	if(tinfo.getEntrys().get(j).getIssue().equals(key)){
        		    		index=j;break;	
        		    	}
        		    }
        		    if(index>=0){
        		      TenantContractEntryInfo newEntry = tinfo.getEntrys().get(index);
     		    	 newEntry.setTaxRateStr((BigDecimal)row.getCell("taxRate").getValue());
    		    	 newEntry.setAppDate((Date)row.getCell("appDate").getValue());
    		    	 newEntry.setAppRent((BigDecimal)row.getCell("appRent").getValue());
    		    	 newEntry.setAppPrincipal((BigDecimal)row.getCell("appPrincipal").getValue());
    		    	 newEntry.setAppInterest((BigDecimal)row.getCell("appInterest").getValue());
        		      list.add(newEntry); 
        		    }
        		    else{
        		    	 TenantContractEntryInfo newEntry = new TenantContractEntryInfo();
        		    	 newEntry.setIssue(key);
        		    	 newEntry.setTaxRateStr((BigDecimal)row.getCell("taxRate").getValue());
        		    	 newEntry.setAppDate((Date)row.getCell("appDate").getValue());
        		    	 newEntry.setAppRent((BigDecimal)row.getCell("appRent").getValue());
        		    	 newEntry.setAppPrincipal((BigDecimal)row.getCell("appPrincipal").getValue());
        		    	 newEntry.setAppInterest((BigDecimal)row.getCell("appInterest").getValue());
        		    //	newEntry.setNoTaxInterest(item);
             	    	 list.add(newEntry);
        		    }
        		
        		
        	}
        	
        	tinfo.getEntrys().clear();
        	list.sort("issue");
        	for(int i=0;i<list.size();i++){
        		tinfo.getEntrys().add(list.get(i));
        		
        	}
        	tinfo.setChangeDate((Date)dateChangeDate.getValue());
        	
           	tinfo.put("isChange", true);        
           	try{
        TenantContractFactory.getRemoteInstance().save(tinfo);	
        MsgBox.showInfo("租金变更完成");
           	}catch(Exception e){
           	 MsgBox.showInfo("租金变更出错"+e.getMessage());
           	 return false;
           	}
    		  return true;
    			}

				@Override
				public void afterExec(Object arg0) throws Exception {
					// TODO Auto-generated method stub
					if(arg0 instanceof Boolean){
						
						if((Boolean)arg0){
							//
						}
					}
				
					
				}
				
    		});
    		dialog.show();
    		
    		this.uiWindow.close();
                	
        }
        
        
        
        
        
        
    }

    /**
     * output btnCancel_actionPerformed method
     */
    protected void btnCancel_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.btnCancel_actionPerformed(e);
        this.uiWindow.close();
    }

}