/*** Eclipse Class Decompiler plugin, copyright (c) 2012 Chao Chen (cnfree2000@hotmail.com) ***/
package com.kingdee.eas.tm.im.client;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.swing.KDComboBox;
import com.kingdee.bos.ctrl.swing.KDLabelContainer;
import com.kingdee.bos.ctrl.swing.KDLayout;
import com.kingdee.bos.ctrl.swing.KDRadioButton;
import com.kingdee.bos.ctrl.swing.KDTextField;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemCollection;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.ICustomer;
import com.kingdee.eas.basedata.master.cssp.ISupplier;
import com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.OrgType;
import com.kingdee.eas.scm.common.client.SCMClientUtils;
import com.kingdee.eas.scm.common.filter.ColConnFilterElement;
import com.kingdee.eas.scm.common.filter.CompositeFilterElement;
import com.kingdee.eas.scm.common.filter.QueryFilterManager;
import com.kingdee.eas.scm.common.filter.RangeFilterElement;
import com.kingdee.eas.scm.common.filter.SingleFilterElement;
import com.kingdee.eas.scm.common.util.F7ContextManager;
import com.kingdee.eas.scm.common.util.SCMQueryFormat;
import com.kingdee.eas.scm.common.verify.VerifyItem;
import com.kingdee.eas.scm.common.verify.VerifyType;
import com.kingdee.eas.tm.im.CurrentAccountType;
import com.kingdee.eas.tm.im.FilterCommonStatusEnum;
import com.kingdee.eas.tm.im.MakeInvoiceReqStatusEnum;
import com.kingdee.eas.tm.im.util.IMUtils;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.util.StringUtils;

import java.awt.Rectangle;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.log4j.Logger;

public class MakeInvoiceReqFilterUI extends AbstractMakeInvoiceReqFilterUI
{
  private static final Logger logger = CoreUIObject.getLogger(MakeInvoiceReqFilterUI.class);
  private static final String F7_SUPPLIER_QUERY = "com.kingdee.eas.basedata.master.cssp.app.F7SupplierCompanyQueryWithDefaultStandard";
  private static final String F7_CUSTOMER_QUERY = "com.kingdee.eas.basedata.master.cssp.app.F7CustomerCompanyQueryWithDefaultStandard";
  private ItemListener kdComAsstActTypeChange = null;

  
  public MakeInvoiceReqFilterUI()
    throws Exception
  {
	  init_appendContractNumber();
    getElementsInfo();
  }

  private void getElementsInfo() {
    CompositeFilterElement elements = new CompositeFilterElement(0);
    elements.add(new RangeFilterElement("number", this.prmtNumberFrom, this.prmtNumberTo));

    RangeFilterElement applicateDateElements = new RangeFilterElement("bizDate", this.kDDateApplicateDateFrom, this.kDDateApplicateDateTo);
    applicateDateElements.addVerifyItem(new VerifyItem(VerifyType.LESS_EQUAL_TYPE, SCMClientUtils.getResource("CompareDate")));
    elements.add(applicateDateElements);

    RangeFilterElement planInvoiceDateElements = new RangeFilterElement("planInvoiceDate", this.kDPlanInvoiceDateFrom, this.kDPlanInvoiceDateTo);
    planInvoiceDateElements.addVerifyItem(new VerifyItem(VerifyType.LESS_EQUAL_TYPE, SCMClientUtils.getResource("CompareDate")));
    elements.add(planInvoiceDateElements);

    RangeFilterElement invoiceDateElements = new RangeFilterElement("invoiceDate", this.kDInvoiceDateFrom, this.kDInvoiceDateTo);
    invoiceDateElements.addVerifyItem(new VerifyItem(VerifyType.LESS_EQUAL_TYPE, SCMClientUtils.getResource("CompareDate")));
    elements.add(invoiceDateElements);

    elements.add(new SingleFilterElement("status", this.kDComboStatus, FilterCommonStatusEnum.NULL));
    elements.add(new SingleFilterElement("invoiceType", this.kDComboInvoiceType, PayInvoiceTypeEnum.DEFAULTTYPE));

    ColConnFilterElement mainOrgElement = new ColConnFilterElement("company.id", this.prmtCompany);
    mainOrgElement.addVerifyItem(new VerifyItem(VerifyType.REQUIRED_TYPE, SCMClientUtils.getResource("MAINBIZORGISNULL")));

    elements.add(mainOrgElement);
    getFilterManager().setElement(elements);
    getFilterManager().setMainOrgElement(mainOrgElement, "company.id");
  }

