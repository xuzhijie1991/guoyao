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
import com.kingdee.eas.tm.im.InvoiceBillStatus;
import com.kingdee.eas.tm.im.util.IMUtils;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.util.StringUtils;

import java.awt.Rectangle;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.log4j.Logger;


public class MakeInvoiceFilterUI extends AbstractMakeInvoiceFilterUI
{

    private static final String F7_SUPPLIER_QUERY = "com.kingdee.eas.basedata.master.cssp.app.F7SupplierCompanyQueryWithDefaultStandard";
    private static final String F7_CUSTOMER_QUERY = "com.kingdee.eas.basedata.master.cssp.app.F7CustomerCompanyQueryWithDefaultStandard";
    private static final Logger logger = CoreUIObject.getLogger("com/kingdee/eas/tm/im/client/MakeInvoiceFilterUI");
    private java.awt.event.ItemListener kdComAsstActTypeChange;

    
    protected KDTextField kDTextContractNumber=null;
    protected KDLabelContainer kDLabelContainer_ContractNumber=null;
    
    public MakeInvoiceFilterUI()
        throws Exception
    {
        kdComAsstActTypeChange = null;
        init_appendContractNumber();
        getElementsInfo();
    }
    public void initUIContentLayout()
    {
    	super.initUIContentLayout();
    	initUIContentLayout_ctex();
		
    }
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

    private void getElementsInfo()
    {
        CompositeFilterElement elements = new CompositeFilterElement(0);
        elements.add(new RangeFilterElement("number", prmtNumberFrom, prmtNumberTo));
        RangeFilterElement applicateDateElements = new RangeFilterElement("applicateDate", kDDateApplicateDateFrom, kDDateApplicateDateTo);
        applicateDateElements.addVerifyItem(new VerifyItem(VerifyType.LESS_EQUAL_TYPE, SCMClientUtils.getResource("CompareDate")));
        elements.add(applicateDateElements);
        RangeFilterElement invoiceDateElements = new RangeFilterElement("invoiceDate", kDDateInvoiceDateFrom, kDDateInvoiceDateTo);
        invoiceDateElements.addVerifyItem(new VerifyItem(VerifyType.LESS_EQUAL_TYPE, SCMClientUtils.getResource("CompareDate")));
        elements.add(invoiceDateElements);
        elements.add(new SingleFilterElement("status", kDComboStatus, FilterCommonStatusEnum.NULL));
        elements.add(new SingleFilterElement("currentAccountType", kdComAsstActType, FilterCommonStatusEnum.NULL));
        elements.add(new SingleFilterElement("invoiceType", kDComboInvoiceType, PayInvoiceTypeEnum.DEFAULTTYPE));
        ColConnFilterElement mainOrgElement = new ColConnFilterElement("company.id", prmtCompany);
        mainOrgElement.addVerifyItem(new VerifyItem(VerifyType.REQUIRED_TYPE, SCMClientUtils.getResource("MAINBIZORGISNULL")));
        elements.add(mainOrgElement);
        getFilterManager().setElement(elements);
        getFilterManager().setMainOrgElement(mainOrgElement, "company.id");
    }

    public void onLoad()
        throws Exception
    {
        super.onLoad();
        loadStatus();
        setF7Filter();
        setDefaultValue();
        if(getMainBizOrgF7().getText() != null)
            mainOrgChanged();
        loadAsstActType();
    }

