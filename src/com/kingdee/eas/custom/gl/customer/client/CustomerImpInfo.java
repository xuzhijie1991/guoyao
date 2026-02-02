package com.kingdee.eas.custom.gl.customer.client;

import java.util.Date;


/**
 * 
 * @author hanhao
 *
 */
public class CustomerImpInfo {
	
	
	
	private String customerNumber;//客户编号
	private String changeDate;//变更时间
	private String oldName;//客户名称（变更前）
	private String newName;//客户名称（变更后）
	
	private boolean invoice;//是否开票信息变更
	private String invType;//发票类型（变更后）
	private boolean isElectronicInvoice;//是否电子发票（变更后）
	private String taxerTyper;//纳税人类别（变更后）
	private String taxCoding;//	纳税人识别号（变更后）
	private String telephone;//	开票电话（变更后）
	private String cardBank;//	开户账号（变更后）
	private String openBank;//	开户银行（变更后）
	private String address;//	开票地址（变更后）
	
	
	public String getCustomerNumber() {
		return customerNumber;
	}
	public void setCustomerNumber(String customerNumber) {
		this.customerNumber = customerNumber;
	}
	
	

	
	public String getOldName() {
		return oldName;
	}
	public void setOldName(String oldName) {
		this.oldName = oldName;
	}
	public String getNewName() {
		return newName;
	}
	public void setNewName(String newName) {
		this.newName = newName;
	}
	public boolean isInvoice() {
		return invoice;
	}
	public void setInvoice(boolean invoice) {
		this.invoice = invoice;
	}
	public String getInvType() {
		return invType;
	}
	public void setInvType(String invType) {
		this.invType = invType;
	}
	public boolean isElectronicInvoice() {
		return isElectronicInvoice;
	}
	public void setElectronicInvoice(boolean isElectronicInvoice) {
		this.isElectronicInvoice = isElectronicInvoice;
	}
	public String getTaxerTyper() {
		return taxerTyper;
	}
	public void setTaxerTyper(String taxerTyper) {
		this.taxerTyper = taxerTyper;
	}
	public String getTaxCoding() {
		return taxCoding;
	}
	public void setTaxCoding(String taxCoding) {
		this.taxCoding = taxCoding;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public String getCardBank() {
		return cardBank;
	}
	public void setCardBank(String cardBank) {
		this.cardBank = cardBank;
	}
	public String getOpenBank() {
		return openBank;
	}
	public void setOpenBank(String openBank) {
		this.openBank = openBank;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getChangeDate() {
		return changeDate;
	}
	public void setChangeDate(String changeDate) {
		this.changeDate = changeDate;
	}
	
	

	

}