  public void onLoad() throws Exception {
    super.onLoad();
    loadStatus();
    setF7Filter();
    setDefaultValue();
    if (getMainBizOrgF7().getText() != null) {
      mainOrgChanged();
    }
    loadAsstActType();
  }

  private void loadAsstActType()
  {
    this.kdComAsstActType.removeAllItems();
    this.kdComAsstActType.addItem(FilterCommonStatusEnum.NULL);
    this.kdComAsstActType.addItem(CurrentAccountType.CUSTOMER);
    this.kdComAsstActType.addItem(CurrentAccountType.SUPPLIER);
  }

  protected void kdComAsstActType_itemStateChanged(ItemEvent arg0)
  {
    this.prmtAcctCussentFrom.setValue(null);
    this.prmtAcctCussentTo.setValue(null);
    Object obj = this.kdComAsstActType.getSelectedItem();
    if ((obj == null) || (obj instanceof FilterCommonStatusEnum)) {
      this.prmtAcctCussentFrom.setEnabled(false);
      this.prmtAcctCussentTo.setEnabled(false);
      return;
    }
    this.prmtAcctCussentFrom.setEnabled(true);
    this.prmtAcctCussentTo.setEnabled(true);

    CurrentAccountType asstActType = (CurrentAccountType)obj;
    if (CurrentAccountType.CUSTOMER == asstActType) {
      this.prmtAcctCussentFrom.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7CustomerCompanyQueryWithDefaultStandard");
      this.prmtAcctCussentTo.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7CustomerCompanyQueryWithDefaultStandard");
    } else if (CurrentAccountType.SUPPLIER == asstActType) {
      this.prmtAcctCussentFrom.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierCompanyQueryWithDefaultStandard");
      this.prmtAcctCussentTo.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierCompanyQueryWithDefaultStandard");
    }
    this.prmtAcctCussentFrom.setHasCUDefaultFilter(false);
    this.prmtAcctCussentTo.setHasCUDefaultFilter(false);
  }

  private void loadStatus()
  {
    this.kDComboStatus.removeAllItems();
    this.kDComboStatus.addItem(FilterCommonStatusEnum.NULL);
    this.kDComboStatus.addItems(MakeInvoiceReqStatusEnum.getEnumList().toArray());
  }

  private void setF7Filter()
  {
    setBillNumberF7s(new KDBizPromptBox[] { this.prmtNumberFrom, this.prmtNumberTo });
    this.f7Manager.registerContextChangeF7(this.prmtNumberFrom, getPropertyOfMainBizOrg());
    this.f7Manager.registerContextChangeF7(this.prmtNumberTo, getPropertyOfMainBizOrg());
  }

  public KDBizPromptBox getMainBizOrgF7()
  {
    return this.prmtCompany; }

  protected OrgType getMainBizOrgType() {
    return OrgType.Company; }

  protected String getViewPermission() {
    return "im_makeInvoiceReq_view"; }

  protected String getPropertyOfMainBizOrg() {
    return "company.id"; }

  protected void setDefaultValue() {
    SCMQueryFormat.formatStartTime(this.kDDateApplicateDateFrom);
    SCMQueryFormat.formatEndTime(this.kDDateApplicateDateTo);
    this.radioHead.setSelected(true);
    this.kDTextReceiveCompany.setText(null);
    this.kDTextTaxNumber.setText(null);
    this.kDTextInvoiceNo.setText(null);
  }