    protected void kdComAsstActType_itemStateChanged(java.awt.event.ItemEvent arg0)
    {
        prmtAcctCussentFrom.setValue(null);
        prmtAcctCussentTo.setValue(null);
        Object obj = kdComAsstActType.getSelectedItem();
        if(obj == null || (obj instanceof FilterCommonStatusEnum))
        {
            prmtAcctCussentFrom.setEnabled(false);
            prmtAcctCussentTo.setEnabled(false);
            return;
        }
        prmtAcctCussentFrom.setEnabled(true);
        prmtAcctCussentTo.setEnabled(true);
        CurrentAccountType asstActType = (CurrentAccountType)obj;
        if(CurrentAccountType.CUSTOMER == asstActType)
        {
            prmtAcctCussentFrom.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7CustomerCompanyQueryWithDefaultStandard");
            prmtAcctCussentTo.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7CustomerCompanyQueryWithDefaultStandard");
        } else
        if(CurrentAccountType.SUPPLIER == asstActType)
        {
            prmtAcctCussentFrom.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierCompanyQueryWithDefaultStandard");
            prmtAcctCussentTo.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierCompanyQueryWithDefaultStandard");
        }
        prmtAcctCussentFrom.setHasCUDefaultFilter(false);
        prmtAcctCussentTo.setHasCUDefaultFilter(false);
    }

    private void loadAsstActType()
    {
        kdComAsstActType.removeAllItems();
        kdComAsstActType.addItem(FilterCommonStatusEnum.NULL);
        kdComAsstActType.addItem(CurrentAccountType.CUSTOMER);
        kdComAsstActType.addItem(CurrentAccountType.SUPPLIER);
    }

    private void loadStatus()
    {
        kDComboStatus.removeAllItems();
        kDComboStatus.addItem(FilterCommonStatusEnum.NULL);
        kDComboStatus.addItems(InvoiceBillStatus.getEnumList().toArray());
    }

    private void setF7Filter()
    {
        setBillNumberF7s(new KDBizPromptBox[] {
            prmtNumberFrom, prmtNumberTo
        });
        f7Manager.registerContextChangeF7(prmtNumberFrom, getPropertyOfMainBizOrg());
        f7Manager.registerContextChangeF7(prmtNumberTo, getPropertyOfMainBizOrg());
    }

    public KDBizPromptBox getMainBizOrgF7()
    {
        return prmtCompany;
    }

    protected OrgType getMainBizOrgType()
    {
        return OrgType.Company;
    }

    protected String getViewPermission()
    {
        return "im_makeInvoice_view";
    }

    protected String getPropertyOfMainBizOrg()
    {
        return "company.id";
    }

    protected void setDefaultValue()
    {
        SCMQueryFormat.formatStartTime(kDDateApplicateDateFrom);
        SCMQueryFormat.formatEndTime(kDDateApplicateDateTo);
        radioHead.setSelected(true);
        kDTextReceiveCompany.setText(null);
        kDTextTaxNumber.setText(null);
        kDTextContractNumber.setText(null);
        kDTextInvoiceNo.setText(null);
        kdComAsstActType.setSelectedItem(null);
        prmtAcctCussentFrom.setValue(null);
        prmtAcctCussentTo.setValue(null);
    }

