package com.kingdee.eas.custom.businessbills.voucherutils;

import java.rmi.RemoteException;

import javax.xml.namespace.QName;
import javax.xml.rpc.ServiceException;

import org.apache.axis.client.Call;
import org.apache.axis.client.Service;
import org.apache.axis.message.SOAPHeaderElement;

/**
 * 登陆测试类
 * @author zhuliang_li
 * @version 2022-03-22
 */
public class LoginTest {
	
	protected static final String IP = "localhost";
	protected static final String PORT = "6888";
	protected static final String DC = "EAS850SQL_ZN";
	protected static final String USERNAME = "lhh11";
	protected static final String PASSWORD = "";
	protected static final String LANG = "l2";
	
	protected Call call = null;
	protected WSContext ctx = null;
	
	//调用登陆接口
	protected boolean login() throws ServiceException, RemoteException {
		Service service = new Service();
		call = (Call) service.createCall();
		
		call.setOperationName("login");
		call.setTargetEndpointAddress("http://"+IP+":"+PORT+"/ormrpc/services/EASLogin");
		call.setReturnType(new QName("urn:client", "WSContext"));
		call.setReturnClass(WSContext.class);
		call.setReturnQName(new QName("", "loginReturn"));
		//超时设置
		call.setTimeout(Integer.valueOf(4 * 60 * 60 * 1000));
		call.setMaintainSession(true);
		//登陆接口参数
		ctx = (WSContext) call.invoke(new Object[]{USERNAME, PASSWORD, "eas", DC, LANG, Integer.valueOf(0)});
		if(ctx.getSessionId() == null){
			System.out.println("登陆失败！");
			return false;
		}
		System.out.println(ctx.getSessionId());
		return true;
	}
	
	//登出
	protected void logout() throws ServiceException, RemoteException {
		if(call == null || ctx == null) {
			return;
		}
		//清理
		call.clearOperation();
		call.setOperationName("logout");
		call.setTargetEndpointAddress("http://"+IP+":"+PORT+"/ormrpc/services/EASLogin");
		//设置登录返回的session在soap头 
		SOAPHeaderElement header = new SOAPHeaderElement(
				"http://login.webservice.bos.kingdee.com", "SessionId", ctx.getSessionId());
		call.addHeader(header);
		call.invoke(new Object[]{USERNAME, "eas", DC, LANG});
	}
	
	//执行调用
	protected void execute() throws Exception {
		try {
			if(!login()) {
				return;
			}
			process();
		}
		finally {
			logout();
		}
	}
	
	//业务处理
	protected void process() throws Exception {
		
	}
	
	public static void main(String[] args) throws Exception {
		new LoginTest().execute();
	}
	
}