  public FilterInfo getFilterInfo() {
    FilterInfo filterInfo = super.getFilterInfo();
    FilterInfo newFilterInfo = new FilterInfo();

    if (this.radioHead.isSelected()) {
      FilterItemInfo filterDisplay = new FilterItemInfo("entries.seq", new Integer(1), CompareType.EQUALS);
      newFilterInfo.getFilterItems().add(filterDisplay);
    } else if (this.radioEntry.isSelected()) {
      FilterItemInfo filterDisplay = new FilterItemInfo("entries.seq", new Integer(0), CompareType.NOTEQUALS);
      newFilterInfo.getFilterItems().add(filterDisplay);
    }
    if (!(StringUtils.isEmpty(this.kDTextReceiveCompany.getText()))) {
      newFilterInfo.getFilterItems().add(new FilterItemInfo("recOrgName", "%" + this.kDTextReceiveCompany.getText() + "%", CompareType.LIKE));
    }
    if (!(StringUtils.isEmpty(this.kDTextTaxNumber.getText()))) {
      newFilterInfo.getFilterItems().add(new FilterItemInfo("taxNumber", "%" + this.kDTextTaxNumber.getText() + "%", CompareType.LIKE));
    }
    if (!(StringUtils.isEmpty(this.kDTextInvoiceNo.getText()))) {
      newFilterInfo.getFilterItems().add(new FilterItemInfo("invoiceNo", "%" + this.kDTextInvoiceNo.getText() + "%", CompareType.LIKE));
    }
    if(!StringUtils.isEmpty(kDTextContractNumber.getText()))
        newFilterInfo.getFilterItems().add(new FilterItemInfo("entries.contractNumber", (new StringBuilder()).append("%").append(kDTextContractNumber.getText()).append("%").toString(), CompareType.LIKE));
	
    Object obj = this.kdComAsstActType.getSelectedItem();
    if ((obj != null) && (obj instanceof CurrentAccountType)) {
      newFilterInfo.getFilterItems().add(new FilterItemInfo("asstActType.name", ((CurrentAccountType)obj).getAlias(), CompareType.EQUALS));
    }

    if ((obj != null) && (obj instanceof CurrentAccountType)) {
      CurrentAccountType asstActType = (CurrentAccountType)obj;
      if (CurrentAccountType.CUSTOMER == asstActType) {
        CustomerInfo fromInfo = (CustomerInfo)this.prmtAcctCussentFrom.getValue();
        CustomerInfo toInfo = (CustomerInfo)this.prmtAcctCussentTo.getValue();
        if (fromInfo != null)
          newFilterInfo.getFilterItems().add(new FilterItemInfo("asstActNumber", fromInfo.getNumber(), CompareType.GREATER_EQUALS));
        if (toInfo != null)
          newFilterInfo.getFilterItems().add(new FilterItemInfo("asstActNumber", toInfo.getNumber(), CompareType.LESS_EQUALS));
      } else if (CurrentAccountType.SUPPLIER == asstActType) {
        SupplierInfo fromInfo = (SupplierInfo)this.prmtAcctCussentFrom.getValue();
        SupplierInfo toInfo = (SupplierInfo)this.prmtAcctCussentTo.getValue();
        if (fromInfo != null)
          newFilterInfo.getFilterItems().add(new FilterItemInfo("asstActNumber", fromInfo.getNumber(), CompareType.GREATER_EQUALS));
        if (toInfo != null)
          newFilterInfo.getFilterItems().add(new FilterItemInfo("asstActNumber", toInfo.getNumber(), CompareType.LESS_EQUALS));
      }
    }
    try {
      filterInfo.mergeFilter(newFilterInfo, "and");
    } catch (BOSException e) {
      handUIException(e);
      SysUtil.abort();
    }
    return filterInfo;
  }

