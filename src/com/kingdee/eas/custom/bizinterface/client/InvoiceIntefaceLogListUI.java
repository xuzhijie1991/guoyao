/**
 * output package name
 */
package com.kingdee.eas.custom.bizinterface.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.Invoice4EleasingFacadeFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.bizinterface.util.JsonCacheUtil;
import com.kingdee.eas.custom.gl.bizupdate.basedata.BizUpdateFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.BizInterfaceLogUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class InvoiceIntefaceLogListUI extends AbstractInvoiceIntefaceLogListUI
{
	private static final Logger logger = CoreUIObject.getLogger(InvoiceIntefaceLogListUI.class);

	private FilterItemInfo filterDate=null;
	private FilterItemInfo filterDate2=null;
	private FilterItemInfo filterId=null; 
	private int index = 0;
	private FilterItemInfo filterBizSys = null;
	/**
	 * output class constructor
	 */
	public InvoiceIntefaceLogListUI() throws Exception
	{
		super();
		reRunMore.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
	}

	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}

	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		//时间格式化显示
		filterId=null;
		filterDate=null;
		tblMain.getColumn("endDate").getStyleAttributes().setNumberFormat("yyyy-MM-dd HH:mm:ss");
		tblMain.getColumn("startDate").getStyleAttributes().setNumberFormat("yyyy-MM-dd HH:mm:ss");
		tblMain.getColumn("bizDate").getStyleAttributes().setNumberFormat("yyyy-MM-dd HH:mm:ss");
		this.bizDatePicker.setValue(new Date());
		reRunMore.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		reRunMore.setVisible(true);
		reRunMore.setEnabled(true);
	}

	@Override
	protected IQueryExecutor getQueryExecutor(IMetaDataPK arg0,EntityViewInfo arg1) {
		return super.getQueryExecutor(arg0, arg1);
	}
	@Override
	protected FilterInfo getDefaultFilterForQuery() {
		return super.getDefaultFilterForQuery();
	}

	@Override
	protected void beforeExcutQuery(EntityViewInfo arg0) {
		FilterInfo fi=new FilterInfo();
		if(filterId!=null){
			fi.getFilterItems().add(filterId);
		}
		if(filterDate!=null)
		{
			fi.getFilterItems().add(filterDate);	
		}
		if(filterDate2!=null)
		{
			fi.getFilterItems().add(filterDate2);	
		}
		if (filterBizSys!=null) {
			fi.getFilterItems().add(filterBizSys);	
		}
		if(fi.getFilterItems().size()>0)
		{
			try{
				arg0.getFilter().mergeFilter(fi, "AND");
			}catch(Exception e){}
		}
		super.beforeExcutQuery(arg0);
	}

	
	public void testDev(String psTestBizType,String psParam)
	{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		 
		 JSONArray vJA_DataArray = new JSONArray();
		 
		 //switch String not supported
		 JSONObject vjo_OnlyObj=new JSONObject();
		 vjo_OnlyObj.put("bizTypeNumber", psTestBizType);
		 if (psTestBizType.equals("REVO"))
			 vjo_OnlyObj.put("bizID", psParam);
		 else  if (psTestBizType.equals("REDRU"))
		 {
			 vjo_OnlyObj.put("oldBizID", psParam);
			 vjo_OnlyObj.put("bizID", "test1111");
		 }
		 else if (psTestBizType.equals("INV")||psTestBizType.equals("REC"))
		 {
			 vjo_OnlyObj.put("bizTypeNumber","FP00557801");
			 vjo_OnlyObj.put("bizTypeNumber",psTestBizType);
			 vjo_OnlyObj.put("measureUnit","期");
			 vjo_OnlyObj.put("amountPrincipal","145000");
			 vjo_OnlyObj.put("customer","沈阳市浑南区医院");
			 vjo_OnlyObj.put("currency","RMB");
			 vjo_OnlyObj.put("amount","0.01");
			 vjo_OnlyObj.put("amountInterest","0");
			 vjo_OnlyObj.put("costType","RE");
			 vjo_OnlyObj.put("quantity","1");
			 vjo_OnlyObj.put("contractNumber","PL2018001617-01");
			 vjo_OnlyObj.put("taxNumber","12210112738659602J");
			 vjo_OnlyObj.put("InvoiceDescripiton","");
			 vjo_OnlyObj.put("invoiceType","DVATSI");
			 vjo_OnlyObj.put("period","21");
			 vjo_OnlyObj.put("bankNumber","21050110078000000201");
			 vjo_OnlyObj.put("produceName","PL2018001617-01第21期租金");
			 vjo_OnlyObj.put("planid","");
			 vjo_OnlyObj.put("bizID","FP00001296");
			 vjo_OnlyObj.put("price","0.01");
			 vjo_OnlyObj.put("bankAmount","建行沈阳白塔堡支行");
			 vjo_OnlyObj.put("address","沈阳市浑南区华园东路3号");
			 vjo_OnlyObj.put("company","国药控股（中国）融资租赁有限公司");
			 vjo_OnlyObj.put("bizType","DR");
			 vjo_OnlyObj.put("payType","电汇");
			 vjo_OnlyObj.put("recOrgName","沈阳市浑南区医院");
			 vjo_OnlyObj.put("rowNum","1");
			 vjo_OnlyObj.put("telNumber","024-23691587");
			 
		 }
			 
		 vJA_DataArray.add(vjo_OnlyObj);//
		 String test="[\r\n" + 
			" {\r\n" + 
			"  'measureUnit': '期',\r\n" + 
			"  'amountPrincipal': '0',\r\n" + 
			"  'customer': '国药控股山东有限公司',\r\n" + 
			"  'currency': 'RMB',\r\n" + 
			"  'amount': '50000',\r\n" + 
			"  'amountInterest': '0',\r\n" + 
			"  'costType': 'SC',\r\n" + 
			"  'quantity': '1',\r\n" + 
			"  'contractNumber': 'PL2021005875-01',\r\n" + 
			"  'taxNumber': '9137010078719109XP',\r\n" + 
			"  'InvoiceDescripiton': '',\r\n" + 
			"  'invoiceType': 'VATSI',\r\n" + 
			"  'period': '',\r\n" + 
			"  'bankNumber': '3760 1010 0100 5006 50',\r\n" + 
			"  'produceName': 'PL2021005875-01手续费',\r\n" + 
			"  'planid': '8ab3818b7cb73690017cba23544d09c5',\r\n" + 
			"  'bizID': 'FP00557838',\r\n" + 
			"  'price': '50000',\r\n" + 
			"  'bankAmount': '兴业银行济南分行\\\\t',\r\n" + 
			"  'address': '济南市市中区党家街道办事处罗而大街16号',\r\n" + 
			"  'company': '国药控股（中国）融资租赁有限公司',\r\n" + 
			"  'bizTypeNumber': 'INV',\r\n" + 
			"  'bizType': 'DR',\r\n" + 
			"  'payType': '电汇',\r\n" + 
			"  'recOrgName': '国药控股山东有限公司',\r\n" + 
			"  'rowNum': '1',\r\n" + 
			"  'telNumber': '0531-87598135\\\\t\\\\t'\r\n" + 
			" },\r\n" + 
			" {\r\n" + 
			"  'measureUnit': '期',\r\n" + 
			"  'amountPrincipal': '0',\r\n" + 
			"  'customer': '国药控股山东有限公司',\r\n" + 
			"  'currency': 'RMB',\r\n" + 
			"  'amount': '100000',\r\n" + 
			"  'amountInterest': '0',\r\n" + 
			"  'costType': 'BO',\r\n" + 
			"  'quantity': '1',\r\n" + 
			"  'contractNumber': 'PL2021005875-01',\r\n" + 
			"  'taxNumber': '9137010078719109XP',\r\n" + 
			"  'InvoiceDescripiton': '',\r\n" + 
			"  'invoiceType': 'ORRECE',\r\n" + 
			"  'period': '',\r\n" + 
			"  'bankNumber': '3760 1010 0100 5006 50',\r\n" + 
			"  'produceName': 'PL2021005875-01保证金',\r\n" + 
			"  'planid': '8ab3818b7cb73690017cba23544d09d2',\r\n" + 
			"  'bizID': 'FP00557839',\r\n" + 
			"  'price': '100000',\r\n" + 
			"  'bankAmount': '兴业银行济南分行\\\\t',\r\n" + 
			"  'address': '济南市市中区党家街道办事处罗而大街16号',\r\n" + 
			"  'company': '国药控股（中国）融资租赁有限公司',\r\n" + 
			"  'bizTypeNumber': 'REC',\r\n" + 
			"  'bizType': 'DR',\r\n" + 
			"  'payType': '电汇',\r\n" + 
			"  'recOrgName': '国药控股山东有限公司',\r\n" + 
			"  'rowNum': '2',\r\n" + 
			"  'telNumber': '0531-87598135\\\\t\\\\t'\r\n" + 
			" }\r\n" + 
			"]";
		 String dataParamStr=vJA_DataArray.toJSONString();
		 dataParamStr = "[{\"bizID\":\"ff8080818b26ee8a018b27ca94450190\",\"details\":[{\"invoiceNumber\":\"23312000000109473792\"}],\"bizTypeNumber\":\"REDRU\",\"rowNum\":\"1\",\"oldBizID\":\"FP00617915\"}]";
		 String rs="";
		 try {
			Invoice4EleasingFacadeFactory.getRemoteInstance().creatMakeInvoiceReq(dataParamStr, sdf.format(new Date()), false, "开发调试", "");
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			rs=e.getMessage();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			rs=e.getMessage();
		}
	}
	public static String readDateFromFile(File file,String code) {
    	logger.info(">>>>>文件读取开始---START <<<<<");
        //为了确保文件一定在之前是存在的，将字符串路径封装成File对象
        //访问服务器信息
       /* filePath = filePath.replace(":", "$");
        file = new File("/\\10.51.1.27\\"+filePath + fileName+ ".txt");*/
        //本地
//        filePath = filePath.replace(":", "$");
        SysContext.getSysContext().getClientIP();
//        file = new File("/\\10.51.1.27\\"+filePath + fileName+ ".txt");
        if(!file.exists()){
        	logger.error("[→→→要读取的文件：[ "+ file.getName() + "]不存在！←←←]");
            return null;
        }
        BufferedReader reader = null;
        String laststr = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, code);
            reader = new BufferedReader(inputStreamReader);
            String tempString = null;
            while ((tempString = reader.readLine()) != null){
                laststr += tempString;
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        logger.info("[→→→文件：" + file.getName()+ "读取成功！←←←]");
        logger.info(">>>>>文件读取结束---END <<<<<");
        return laststr;
    }
	public void traverseFolder(File folder, JSONArray arr) {
		if (index > 1000) {
			return;
		}
	    if (folder.isDirectory()) {
	        // 如果是文件夹，遍历其中的文件和子文件夹
	        File[] files = folder.listFiles();
	        if (files != null) {
	            for (File file : files) {
	                traverseFolder(file, arr); // 递归调用
	            }
	        }
	    } else {
	        // 如果是文件
	        readFileContent(folder, arr);
	    }
	}
	
	private  void readFileContent(File file, JSONArray jsonAll) {
		if (file.getName().contains("Res")) {
			return;
		}
		String biz = "DEV" + System.currentTimeMillis() + "_";
		// TODO Auto-generated method stub
		String jsonStr = readDateFromFile(file, "UTF-8");
		if (StringUtils.isEmpty(jsonStr) || jsonStr.contains("downloadUrl")) {
			return;
		}
		 List<JSONObject> json = JSONArray.parseArray(jsonStr, JSONObject.class);
//		JSONArray jsonAll = new JSONArray();
		JSONObject temp = null;
		 for (int j = 0; j < json.size(); j++) {
			 index++;
			 temp = json.get(j);
			 temp.put("bizID", biz + "_" + j);
			 temp.put("rowNum", index);
			 jsonAll.add(temp.clone());
		 }
//		 sb.append(jsonAll.toJSONString());
	}
    private String formatJsonStrByFastJson(String oldJsonStr, String type) {
    	if("rec".equals(type)){
    		JSONArray json = JSONArray.parseArray(oldJsonStr);
    		String formatJsonStr = JSON.toJSONString(json,SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue,SerializerFeature.WriteDateUseDateFormat);
    		return formatJsonStr;
    	}else {
    		JSONObject json = JSONObject.parseObject(oldJsonStr);
    		String formatJsonStr = JSON.toJSONString(json,SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue,SerializerFeature.WriteDateUseDateFormat);
    		return formatJsonStr;
    	}
	}
	/**
	 * 批量重复执行
	 */
	 @Override
	public void actionReRunMore_actionPerformed(ActionEvent e) throws Exception {
//		 
//		 if (true)
//		 {		
////			 JSONArray jsonAll = new JSONArray();
////			 String biz = "DEV" + System.currentTimeMillis() + "_";
////			 int index = 0;
////			 for (int i = 0; i < 7; i++) {
////				 String jsonStr = InvoiceIntefaceLogFactory.getRemoteInstance().readDateFromFileByJsonCashUtil("D:\\invoiceStress\\", i+ "@Rec", "UTF-8");
////				 List<JSONObject> json = JSONArray.parseArray(jsonStr, JSONObject.class);
////					
////					JSONObject temp = null;
////					String bizTemp = biz + i;
////						 for (int j = 0; j < json.size(); j++) {
////							 index++;
////							 temp = json.get(j);
////							 temp.put("bizID", bizTemp + "_" + j);
////							 temp.put("rowNum", index);
////							 jsonAll.add(temp.clone());
////						 }
////			 }
//			 JSONArray arr = new JSONArray();
//			 File folder = new File("D:\\request1");
//			 traverseFolder(folder, arr);
////			 D:\request1
//			 JsonCacheUtil.saveDataToFile("D:\\invoiceStress\\", "invoiceRequest" + System.currentTimeMillis(), arr.toJSONString(), "UTF-8");
//
////			 String respon = BizUpdateFacadeFactory.getRemoteInstance().stressTestOfInvoice(1, false);
////			 com.kingdee.bos.ctrl.kdf.fd2.gui.util.MsgBox.show(respon);
//			 return;
//		 }
		 
			//选择的单据元素
			checkSelected();
			LongTimeDialog  dialog = new LongTimeDialog(new Frame());
			dialog.setTitle("发票日志重新执行");
			((JLabel)dialog.getContentPane().getComponent(1)).setText("正在重复执行......");
			dialog.setLongTimeTask(new ILongTimeTask() {
				public Object exec() throws Exception {
					ArrayList<?> selectedIdValues = getSelectedIdValues();
					StringBuffer errorMsgSb = new StringBuffer();
					int sussessNum = 0;
					for (int i = 0; i < selectedIdValues.size(); i++) {
						//发票日志对象
						InvoiceIntefaceLogInfo invoiceIntefaceLogInfo = InvoiceIntefaceLogFactory.getRemoteInstance().getInvoiceIntefaceLogInfo("select logTitle, dataParam, bizSys.number where id = '"+selectedIdValues.get(i).toString()+"'");
						SourceSysInfo sourceSysInfo = invoiceIntefaceLogInfo.getBizSys();
						if (sourceSysInfo == null) {
							errorMsgSb.append(selectedIdValues.get(i).toString()).append("日志ID未获取到对应的业务来源系统信息\n");
							continue;
						}
						String bizSysNo = sourceSysInfo.getNumber();
						if(invoiceIntefaceLogInfo != null){
							String logTitle = invoiceIntefaceLogInfo.getLogTitle();
					    	if(!logTitle.contains("回传")){
					    		String errorMsg = "";
					    		try {
									//时间格式化
									SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
//									//请求参数
//									  //加载接口配置信息（编码唯一）
//						    		BizInterfaceConfigInfo bizInterfaceConfigInfo = BizInterfaceConfigFactory.getRemoteInstance().getBizInterfaceConfigInfo("where interfaceNumber = 'BIZ_INTER_KP'");
//						    		//判断EAS系统中接口是否已做配置
//						    		if (bizInterfaceConfigInfo != null) {
//						    			String[] dataParam = invoiceIntefaceLogInfo.getDataParam().split("&");
//						    			//文件路径动态处理
//						    			String dyncFolderReq = "";
//						    			if(dataParam[0] != null && !"".equals(dataParam[0])){
//						    				dyncFolderReq = dataParam[0]+	dataParam[1].substring(0, 8)+"\\";
//						    			}
//						    			String dataParamStr =InvoiceIntefaceLogFactory.getRemoteInstance().readDateFromFileByJsonCashUtil(dyncFolderReq, dataParam[1], bizInterfaceConfigInfo.getMassageCode().getValue());
//						    			//携带标记重新执行
//						    			Invoice4EleasingFacadeFactory.getRemoteInstance().creatMakeInvoiceReq(dataParamStr, sdf.format(new Date()), false, "EAS手动执行", "");
//						    		}
					    			//按照日志文本记录，实时获取
									String dataParamStr = BizUpdateUtils.file2String(invoiceIntefaceLogInfo.getDataParam());
					    			Invoice4EleasingFacadeFactory.getRemoteInstance().creatMakeInvoiceReq(dataParamStr, sdf.format(new Date()), false, "EAS手动执行", bizSysNo);
								} catch (Exception ex) {
									System.out.println("提交重复执行异常："+ex.getLocalizedMessage());
									logger.error("提交重复执行异常："+ex.getLocalizedMessage());
									errorMsg = errorMsg+ex.getLocalizedMessage();
									ex.printStackTrace();
								}
								if("".equals(errorMsg)){
									sussessNum++;
								}
					    	}
						}
					}
					errorMsgSb.append("所选单据中重复执行成功："+sussessNum+"条，并已成功生成新日志记录，失败："+(selectedIdValues.size()-sussessNum)+"条，如记录属于回传，不可直接重复执行，如需回传，请通过对应单据界面回传功能进行操作！\n");
					return errorMsgSb;
				}
				public void afterExec(Object obj) throws Exception {
					//反馈信息
					StringBuffer isSuccess = (StringBuffer) obj;
					MsgBox.showInfo(isSuccess.toString());
				}
			});
			dialog.show();
	}
	
	@Override
	protected void searchLog_actionPerformed(ActionEvent e) throws Exception {
		String  strfilterId=bizIdText.getText()==null?null:bizIdText.getText().trim().equals("")?null:bizIdText.getText().trim();
		Date    datfilterDate=this.bizDatePicker.getValue()==null?null:(Date)this.bizDatePicker.getValue();
		String  dateFilterStr=datfilterDate==null?null:new SimpleDateFormat("yyyy-MM-dd").format(datfilterDate);
		
		String bizSysNo = kdtBizSys.getValue() == null ? null : ((SourceSysInfo)kdtBizSys.getValue()).getNumber();
		if(strfilterId!=null){
			filterId=new FilterItemInfo("bizId","%"+strfilterId+"%",CompareType.LIKE);
		}else{
			filterId=null;	
		}
		if(dateFilterStr!=null){
			filterDate=new FilterItemInfo("startDate",dateFilterStr,CompareType.GREATER_EQUALS);
			filterDate2=new FilterItemInfo("startDate",dateFilterStr+" 23:59:59.999",CompareType.LESS_EQUALS);
		}
		else{
			filterDate=null;
			filterDate2=null;
		}
		
		if(StringUtils.isEmpty(bizSysNo)){
			this.filterBizSys = null;
		} else {
			this.filterBizSys = new FilterItemInfo("bizSys.number", bizSysNo, CompareType.EQUALS);
		}
		this.mainQuery = getEntityViewInfo(new EntityViewInfo());
		super.refresh(e);
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo objectValue = new com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo();
		return objectValue;
	}
	
}