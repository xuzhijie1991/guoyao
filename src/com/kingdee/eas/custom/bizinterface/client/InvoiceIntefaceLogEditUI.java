/**
 * output package name
 */
package com.kingdee.eas.custom.bizinterface.client;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectBlock;
import com.kingdee.bos.ctrl.swing.KDScrollPane;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.Invoice4EleasingFacadeFactory;
import com.kingdee.eas.custom.basedata.app.Invoice4EleasingFacadeControllerBean;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.bizinterface.app.InvoiceIntefaceLogControllerBean;
import com.kingdee.eas.custom.bizinterface.util.JsonCacheUtil;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

/**
 * 发票接口日志EditUI
 */
public class InvoiceIntefaceLogEditUI extends AbstractInvoiceIntefaceLogEditUI {
	private static final Logger logger = CoreUIObject
			.getLogger(InvoiceIntefaceLogEditUI.class);

	/**
	 * output class constructor
	 */
	public InvoiceIntefaceLogEditUI() throws Exception {
		super();
		reRun.setEnabled(true);
	}

	

	/**
	 * 界面重载
	 * 
	 * @author weishengli
	 * @date 2019-09-27
	 */
	// @Override
	public void onLoad() throws Exception {
		super.onLoad();

		// kDTextArea1.setMaxLength(100000);
		// kDTextArea1.setToolTipText(null);
		// 设置容器内多行文本框自动出现滚动条
		// kDTextArea1.setAutoscrolls(true);
		// kDTextArea1.setRows(2);
		// kDTextArea2.setAutoscrolls(true);
		// reRun.setEnabled(true);
		// // kDTextArea1.setMaxLength(100000000);
		// // kDTextArea2.setMaxLength(100000000);
		// /*
		// * 自动格式化参数和返回信息
		// */
		// kDTextArea1.addFocusListener(new FocusListener(){
		// // @Override
		// public void focusGained(FocusEvent e) {
		// String text = kDTextArea1.getText();
		// if (text != null &&!"".equals(text)) {
		// kDTextArea1.setText(formatJsonStrByFastJson(text,"rec"));
		// }
		// }
		// // @Override
		// public void focusLost(FocusEvent e) {
		// String text = kDTextArea1.getText();
		// if (text != null &&!"".equals(text)) {
		// kDTextArea1.setText(formatJsonStrByFastJson(text,"rec"));
		// }
		// }
		// });
		// kDTextArea2.addFocusListener(new FocusListener(){
		// // @Override
		// public void focusGained(FocusEvent e) {
		// String text = kDTextArea2.getText();
		// if (text != null &&!"".equals(text)) {
		// kDTextArea2.setText(formatJsonStrByFastJson(text,"res"));
		// }
		// }
		// // @Override
		// public void focusLost(FocusEvent e) {
		// String text = kDTextArea2.getText();
		// if (text != null &&!"".equals(text)) {
		// kDTextArea2.setText(formatJsonStrByFastJson(text,"res"));
		// }
		// }
		// });

	}

	/**
	 * 格式化JSON串
	 * 
	 * @param oldJsonStr
	 *            旧JSON串
	 * @param type
	 *            接受和返回类型
	 * @return 新JSON串
	 * @description 使用fastJson格式化JSON
	 */
	private String formatJsonStrByFastJson(String oldJsonStr, String type) {
		if ("rec".equals(type)) {
			JSONArray json = JSONArray.parseArray(oldJsonStr);
			String formatJsonStr = JSON.toJSONString(json,
					SerializerFeature.PrettyFormat,
					SerializerFeature.WriteMapNullValue,
					SerializerFeature.WriteDateUseDateFormat);
			return formatJsonStr;
		} else {
			JSONObject json = JSONObject.parseObject(oldJsonStr);
			String formatJsonStr = JSON.toJSONString(json,
					SerializerFeature.PrettyFormat,
					SerializerFeature.WriteMapNullValue,
					SerializerFeature.WriteDateUseDateFormat);
			return formatJsonStr;
		}
	}