    public FilterInfo getFilterInfo()
    {
        FilterInfo filterInfo = super.getFilterInfo();
        FilterInfo newFilterInfo = new FilterInfo();
        if(radioHead.isSelected())
        {
            FilterItemInfo filterDisplay = new FilterItemInfo("entry.seq", new Integer(1), CompareType.EQUALS);
            newFilterInfo.getFilterItems().add(filterDisplay);
        } else
        if(radioEntry.isSelected())
        {
            FilterItemInfo filterDisplay = new FilterItemInfo("entry.seq", new Integer(0), CompareType.NOTEQUALS);
            newFilterInfo.getFilterItems().add(filterDisplay);
        }
        if(!StringUtils.isEmpty(kDTextReceiveCompany.getText()))
            newFilterInfo.getFilterItems().add(new FilterItemInfo("receiveCompany", (new StringBuilder()).append("%").append(kDTextReceiveCompany.getText()).append("%").toString(), CompareType.LIKE));
        if(!StringUtils.isEmpty(kDTextTaxNumber.getText()))
            newFilterInfo.getFilterItems().add(new FilterItemInfo("taxNumber", (new StringBuilder()).append("%").append(kDTextTaxNumber.getText()).append("%").toString(), CompareType.LIKE));
        if(!StringUtils.isEmpty(kDTextContractNumber.getText()))
            newFilterInfo.getFilterItems().add(new FilterItemInfo("entry.contractNumber", (new StringBuilder()).append("%").append(kDTextContractNumber.getText()).append("%").toString(), CompareType.LIKE));
        if(!StringUtils.isEmpty(kDTextInvoiceNo.getText()))
            newFilterInfo.getFilterItems().add(new FilterItemInfo("invoiceNo", (new StringBuilder()).append("%").append(kDTextInvoiceNo.getText()).append("%").toString(), CompareType.LIKE));
        Object obj = kdComAsstActType.getSelectedItem();
        if(obj != null && (obj instanceof CurrentAccountType))
        {
            CurrentAccountType asstActType = (CurrentAccountType)obj;
            if(CurrentAccountType.CUSTOMER == asstActType)
            {
                CustomerInfo fromInfo = (CustomerInfo)prmtAcctCussentFrom.getValue();
                CustomerInfo toInfo = (CustomerInfo)prmtAcctCussentTo.getValue();
                newFilterInfo.getFilterItems().add(new FilterItemInfo("currentAccountType", asstActType.getValue(), CompareType.EQUALS));
                if(fromInfo != null)
                    newFilterInfo.getFilterItems().add(new FilterItemInfo("currAcctCustomer.number", fromInfo.getNumber(), CompareType.GREATER_EQUALS));
                if(toInfo != null)
                    newFilterInfo.getFilterItems().add(new FilterItemInfo("currAcctCustomer.number", toInfo.getNumber(), CompareType.LESS_EQUALS));
            } else
            if(CurrentAccountType.SUPPLIER == asstActType)
            {
                SupplierInfo fromInfo = (SupplierInfo)prmtAcctCussentFrom.getValue();
                SupplierInfo toInfo = (SupplierInfo)prmtAcctCussentTo.getValue();
                newFilterInfo.getFilterItems().add(new FilterItemInfo("currentAccountType", asstActType.getValue(), CompareType.EQUALS));
                if(fromInfo != null)
                    newFilterInfo.getFilterItems().add(new FilterItemInfo("currAcctSupplier.number", fromInfo.getNumber(), CompareType.GREATER_EQUALS));
                if(toInfo != null)
                    newFilterInfo.getFilterItems().add(new FilterItemInfo("currAcctSupplier.number", toInfo.getNumber(), CompareType.LESS_EQUALS));
            }
        }
        try
        {
            filterInfo.mergeFilter(newFilterInfo, "and");
        }
        catch(BOSException e)
        {
            handUIException(e);
            SysUtil.abort();
        }
        return filterInfo;
    }

