package com.kingdee.eas.custom.client;

import java.math.BigDecimal;

public class IncomeBookInternalBodyBean {
	private String period;
	private BigDecimal amount;
	private BigDecimal subAmount;
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public void setSubAmount(BigDecimal subAmount) {
		this.subAmount = subAmount;
	}
	public BigDecimal getSubAmount() {
		return subAmount;
	}
}
