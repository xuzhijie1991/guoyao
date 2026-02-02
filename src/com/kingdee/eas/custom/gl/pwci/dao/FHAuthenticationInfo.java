package com.kingdee.eas.custom.gl.pwci.dao;

public class FHAuthenticationInfo {
	private boolean status;
	private FHAuthenticationUserInfo data;
	private String code;
	private String message;
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public FHAuthenticationUserInfo getData() {
		return data;
	}
	public void setData(FHAuthenticationUserInfo data) {
		this.data = data;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
}