	/**
	 * 重新执行报表操作按钮
	 * 
	 * @author weishengli
	 * @date 2020-07-24
	 * @desciption 将执行出错的报文重新执行
	 */
	@Override
	public void actionReRunInvoiceLog_actionPerformed(ActionEvent e)
			throws Exception {
		/**
		 * 重新执行报文： 1、获取当前对象中请求报文内容； 2、携带特殊标记，请求接口内容； 3、返回请求结果，更新当前日志状态和内容；
		 */
		String logTitle = this.editData.getLogTitle();

		if (!logTitle.contains("回传")) {
			String errorMsg = "";
			try {
				SourceSysInfo sourceSysInfo = this.editData.getBizSys();
				if (sourceSysInfo == null) {
					MsgBox.showWarning("日志ID未获取到对应的业务来源系统信息");
					return;
				}
				// 时间格式化
				SimpleDateFormat sdf = new SimpleDateFormat(
						"yyyy-MM-dd hh:mm:ss");
				// 请求参数
				String dataParamStr = kDTextArea1.getText();
				// 携带标记重新执行
				Invoice4EleasingFacadeFactory.getRemoteInstance()
						.creatMakeInvoiceReq(dataParamStr,
								sdf.format(new Date()), false, "EAS手动执行",
								sourceSysInfo.getNumber());
			} catch (Exception ex) {
				System.out.println("提交重复执行异常：" + ex.getLocalizedMessage());
				logger.error("提交重复执行异常：" + ex.getLocalizedMessage());
				errorMsg = errorMsg + ex.getLocalizedMessage();
				ex.printStackTrace();
			}
			if ("".equals(errorMsg)) {
				MsgBox.showInfo("当前日志记录执行成功，已生成新的日志记录，请查看！");
			} else {
				MsgBox.showWarning("当前日志记录执行失败：" + errorMsg);
			}
		} else {
			MsgBox.showWarning("当前日志记录属于回传记录，不可直接重复执行，如需回传，请通过对应单据界面回传功能进行操作！");
		}
	}

	public void initUIContentLayout() {
		super.initUIContentLayout();
		KDScrollPane scrollPaneType = new KDScrollPane();
		this.contdataParam.setBoundEditor(scrollPaneType);
		scrollPaneType.getViewport().add(kDTextArea1, null);

		KDScrollPane scrollPaneType1 = new KDScrollPane();
		this.contreturnParam.setBoundEditor(scrollPaneType1);
		scrollPaneType1.getViewport().add(kDTextArea2, null);
	}

