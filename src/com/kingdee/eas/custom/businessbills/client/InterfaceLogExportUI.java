/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

import javax.swing.JFileChooser;

import org.apache.jackrabbit.uuid.UUID;
import org.apache.log4j.Logger;

import bsh.StringUtil;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ctrl.swing.KDCheckBox;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.*;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.jdbc.rowset.impl.SerialBlob;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class InterfaceLogExportUI extends AbstractInterfaceLogExportUI
{
    private static final Logger logger = CoreUIObject.getLogger(InterfaceLogExportUI.class);
    
    /**
     * output class constructor
     */
    public InterfaceLogExportUI() throws Exception
    {
        super();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }
    
    private int getRand(int num){
    	 Random random = new Random();
         int randomNumber = random.nextInt(num); // 生成一个0到100的随机数
         System.out.println(randomNumber);
         return randomNumber;
    }

    /**
     * output btnOK_mouseClicked method
     */
    protected void btnOK_mouseClicked(java.awt.event.MouseEvent e) throws Exception
    {
    	JFileChooser chooser = new JFileChooser();

    	chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);//设置只能选择目录
    	chooser.setDialogTitle("Select path to save");
    	chooser.showOpenDialog(null);
		String selectPath = chooser.getSelectedFile().getPath() ;	
		while(selectPath == null || selectPath.trim().equals("")){
			chooser.showOpenDialog(null);
		}
		System.out.println ( "你选择的目录是：" + selectPath );
		chooser.hide();
    	int invoice2 = this.invoice.getSelected();
    	int contractAmount = Integer.parseInt(this.txtContractAmount.getText());
    	int pageSize = Integer.parseInt(this.txtFileAmount.getText());
    	if (invoice2 == 32) {
    		TenantContractCollection tenantContractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select number where isLast = 1 and createTime > '2024-01-01'");
    		if (tenantContractCollection == null || tenantContractCollection.size() == 0) {
    			 com.kingdee.eas.rptclient.newrpt.util.MsgBox.showInfo("系统里无合同数据");
    			 return;
    		}
    		List<String> ctNumList = new ArrayList<String>();
    		for (int i = 0; i < tenantContractCollection.size(); i++) {
    			ctNumList.add(tenantContractCollection.get(i).getNumber());
    		}
    		String[] invoiceTypeArr = new String[]{"VATOI", "VATSI", "VATOEI", "DINVOCE", "DVATSI"};
    		String[] bizType = new String[]{"INV", "REC"};
    		//税务
    		double totalPage = Math.ceil(1.0 * contractAmount/pageSize);
    		String josnStr = "\t{\n" +
            "\t\t\"measureUnit\":\"期\",\n" +
            "\t\t\"amountPrincipal\":\"50000\",\n" +
            "\t\t\"customer\":\"【夏】开票任务生成时点验证\",\n" +
            "\t\t\"currency\":\"RMB\",\n" +
            "\t\t\"amount\":\"50000\",\n" +
            "\t\t\"costType\":\"RE\",\n" +
            "\t\t\"amountInterest\":\"0\",\n" +
            "\t\t\"quantity\":\"1\",\n" +
            "\t\t\"contractNumber\":\"XWL2024019304-01\",\n" +
            "\t\t\"taxNumber\":\"113101052B28632567\",\n" +
            "\t\t\"InvoiceDescripiton\":\"\",\n" +
            "\t\t\"invoiceType\":\"DVATSI\",\n" +
            "\t\t\"period\":\"1\",\n" +
            "\t\t\"bankNumber\":\"310106198010015074\",\n" +
            "\t\t\"produceName\":\"口腔数字印模仪\",\n" +
            "\t\t\"planid\":\"ff808081900b462501900b68197d01b6\",\n" +
            "\t\t\"bizID\":\"FP00787872\",\n" +
            "\t\t\"price\":\"50000\",\n" +
            "\t\t\"bankAmount\":\"世博大道分行\",\n" +
            "\t\t\"address\":\"开票地址\",\n" +
            "\t\t\"bizTypeNumber\":\"INV\",\n" +
            "\t\t\"company\":\"国药控股华北（天津）融资租赁有限公司\",\n" +
            "\t\t\"specification\":\"S1P-2\",\n" +
            "\t\t\"payType\":\"电汇\",\n" +
            "\t\t\"bizType\":\"DR\",\n" +
            "\t\t\"rowNum\":\"1\",\n" +
            "\t\t\"recOrgName\":\"【夏】开票任务生成时点验证\",\n" +
            "\t\t\"telNumber\":\"021-10000001\"\n" +
            "\t}";
    		JSONObject jsonTemp = JSONObject.parseObject(josnStr);
    		JSONObject json = null;
    		
    		BufferedWriter bw = new BufferedWriter(new FileWriter(selectPath + "/invoiceTest.csv"));	     
        	String csvHead = "eleasingcode,json";
            bw.write(csvHead);
            bw.newLine();
            for (int i = 0; i < contractAmount; i++) {
    			//几个报文
    			JSONArray jsonArr = new JSONArray();
    			for (int j = 0; j < pageSize; j++) {
    				json = (JSONObject) jsonTemp.clone();
    				json.put("contractNumber", ctNumList.get(getRand(ctNumList.size())));
    				json.put("invoiceType", invoiceTypeArr[getRand(invoiceTypeArr.length)]);
    				json.put("bizTypeNumber", bizType[getRand(bizType.length)]);
    				json.put("bizID", "DEV" + UUID.randomUUID().toString().substring(0, 8));
    				jsonArr.add(json);
    			}
    			System.out.println("第" + (i + 1) + "批报文长度：" + jsonArr.size());
    			bw.write("TRANSNO" + UUID.randomUUID().toString().substring(0, 8) + ",");
    			bw.append("\"").append(jsonArr.toJSONString().replace("\"", "\"\"")).append("\",");
				bw.newLine();
				
			}
	        bw.close();
	        System.out.println("导出成功" + "D://interfaceTestData/interFaceTest.csv");
    	} else {
    		try {
    			EntityViewInfo envi = new EntityViewInfo();
    			int count = InterfaceLogFactory.getRemoteInstance().getCount(envi);
    			//导出数据关键字段后面拼接的值  只是为了不重复
    			String tip = "-" + UUID.randomUUID().toString().trim().replaceAll("-","").substring(24) + "-interface";
    	    	String contractNumSe = this.txtContractNumber.getText();
    		       //合同编码集合
    	        HashSet<String> contractSet = new HashSet<String>();
    	        //查合同编码
    	    	if(contractNumSe == null || contractNumSe.trim().equals("")){
    				String SQL1 = "SELECT top "+ contractAmount +" FDescription FROM CT_BUS_InterfaceLog WHERE CFBizTypeEnum = 'contractBase' order by FBizDate,FNumber Desc";
    				IRowSet irs = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(SQL1, null);
    				System.out.println("irs.size()------------------" + irs.size());
//    		        for(int i = 0; i < descriptionCol.size(); i++){
    	        	for(int i = 0; i < irs.size(); i++){
    	        		irs.next();
    	        		String contractNum = irs.getString("FDescription");
    		        	if(contractNum != null && contractNum.trim() != ""){
    		        		String[] description = contractNum.split(" ");
    		        		if(description.length > 1){
    		        			contractNum = "% " + description[1];
    		        			contractSet.add(contractNum);			        			
    		        		}else{
    		        			continue;
    		        		}
    		        	}
    		        }
    	    	}else{
    	    		contractSet.add( "% " + contractNumSe);
    	    	}
    	        
//    	        InterfaceLogCollection descriptionCol = InterfaceLogFactory.getRemoteInstance().getInterfaceLogCollection("select distinct description where bizTypeEnum = 'contractBase'");


            	Object[] contractArray = contractSet.toArray();
            	count = contractArray.length;
            	System.out.println("contractArray.length------------------" + count);
    	        double totalPage = Math.ceil(1.0*count/pageSize);
    	        for(int csvIdx = 0; csvIdx < totalPage; csvIdx++){
    	        	//写出为csv文件
//    	        	BufferedWriter bw = new BufferedWriter(new FileWriter("D://interfaceTestData/interFaceTest"+ (csvIdx+1) +".csv"));	        	
    	        	BufferedWriter bw = new BufferedWriter(new FileWriter(selectPath + "/interFaceTest" + (csvIdx+1) +".csv"));	     
    	        	String csvHead = "method,json,eleasingcode";
                    bw.write(csvHead);
                    bw.newLine();
    	        	
    		        //根据合同编码  按 业务日期  查日志  写入csv文件
    		        for(int curPage = 0; curPage < pageSize && (csvIdx * pageSize + curPage) < contractArray.length; curPage++){
//    					String SQL = "SELECT FJsonFile, CFBizTypeEnum, CFEleasingCode FROM CT_BUS_InterfaceLog order by FBizDate,FNumber Desc";
//    					IRowSet rs = InterfaceLogFactory.getRemoteInstance().getPageInterceLog(SQL, pageSize, curPage);
    					String SQL = "SELECT FJsonFile, CFBizTypeEnum, CFEleasingCode FROM CT_BUS_InterfaceLog where FDescription like '" + contractArray[csvIdx * pageSize + curPage].toString() + "' order by FBizDate,FNumber Desc";
    					IRowSet rs = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(SQL, null);
    					for(int i = 0; i < rs.size(); i++){
    						rs.next();
    						
    						String eleasingCode = rs.getString("CFEleasingCode");
    						String method = rs.getString("CFBizTypeEnum");
    						SerialBlob jsonBlob = (SerialBlob)rs.getObject("FJsonFile");
    						byte[] jsonFile = jsonBlob.getBytes(1, Integer.MAX_VALUE);
    						String jsonString = null;
    						//处理调用的json数据
    						if("interestRateChange".equals(method)){
    							String str = new String(jsonFile, "GBK");
    							JSONArray jsonArray = JSON.parseArray(str);
    							for(int k = 0; k < jsonArray.size(); k++){
    								JSONObject json = (JSONObject)jsonArray.get(k);
    								String flowUnid = json.getString("flowUnid");
    								if(flowUnid != null){
    									flowUnid = flowUnid + tip;
    									json.put("flowUnid", flowUnid);
    								}
    								String contractId = json.getString("contractId");
    								if(contractId != null){
    									contractId = contractId + tip;
    									json.put("contractId", contractId);
    								}
    								jsonArray.set(k, json);
    							}
    							jsonString = jsonArray.toJSONString();
    						}else{
    							JSONObject json = file2Json(jsonFile);
    							eleasingCode = eleasingCode + tip;
    							if(json != null){
    								JSONArray json1 = json.getJSONArray("details");
    								if(json1 != null && json1.size() > 0){
    									for(int j = 0; j < json1.size(); j++){
    										JSONObject detialsJson = (JSONObject)json1.get(j);
    										detialsJson = processJson(detialsJson,tip);
    										json1.set(j, detialsJson);
    									}
    									json.put("details", json1);
    									jsonString = json.toJSONString();
    										
    								}else{
    									jsonString = processJson(json,tip).toJSONString();
    								}
    							}
    						}
    						
    						bw.write(method + ",");
    						bw.append("\"").append(jsonString.replace("\"", "\"\"")).append("\",");
    						bw.write(eleasingCode + ",");
    						bw.newLine();
    					}	
    					
    				}

    		        
    		        bw.close();
    		        System.out.println("导出成功" + "D://interfaceTestData/interFaceTest"+ csvIdx +".csv");
    	        }
            	
    		} catch (BOSException e1) {
    			// TODO Auto-generated catch block
    			e1.printStackTrace();
    		} catch (FileNotFoundException e2) {
    			// TODO Auto-generated catch block
    			e2.printStackTrace();
    		} catch (IOException e3) {
    			// TODO Auto-generated catch block
    			e3.printStackTrace();
    		} catch (SQLException e5) {
    			// TODO Auto-generated catch block
    			e5.printStackTrace();
    		} catch (EASBizException e6) {
    			// TODO Auto-generated catch block
    			e6.printStackTrace();
    		}
    	}
    	
    	 com.kingdee.eas.rptclient.newrpt.util.MsgBox.showInfo("导出成功");
		
		
//    	this.uiWindow.close();
        super.btnOK_mouseClicked(e);
    }
    
    protected JSONObject file2Json(byte[] file){
   	 String str =null;
   	 try{
   	 str=new String(file, "GBK");
   	 }catch(Exception e){}
   	 JSONObject jsonObj = JSON.parseObject(str);
   	 return jsonObj;
   }
    
	protected JSONObject processJson(JSONObject json,String tip){
		HashMap<String,Object> map = new HashMap<String,Object>();
		//处理json
		String contractId = json.getString("contractId");
		if(contractId != null){
			contractId = contractId + tip;
			map.put("contractId", contractId);
		}
		String contractNumber = json.getString("contractNumber");
		if(contractNumber != null){
			contractNumber = contractNumber + tip;
			map.put("contractNumber", contractNumber);
		}
		String revId = json.getString("revId");
		if(revId != null){
			revId = revId + tip;
			map.put("revId", revId);
		}
		String payId = json.getString("payId");
		if(payId != null){
			payId = payId + tip;	
			map.put("payId", payId);
		}
		String bankCash = json.getString("bankCash");
		if(bankCash != null){
			bankCash = bankCash + tip;	
			map.put("bankCash", bankCash);
		}
		json.putAll(map);
		return json;
	}
    
    /**
     * output btnCancel_mouseClicked method
     */
    protected void btnCancel_mouseClicked(java.awt.event.MouseEvent e) throws Exception
    {
    	this.uiWindow.close();
        super.btnCancel_mouseClicked(e);
    }

}