    public void loadData(EntityViewInfo entityViewInfo)
    {
        super.loadData(entityViewInfo);
        FilterItemCollection filters = entityViewInfo.getFilter().getFilterItems();
        Object obj = IMUtils.getCompareValue(filters, "receiveCompany", CompareType.LIKE);
        if(obj != null)
            kDTextReceiveCompany.setText(obj.toString().split("%")[1]);
        else
            kDTextReceiveCompany.setText(null);
        obj = IMUtils.getCompareValue(filters, "taxNumber", CompareType.LIKE);
        if(obj != null)
            kDTextTaxNumber.setText(obj.toString().split("%")[1]);
        else
            kDTextTaxNumber.setText(null);
        obj = IMUtils.getCompareValue(filters, "contractNumber", CompareType.LIKE);
        if(obj != null)
            kDTextContractNumber.setText(obj.toString().split("%")[1]);
        else
            kDTextContractNumber.setText(null);
        obj = IMUtils.getCompareValue(filters, "invoiceNo", CompareType.LIKE);
        if(obj != null)
            kDTextInvoiceNo.setText(obj.toString().split("%")[1]);
        else
            kDTextInvoiceNo.setText(null);
        obj = IMUtils.getCompareValue(filters, "entry.seq", CompareType.EQUALS);
        if(obj == null)
            radioEntry.setSelected(true);
        else
        if(obj instanceof Integer)
        {
            int intValue = ((Integer)obj).intValue();
            if(intValue == 1)
                radioHead.setSelected(true);
        }
        obj = IMUtils.getCompareValue(filters, "currentAccountType", CompareType.EQUALS);
        if(obj == null)
        {
            kdComAsstActType.setSelectedItem(null);
            prmtAcctCussentFrom.setEnabled(false);
            prmtAcctCussentTo.setEnabled(false);
            prmtAcctCussentFrom.setValue(null);
            prmtAcctCussentTo.setValue(null);
        } else
        if("1".equals(obj))
        {
            kdComAsstActType.setSelectedItem(CurrentAccountType.CUSTOMER);
            prmtAcctCussentFrom.setEnabled(true);
            prmtAcctCussentTo.setEnabled(true);
            Object fromObj = IMUtils.getCompareValue(filters, "currAcctCustomer.number", CompareType.GREATER_EQUALS);
            Object toObj = IMUtils.getCompareValue(filters, "currAcctCustomer.number", CompareType.LESS_EQUALS);
            try
            {
                if(fromObj != null)
                    prmtAcctCussentFrom.setValue(CustomerFactory.getRemoteInstance().getCustomerInfo((new StringBuilder()).append("select id,number,name where number = '").append(fromObj).append("'").toString()));
                if(toObj != null)
                    prmtAcctCussentTo.setValue(CustomerFactory.getRemoteInstance().getCustomerInfo((new StringBuilder()).append("select id,number,name where number = '").append(toObj).append("'").toString()));
            }
            catch(Exception e)
            {
                handUIException(e);
                SysUtil.abort();
            }
        } else
        if("2".equals(obj))
        {
            kdComAsstActType.setSelectedItem(CurrentAccountType.SUPPLIER);
            prmtAcctCussentFrom.setEnabled(true);
            prmtAcctCussentTo.setEnabled(true);
            Object fromObj = IMUtils.getCompareValue(filters, "currAcctSupplier.number", CompareType.GREATER_EQUALS);
            Object toObj = IMUtils.getCompareValue(filters, "currAcctSupplier.number", CompareType.LESS_EQUALS);
            try
            {
                if(fromObj != null)
                    prmtAcctCussentFrom.setValue(SupplierFactory.getRemoteInstance().getSupplierInfo((new StringBuilder()).append("select id,number,name where number = '").append(fromObj).append("'").toString()));
                if(toObj != null)
                    prmtAcctCussentTo.setValue(SupplierFactory.getRemoteInstance().getSupplierInfo((new StringBuilder()).append("select id,number,name where number = '").append(toObj).append("'").toString()));
            }
            catch(Exception e)
            {
                handUIException(e);
                SysUtil.abort();
            }
        }
    }

    public void afterMainOrgChanged(String ids)
    {
        super.afterMainOrgChanged(ids);
        if(ids == null)
            return;
        String idStr[] = ids.split(",");
        Set idSet = new HashSet();
        for(int i = 0; i < idStr.length; i++)
            idSet.add(idStr[i]);

        EntityViewInfo view = new EntityViewInfo();
        FilterInfo filter = new FilterInfo();
        filter.getFilterItems().add(new FilterItemInfo("companyOrgUnit.id", ids, CompareType.INCLUDE));
        filter.getFilterItems().add(new FilterItemInfo("usedStatus", new Integer(1)));
        view.setFilter(filter);
        prmtAcctCussentFrom.setEntityViewInfo(view);
        prmtAcctCussentTo.setEntityViewInfo(view);
    }

}