	/**
	 * output loadFields method
	 */
	public void loadFields() {
		super.loadFields();
		 byte[] jsonFile=null;
	        byte[] reasonFile=null;
	        if(this.editData.getId()!=null){
	        	try{
	        		InvoiceIntefaceLogCollection ic=  InvoiceIntefaceLogFactory.getRemoteInstance().getInvoiceIntefaceLogCollection("where id='"+this.editData.getId()+"'");
	        		if(ic.size()>0){
	        			jsonFile=ic.get(0).getDataParam();
	        			reasonFile=ic.get(0).getReturnParam();
	        		}
	        	}catch(Exception e){};
	        
	        	
	        if(jsonFile!=null)
	        { 
	        	kDTextArea1.setText(BizUpdateUtils.file2String(jsonFile));
	        
	        }
	        if(reasonFile!=null)
	        { 
	        	kDTextArea2.setText(BizUpdateUtils.file2String(reasonFile));
	        
	        }
	        }
		// kDTextArea1.setMaxLength(100000);
		// try {
		// InvoiceIntefaceLogInfo invoiceIntefaceLogInfo =
		// InvoiceIntefaceLogFactory
		// .getRemoteInstance().getInvoiceIntefaceLogInfo
		// ("where id='"+this.editData.getId()+"'");
		// kDTextArea1.setText(invoiceIntefaceLogInfo.getDataParam());
		//			
		// } catch (EASBizException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// } catch (BOSException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		// 重新加载字段
		// try {
		// InvoiceIntefaceLogInfo invoiceIntefaceLogInfo =
		// InvoiceIntefaceLogFactory
		// .getRemoteInstance().getInvoiceIntefaceLogInfo
		// ("where id='"+this.editData.getId()+"'");
		// if (invoiceIntefaceLogInfo.isFile()) {
		// //加载接口配置信息（编码唯一）
		// BizInterfaceConfigInfo bizInterfaceConfigInfo =
		// BizInterfaceConfigFactory
		// .getRemoteInstance().getBizInterfaceConfigInfo
		// ("where interfaceNumber = 'BIZ_INTER_KP'");
		// //判断EAS系统中接口是否已做配置
		// if (bizInterfaceConfigInfo != null) {
		// if (invoiceIntefaceLogInfo != null) {
		// //读取数据
		// String[] dataParam =
		// invoiceIntefaceLogInfo.getDataParam().split("&");
		// //文件路径动态处理
		// String dyncFolderReq = "",dyncFolderRes = "";
		// if(dataParam[0] != null && !"".equals(dataParam[0])){
		// dyncFolderReq = dataParam[0]+ dataParam[1].substring(0, 8)+"\\";
		// }
		// String readDateFromFile1
		// =InvoiceIntefaceLogFactory.getRemoteInstance(
		// ).readDateFromFileByJsonCashUtil(dyncFolderReq, dataParam[1],
		// bizInterfaceConfigInfo.getMassageCode().getValue());
		//kDTextArea1.setText(formatJsonStrByFastJson(readDateFromFile1,"rec"));
		// String[] returnParam =
		// invoiceIntefaceLogInfo.getReturnParam().split("&");
		// if(returnParam[0] != null && !"".equals(returnParam[0])){
		// dyncFolderRes = returnParam[0]+ returnParam[1].substring(0, 8)+"\\";
		// }
		// String readDateFromFile2 =
		// InvoiceIntefaceLogFactory.getRemoteInstance
		// ().readDateFromFileByJsonCashUtil(dyncFolderRes, returnParam[1],
		// bizInterfaceConfigInfo.getMassageCode().getValue());
		//kDTextArea2.setText(formatJsonStrByFastJson(readDateFromFile2,"res"));
		// }
		// }
		//        		
		// }
		//        	
		// } catch (EASBizException e) {
		// e.printStackTrace();
		// } catch (BOSException e) {
		// e.printStackTrace();
		// }
	}

	/**
	 * output storeFields method
	 */
	public void storeFields() {
		super.storeFields();
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface()
			throws Exception {
		return com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory
				.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData() {
		com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo objectValue = new com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo();
		objectValue
				.setCreator((com.kingdee.eas.base.permission.UserInfo) (com.kingdee.eas.common.client.SysContext
						.getSysContext().getCurrentUser()));

		return objectValue;
	}
	 public void actionSave_actionPerformed(ActionEvent e) throws Exception
	    {
	    	String json=this.kDTextArea1.getText();
	        String reason=kDTextArea2.getText();
	        
	        this.editData.setDataParam(BizUpdateUtils.String2file(json));
	    	this.editData.setReturnParam(BizUpdateUtils.String2file(reason));
	    	
	    	kDTextArea1.setText("");
	    	kDTextArea2.setText("");
	        super.actionSave_actionPerformed(e);
	       
	       
	    }
	 
	 @Override
	public void actionSubmit_actionPerformed(ActionEvent e) throws Exception {
		// TODO Auto-generated method stub
		 String json=this.kDTextArea1.getText();
	        String reason=kDTextArea2.getText();
	        
	        this.editData.setDataParam(BizUpdateUtils.String2file(json));
	    	this.editData.setReturnParam(BizUpdateUtils.String2file(reason));
	    	
	    	kDTextArea1.setText("");
	    	kDTextArea2.setText("");
		super.actionSubmit_actionPerformed(e);
	}
	 
	 
}