  public void loadData(EntityViewInfo entityViewInfo) {
    super.loadData(entityViewInfo);
    FilterItemCollection filters = entityViewInfo.getFilter().getFilterItems();
    Object obj = IMUtils.getCompareValue(filters, "recOrgName", CompareType.LIKE);
    if (obj != null)
      this.kDTextReceiveCompany.setText(obj.toString().split("%")[1]);
    else {
      this.kDTextReceiveCompany.setText(null);
    }
    obj = IMUtils.getCompareValue(filters, "taxNumber", CompareType.LIKE);
    if (obj != null)
      this.kDTextTaxNumber.setText(obj.toString().split("%")[1]);
    else {
      this.kDTextTaxNumber.setText(null);
    }
    obj = IMUtils.getCompareValue(filters, "invoiceNo", CompareType.LIKE);
    if (obj != null)
      this.kDTextInvoiceNo.setText(obj.toString().split("%")[1]);
    else {
      this.kDTextInvoiceNo.setText(null);
    }
    obj = IMUtils.getCompareValue(filters, "entries.seq", CompareType.EQUALS);
    if (obj == null) {
      this.radioEntry.setSelected(true);
    } else if (obj instanceof Integer)
    {
      int intValue = ((Integer)obj).intValue();

      if (intValue == 1) {
        this.radioHead.setSelected(true);
      }
    }
    obj = IMUtils.getCompareValue(filters, "contractNumber", CompareType.LIKE);
    if(obj != null)
        kDTextContractNumber.setText(obj.toString().split("%")[1]);
    else
        kDTextContractNumber.setText(null);
    
    obj = IMUtils.getCompareValue(filters, "asstActType.name", CompareType.EQUALS);
    if (obj == null) {
      this.kdComAsstActType.setSelectedItem(null);
      this.prmtAcctCussentFrom.setValue(null);
      this.prmtAcctCussentTo.setValue(null);
    } else if (CurrentAccountType.CUSTOMER.getAlias().equals(obj)) {
      this.kdComAsstActType.setSelectedItem(CurrentAccountType.CUSTOMER);
      Object fromObj = IMUtils.getCompareValue(filters, "asstActNumber", CompareType.GREATER_EQUALS);
      Object toObj = IMUtils.getCompareValue(filters, "asstActNumber", CompareType.LESS_EQUALS);
      try {
        if (fromObj != null)
          this.prmtAcctCussentFrom.setValue(CustomerFactory.getRemoteInstance().getCustomerInfo("select id,number,name where number = '" + fromObj + "'"));
        if (toObj != null)
          this.prmtAcctCussentTo.setValue(CustomerFactory.getRemoteInstance().getCustomerInfo("select id,number,name where number = '" + toObj + "'"));
      } catch (Exception e) {
        handUIException(e);
        SysUtil.abort();
      }
    } else if (CurrentAccountType.SUPPLIER.getAlias().equals(obj)) {
      this.kdComAsstActType.setSelectedItem(CurrentAccountType.SUPPLIER);
      Object fromObj = IMUtils.getCompareValue(filters, "asstActNumber", CompareType.GREATER_EQUALS);
      Object toObj = IMUtils.getCompareValue(filters, "asstActNumber", CompareType.LESS_EQUALS);
      try {
        if (fromObj != null)
          this.prmtAcctCussentFrom.setValue(SupplierFactory.getRemoteInstance().getSupplierInfo("select id,number,name where number = '" + fromObj + "'"));
        if (toObj != null)
          this.prmtAcctCussentTo.setValue(SupplierFactory.getRemoteInstance().getSupplierInfo("select id,number,name where number = '" + toObj + "'"));
      } catch (Exception e) {
        handUIException(e);
        SysUtil.abort();
      }
    }
  }

  public void afterMainOrgChanged(String ids)
  {
    super.afterMainOrgChanged(ids);
    if (ids == null) {
      return;
    }
    String[] idStr = ids.split(",");
    Set idSet = new HashSet();
    for (int i = 0; i < idStr.length; ++i) {
      idSet.add(idStr[i]);
    }
    EntityViewInfo view = new EntityViewInfo();
    FilterInfo filter = new FilterInfo();
    filter.getFilterItems().add(new FilterItemInfo("companyOrgUnit.id", ids, CompareType.INCLUDE));
    filter.getFilterItems().add(new FilterItemInfo("usedStatus", new Integer(1)));
    view.setFilter(filter);
    this.prmtAcctCussentFrom.setEntityViewInfo(view);
    this.prmtAcctCussentTo.setEntityViewInfo(view);
  }
  

  
  protected KDTextField kDTextContractNumber=null;
  protected KDLabelContainer kDLabelContainer_ContractNumber=null;
  public void initUIContentLayout_ctex()
  {
  	add(this.kDLabelContainer_ContractNumber, new KDLayout.Constraints(300, 205, 190, 19,0));
  	this.kDLabelContainer_ContractNumber.setBoundEditor(this.kDTextContractNumber);
  	this.kDLabelContainer_ContractNumber.setBounds(new Rectangle(300, 205, 190, 19));
  }
  public void init_appendContractNumber()
  {
  	kDLabelContainer_ContractNumber=new KDLabelContainer();
  	this.kDTextContractNumber=new KDTextField();
  	this.kDLabelContainer_ContractNumber.setName("kDLabelContainer_ContractNumber");
  	
  	this.kDTextContractNumber.setName("kDTextContractNumber");
  	this.kDLabelContainer_ContractNumber.setBoundLabelText("ºÏÍ¬±àºÅ");
		this.kDLabelContainer_ContractNumber.setBoundLabelUnderline(true);
		this.kDLabelContainer_ContractNumber.setBoundLabelLength(56);
		this.kDLabelContainer_ContractNumber.setBoundEditor(this.kDTextTaxNumber);
		//add(this.kDLabelContainer_ContractNumber, new KDLayout.Constraints(240, 205, 282, 19,0));
  }
  public void initUIContentLayout()
  {
  	super.initUIContentLayout();
  	initUIContentLayout_ctex();
		
  }

}