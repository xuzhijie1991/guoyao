package com.kingdee.eas.custom.gl.customer;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.master.cssp.CustomerCollection;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.ICustomer;
import com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum;
import com.kingdee.eas.custom.gl.customer.client.CustomerImpInfo;
import com.kingdee.eas.tm.im.TaxpayerTypeEnum;

public class CustomerNameChangeInfo extends AbstractCustomerNameChangeInfo implements Serializable 
{
	public CustomerNameChangeInfo()
	{
		super();
	}
	protected CustomerNameChangeInfo(String pkField)
	{
		super(pkField);
	}


	public String addCustomerImpInfo(CustomerImpInfo info) throws BOSException{

		//非空检测
		if(null == info.getCustomerNumber() ||"".equals(info.getCustomerNumber())){
			return "客户编号(customerNumber) 不能为空！";
		}
		if(null == info.getChangeDate() ||"".equals(info.getChangeDate())){
			return "变更时间(changeDate) 不能为空！";
		}
		Date changeDate = null;
		try {
			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			changeDate = format.parse(info.getChangeDate());
		} catch (ParseException e) {
			return "变更时间(changeDate):"+info.getChangeDate()+",格式不正确；正确格式yyyy-MM-dd HH:mm:ss";
		}
		//客户名称（变更前）
		if(null == info.getOldName() ||"".equals(info.getOldName())){
			return "客户名称（变更前）(oldName)不能为空！";
		}


		setCustomerNumber(info.getCustomerNumber());//编码
		setChangeDate(changeDate);//变更时间
		setOldName(info.getOldName());//客户名称（变更前）
		setNewName(info.getNewName());//客户名称（变更后）
		//是否开票信息变更
		if(info.isInvoice()){
			setInvoice(BooleanEnum.TRUE);
		}else{
			setInvoice(BooleanEnum.FALSE);
		}

		if(info.isInvoice()){

			/**
			客户已同意删除这三个字段
			//发票类型
			if("0".equals(info.getInvType())){
				setInvType(InvoiceTypeEnum.GENERAL);
			}else if ("1".equals(info.getInvType())){
				setInvType(InvoiceTypeEnum.VALUEADDEDTAX);
			}else {
				return "发票类型（变更后）(invType)不正确;正确格式为：普通发票，增值税发票";
			}


			//是否电子发票（变更后）
			setIsElectronicInvoice(info.isElectronicInvoice());
			//纳税人类别（变更后）
			if(null!=info.getTaxerTyper() && !"".equals(info.getTaxerTyper())){
				if("-1".equals(info.getTaxerTyper())){
					setTaxerTyper(TaxpayerTypeEnum.DEFAULTTYPE);
				}else if("0".equals(info.getTaxerTyper())){
					setTaxerTyper(TaxpayerTypeEnum.COMMONTAXPAYER);
				}else if("1".equals(info.getTaxerTyper())){
					setTaxerTyper(TaxpayerTypeEnum.SMTAXPAYER);
				}else{
					return "纳税人类别（变更后）(taxerTyper):"+info.getTaxerTyper()+"格式不正确；正确格式为：-1（空），0（一般纳税人），1（小规模纳税人）";
				}
			}
			
			**/
			//纳税人识别号（变更后）
			setTaxCoding(info.getTaxCoding());
			//开票电话（变更后）
			setTelephone(info.getTelephone());
			//开户账号（变更后）
			setCardBank(info.getCardBank());
			//开户银行（变更后）
			setOpenBank(info.getOpenBank());
			//开票地址（变更后）
			setAddress(info.getAddress());
		}
		
		if(!isChangeName()&&!info.isInvoice()){
			return "变更信息不完整：客户名称和开票信息都没有变更！";
		}
		
		setState(StateEnum.SUCCEED);
		return null;
	}




	/**
	 * 是否变更名称
	 * @return
	 */
	public boolean  isChangeName(){
		if(null == getNewName() || "".equals(getNewName())){ //新名字为空
			return false;
		}
		if(getNewName().equals(getOldName())){//新名字等于久名字
			return false;
		}
		return true;
	}
}