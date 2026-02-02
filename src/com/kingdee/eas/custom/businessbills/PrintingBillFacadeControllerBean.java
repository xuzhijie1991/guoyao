package com.kingdee.eas.custom.businessbills;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.DefaultNoteDataProvider;
import com.kingdee.bos.ctrl.report.forapp.kdnote.webserver.GuoYaoContextProvider;
import com.kingdee.bos.ctrl.report.forapp.kdnote.webserver.GuoYaoPrintingDataProvider;
import com.kingdee.bos.ctrl.report.forapp.kdnote.webserver.KDNoteWebServerHelper;
import com.kingdee.bos.ctrl.report.forapp.kdnote.webserver.ReceiptPrinterUtil;
import com.kingdee.bos.ctrl.reportone.r1.print.data.AbstractPrintDataProvider;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.MD5Util;
import com.kingdee.eas.base.param.IParamControl;
import com.kingdee.eas.base.param.ParamControlFactory;
import com.kingdee.eas.base.param.util.ParamManager;
import com.kingdee.eas.base.permission.IUser;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.assistant.util.CommonPrintIntegrationDataProvider;
import com.kingdee.eas.basedata.assistant.util.PrintIntegrationManager;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.SysContextConstant;
import com.kingdee.eas.custom.moe.util.KHK.LTimer;
import com.kingdee.eas.custom.util.Ftp;
import com.kingdee.eas.custom.util.FtpUtil2;
import com.kingdee.eas.custom.util.GYNoteHelper;
import com.kingdee.eas.custom.util.KmConfig;
import com.kingdee.eas.fi.arap.util.MultiDataSourceDataProviderProxy;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IObjectBase;
import com.kingdee.eas.tm.im.util.ResInvoice4EleasingInterfaceUtil;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;
public class PrintingBillFacadeControllerBean extends AbstractPrintingBillFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.businessbills.PrintingBillFacadeControllerBean");
    
	@Override
	protected void _autoPrint(Context ctx) throws BOSException {
		// TODO Auto-generated method stub
		//will not work when length exceeds 30
		String[] ras=new String[]{};

		ras=_printByIdArray(ctx,null);

	}

	@Override
	protected String[] _printByIdArray(Context ctx, String[] paRecPrtIdArray)
			throws BOSException {
		ctx=cChangeUserOfContext(ctx);
		String[] vas_RecPrtIds=null;
		if (paRecPrtIdArray==null)
			vas_RecPrtIds=asGetReceiptIds(ctx);
		else
			vas_RecPrtIds=paRecPrtIdArray.clone();
		
		if (vas_RecPrtIds==null||vas_RecPrtIds.length==0)
		{
			System.out.println(" no new receipt to print");
			//return new String[]{};
		}
		int vnLen=vas_RecPrtIds.length;
		String[] rasResult=new String[vas_RecPrtIds.length];
		String vsTDFileName="/bim/custom/businessbills/ReceiptPrintingBill";
		//asPrintRceipt(ctx,idList);
		ltimer=new LTimer();
		StringBuilder rsb_failDetail=new StringBuilder();
		StringBuilder rsb_successList=new StringBuilder();
		int vnSuccessCnt=0;
		int vnFailCnt=0;
		rsb_successList.append("成功打印的收据：\r\n");
		rsb_failDetail.append("失败的收据错误明细：\r\n");
		for (int wn=0;wn<vnLen;wn++)
		{
			Object wobjInList=vas_RecPrtIds[wn];
			if (wobjInList==null)
				rasResult[wn]="object null";
			else
			{
				String wsReceiptId=(String)wobjInList;
				String wrsPrintMsg="";
				try{
					wrsPrintMsg=sPrintOneReceipt(ctx,wsReceiptId);
				}catch (Exception e)
				{
					wrsPrintMsg=" error while priting ReceiptBill with error:"+e.getMessage();
				}
				String wsBillKeyInfos=sCustomMapSSToString(mmss_InfoOfBillKeyFields);
				if ("".equals(wrsPrintMsg))
				{
					rsb_successList.append(wsBillKeyInfos).append("\r\n");
					rasResult[wn]="";
					vnSuccessCnt++;
				}
				else
				{
					String wfs_ifNoBill=mmss_InfoOfBillKeyFields.size()==0?" 尚未关联收据，故无收据信息":wsBillKeyInfos;
					rasResult[wn]=wfs_ifNoBill+" "+wrsPrintMsg.toString();
					rsb_failDetail.append(" 错误信息 ").append(rasResult[wn]).append("\r\n");	
					vnFailCnt++;
				}
			}
		}
		com.kingdee.eas.base.permission.UserInfo currentUserInfo=(com.kingdee.eas.base.permission.UserInfo) ctx.get(SysContextConstant.USERINFO);
		String vsInitiator=currentUserInfo.getName();
		String vsSummary="总打印"+(vnFailCnt+vnSuccessCnt)+"条收据，成功"+vnSuccessCnt+"条，失败"+vnFailCnt+"条\r\n";
		StringBuilder rsbContent=new StringBuilder();
		//ltimer.msPrintTimeUsage(1000);
		//com.kingdee.eas.base.permission.UserInfo currentUserInfo=(com.kingdee.eas.base.permission.UserInfo) ctx.get(SysContextConstant.USERINFO);
		//String sUserId=currentUserInfo.getId().toString();
		String lsInList=ResInvoice4EleasingInterfaceUtil.sGetPropWithDefault("environment.properties","sendReceiptPrintResultToUsers","'user','zhanglingyu'");
		List<String> vlsUserIds=lsGetUserNameAsInListKISS(ctx,lsInList);
		String vsUserIdAsParam=sSpecToString(vlsUserIds);
		sendMessage(ctx,vsInitiator+ "发起的 收据打印单定时任务结果"+vsSummary,"后台收据定时打印任务汇报",rsb_failDetail.toString()+rsb_successList.toString(),vsUserIdAsParam);
		//return rasPrintResult;
		return rasResult;
	}

	@Override
	protected String[] _printByIdList(Context ctx, java.util.List idList)
			throws BOSException {
		//cannot receive any parameters since 2020-10-25 so abandonered by Kevin Xu 
		// TODO Auto-generated method stub
		return new String[]{""};
	}
	


	private String sCustomMapSSToString(Map<String,String> pmss_billKeyFields)
	{
		// =号改成 ：号   然后 顺序按 公司名称  合同号 期数 发票号码
		StringBuilder rsb=new StringBuilder();
		for (int wn=0;wn<4;wn++)
		{
			String wsKV=sCustomItemOfMapSS(pmss_billKeyFields,ra5sInfoKeys[wn],"：","   ");
			rsb.append(wsKV);
		}		
		return rsb.toString();
	}
	private String sCustomItemOfMapSS(Map<String,String> pmss_billKeyFields,String psOrderedKey,String psKVSplitor,String psTail)
	{
		String vesss_kv = pmss_billKeyFields.get(psOrderedKey);
		if (vesss_kv==null)
			return "";
		return psOrderedKey+psKVSplitor+vesss_kv+psTail;
	}
	private String[] asGetReceiptIds(Context ctx)
	{
		String vsQueryCriteria="select id where receiptType=1 and isPrint=0 ";
		CoreBaseCollection rcol_printingBill = null;
		boolean vbFail=false;
		try {
			if (ctx!=null)
				rcol_printingBill = ReceiptPrintingBillFactory.getLocalInstance(ctx).getCollection(vsQueryCriteria);
			else
				rcol_printingBill = ReceiptPrintingBillFactory.getRemoteInstance().getCollection(vsQueryCriteria);
			if (rcol_printingBill==null)
				vbFail=true;
		} catch (BOSException e) {
			vbFail=true;
		}
		finally {
			if (vbFail==false)
			{
				int vnSize=rcol_printingBill.size();
				int vnMaxSizeOfCustomParamftpPort=10;
				//	vnMaxSizeOfCustomParamftpPort=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(""), "PrintingCount")!=null?Integer.parseInt(ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(""), "PrintingCount")):10;
				//服务器端取不到
				if (vnSize>vnMaxSizeOfCustomParamftpPort&&false)
					vnSize=vnMaxSizeOfCustomParamftpPort;
				//int vnPropBatchSize=ResInvoice4EleasingInterfaceUtil.nGetPropWithDefault("environment.properties","nMaxBatchSizePerRoutineReceiptPrint",vnSize);
				String[] ras_ids=new String[vnSize];
				for (int vn=0;vn<vnSize;vn++)
					ras_ids[vn]=rcol_printingBill.get(vn).getId().toString();
				return ras_ids;
			}
			return new String[]{};
		}	
	}


	
	private final String[] ra5sInfoKeys=new String[]{"公司","合同编号","期次","收据编号","companyID"};
	public String sPrintingBillKeyFields(Context ctx,ReceiptPrintingBillInfo pRecPrtBillInfo )
	{
		//合同编码 +期数
		String vsReceiptPrintingBillNum=""+pRecPrtBillInfo.getPeriodNumber();
		mmss_InfoOfBillKeyFields.put(ra5sInfoKeys[2], vsReceiptPrintingBillNum);
		String tsContractNumber="";
		TenantContractInfo viContractInfo = pRecPrtBillInfo.getContractNumber();
		if (viContractInfo!=null)
			tsContractNumber=sQueryAFieldOfSQL(ctx,"select fNumber from CT_BUS_TenantContract where fid='"+viContractInfo.getId().toString()+"'","fNumber");
		mmss_InfoOfBillKeyFields.put(ra5sInfoKeys[1], tsContractNumber);
		String vsRecPrtBillInfoId=pRecPrtBillInfo.getId().toString();
		String tsCompanyId=sQueryAFieldOfSQL(ctx,"select FCompanyIDID from T_BUS_ReceiptPrintingBill where fid='"+vsRecPrtBillInfoId+"'","FCompanyIDID");
		if (tsCompanyId==null||tsCompanyId.length()==0)
			return " 找不到公司编码: "+ vsRecPrtBillInfoId+" num: "+pRecPrtBillInfo.getNumber()+" ";
		//TenantContractInfo contractNumberInfo = pRecPrtBillInfo.getContractNumber(); doesnot contain		
		//vsReceiptPrintingBillContract=contractNumberInfo.getNumber();
		String vsCompanyName=sQueryAFieldOfSQL(ctx,"select fname_l2 from t_org_company where fid='"+tsCompanyId+"'","fname_l2");		
		mmss_InfoOfBillKeyFields.put(ra5sInfoKeys[0],vsCompanyName);
		mmss_InfoOfBillKeyFields.put(ra5sInfoKeys[4], tsCompanyId);
		mmss_InfoOfBillKeyFields.put(ra5sInfoKeys[3], pRecPrtBillInfo.getNumber());	
		return "";
	}
	LTimer ltimer=null;
	Map<String,String> mmss_InfoOfBillKeyFields=new HashMap<String,String>();
	//String msInfoOfBillKeyFields="";
	public String sPrintOneReceipt(Context ctx,String psRecPrintBillID)
	{
		mmss_InfoOfBillKeyFields.clear();
		//{save=7717, export pdf again=12801,  upload pd=5648, export pdf =8845}
		SimpleDateFormat sdf_date = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf_dateTime = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		Date vdDateToday = new Date();
		String vsymd=sdf_date.format(vdDateToday);
		String vsymdhms_forlog=sdf_dateTime.format(vdDateToday);
		
	    
		System.out.println(" printing receipt PDF of "+psRecPrintBillID +" at "+vsymdhms_forlog);
		KDNoteWebServerHelper serverHelper = new KDNoteWebServerHelper();
		if (ctx!=null)
			serverHelper.setBosContext(ctx);
		serverHelper.setContextProvider(new GuoYaoContextProvider(ctx));
		
		File file = null;
	    OutputStream outputStream = null;
	    OutputStream outputStream2=null;
	    String errMsg="";
	    
	    String tdPath = "/bim/custom/businessbills/ReceiptPrintingBill";
	    String printCust="ReceiptBillPrintCustA5.r1-print";//客户联模板
		String printAgain="ReceiptBillPrintCustA5Again.r1-print";//记账联模板
		
		String[] vasTemplate=new String[]{printCust,printAgain};
		IMetaDataPK TDqueryPK = new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ReceiptPrintingBillQuery");
	    String vsErrPhrase="",vsErrParam="";//报错时保存当前步骤和参数
	 
	    
	    List<String> idListForPrintSingle=new ArrayList<String>();
	    idListForPrintSingle.add(psRecPrintBillID);
		GYNoteHelper appHlp = new GYNoteHelper();
		AbstractPrintDataProvider Pdata = new DefaultNoteDataProvider(idListForPrintSingle,TDqueryPK);
		CommonPrintIntegrationDataProvider printQueryData=new CommonPrintIntegrationDataProvider(new ReceiptPrintingBillInfo().getBOSType().toString(),PrintIntegrationManager.getPrintQueryPK());
		PrintIntegrationManager.initPrint(appHlp, new ReceiptPrintingBillInfo().getBOSType(), idListForPrintSingle, tdPath,"com.kingdee.eas.scm.common.SCMResource", true);
		MultiDataSourceDataProviderProxy data = new MultiDataSourceDataProviderProxy();
		data.put("PrintQuery", printQueryData);
		data.putAbstractPrint("MainQuery", Pdata);		
		Set<String> idSet = new HashSet<String>();
		String id = psRecPrintBillID;
		if (!StringUtils.isEmpty(id)) {
			idSet.add(id);
		}
		GuoYaoPrintingDataProvider data1 = new GuoYaoPrintingDataProvider(idSet);
		//ctx
		data1.init_setContext(ctx);
		//
		//generate String of yyyy-MM-dd
		data1.setMetaDataPK(TDqueryPK);		
		
		String vtdGenLocalFilePath=ResInvoice4EleasingInterfaceUtil.sGetPropWithDefault("environment.properties","localDirForReceiptPrinting","d:/genpdf/printReceipt");
		vtdGenLocalFilePath=vtdGenLocalFilePath+"/"+vsymd+"/";
	    
		//no more necessary to create directory md5 at local folder  
	    File vfPrepareDir=new File(vtdGenLocalFilePath+"/md5");
	    if (vfPrepareDir.isDirectory()==false)
	    	vfPrepareDir.mkdirs();//create directory
	    
	    //ftp config
    	KmConfig kmc=new KmConfig();
    	String vsFTPTest=ResInvoice4EleasingInterfaceUtil.sGetPropWithDefault("environment.properties","URLOfUploadPrintedReceiptTest","10.51.3.153");
    	String vsFTPProd=ResInvoice4EleasingInterfaceUtil.sGetPropWithDefault("environment.properties","URLOfUploadPrintedReceiptProd","10.51.1.161");
//    	String vsFTPHost=ResInvoice4EleasingInterfaceUtil.bRefreshTestMode()?vsFTPTest:vsFTPProd;
    	
    	

    	//ctx
    	CtrlUnitInfo viCtrlUnitInfo=ContextUtil.getCurrentCtrlUnit(ctx);
    	String vsOrgUnitNum="DefaultOrgUnit";
    	if (viCtrlUnitInfo!=null)
    		vsOrgUnitNum=viCtrlUnitInfo.getNumber();
    	InputStream is=null;
    	String vsDownUrl="";
		try {
        	//服务器端根据套打模板路径和数据生成pdf文件
			vsErrPhrase="get Instance of ReceiptPrintingFactory";
			IReceiptPrintingBill vRPInstance =ctx!=null?ReceiptPrintingBillFactory.getLocalInstance(ctx):ReceiptPrintingBillFactory.getRemoteInstance();
			ReceiptPrinterUtil.updataNumberAndBizDate(ctx,vRPInstance, id, vdDateToday);
			String[] va3sUploadURL=new String[]{"","",""};			
			ReceiptPrintingBillInfo wRecPrtBillInfo=sQueryReceiptPrintingBill(ctx,psRecPrintBillID);
			String sgetKeyFieldsInfo=sPrintingBillKeyFields(ctx,wRecPrtBillInfo);
			if (sgetKeyFieldsInfo.length()>0)
				return sgetKeyFieldsInfo;
			
			String vsCompanyId=(String)mmss_InfoOfBillKeyFields.get(ra5sInfoKeys[4]);
			if (vsCompanyId==null||"".equals(vsCompanyId))
				return "单据的公司编码无法正确找到";
			
	    	String ftpHost="10.51.1.161";//  3.153 for test, 1.161 for prod
	    	int ftpPort=21;
	    	String ftpUser="ftp_user";//ftp_usr for test, ftp-user for prod
	    	String ftpPassword="1qaz@WSXZAQ!";
	    	String ftpPath="/";
	    	if (ResInvoice4EleasingInterfaceUtil.bRefreshTestMode())
	    	{
		    	ftpHost="10.51.3.153";//  3.153 for test, 1.161 for prod
		    	ftpPort=21;
		    	ftpUser="ftp_usr";//ftp_usr for test, ftp-user for prod
		    	ftpPassword="1qaz@WSXZAQ!";
		    	ftpPath="/";
	    	}
	    	
	    	//below copied from ReceiptPrintingBillListUI

	    	ftpHost = ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpHost")!=null?ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpHost"):ftpHost;
	    	ftpPort = ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpPort")!=null? Integer.valueOf(ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpPort")):ftpPort;
	    	ftpUser = ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpUser")!=null?ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpUser"):ftpUser;
	    	ftpPassword = ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpPassword")!=null?ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpPassword"):ftpPassword;
	    	ftpPath = ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpPath")!=null?ParamManager.getParamValue(ctx, new ObjectUuidPK(vsCompanyId), "ftpPath"):ftpPassword;
	    	
	    	kmc.setFtpHost(ftpHost);
	    	kmc.setFtpPort(ftpPort);
	    	kmc.setFtpUser(ftpUser);
	    	kmc.setFtpPassword(ftpPassword);
	    	kmc.setFtpPath(ftpPath);
			
			String tsCompanyId=mmss_InfoOfBillKeyFields.get("companyID");
			mmss_InfoOfBillKeyFields.remove("companyID");
			if (tsCompanyId==null||"".equals(tsCompanyId))
				return "所属组织编码未能准确保存缓存";
			vsErrPhrase=" getting template";
			IParamControl iPramControlInstance = ctx!=null?ParamControlFactory.getLocalInstance(ctx):ParamControlFactory.getRemoteInstance();
			String sGotParamValue = iPramControlInstance.getParamValue(new ObjectUuidPK(tsCompanyId), "printCustNumber");
			if (sGotParamValue!=null)
				vasTemplate[0]=sGotParamValue;
			String sGotParamValue_again = iPramControlInstance.getParamValue(new ObjectUuidPK(tsCompanyId), "printAgainNumber");
			if (sGotParamValue_again!=null)
				vasTemplate[1]=sGotParamValue_again;

			String vsReceiptPrintingBillNum=wRecPrtBillInfo.getNumber();
			if ("".equals(vsReceiptPrintingBillNum))
				return "合同编码为空，很可能是已经打印过了";
			//if (wRecPrtBillInfo.isIsPrint())
				//return "is printed";
			mmss_InfoOfBillKeyFields.put("BillNum", vsReceiptPrintingBillNum);
			
			//收据号、合同号、公司
    		for (int wnTemplateLooper=0;wnTemplateLooper<2;wnTemplateLooper++)
    		{
    			String tdTemplateName=vasTemplate[wnTemplateLooper];
    			//vasTemplate[wnTemplateLooper]=URLEncoder.encode(vasTemplate[wnTemplateLooper]);
    			String templatePath = tdPath +"/" + tdTemplateName;
    			vsErrPhrase="link File";
    			vsErrParam=tdTemplateName;
    			String vsTemplateName=tdTemplateName.replace(".r1-print", "");
    			vsErrPhrase="cast MD5";
    			String vsMD5Seed=vsTemplateName+"_"+vsOrgUnitNum+"_"+vsReceiptPrintingBillNum;
    			String vsFileNameMd5 = MD5Util.getMD5String(vsMD5Seed);
    			vsErrPhrase="Write PDF";
    			String vsFileName=vsReceiptPrintingBillNum+"_"+vsTemplateName+"_"+vsOrgUnitNum+"_"+vsFileNameMd5;
    			
    			//urlencoder will cause extra %25 and disturb the work
    			vsErrParam=vtdGenLocalFilePath+vsFileName+ ".pdf";
    			
    			file = new File(vtdGenLocalFilePath+vsFileName+ ".pdf") ;//File.createTempFile(vtdGenLocalFilePath+tdTemplateName, ".pdf");
    			outputStream = new FileOutputStream(file);
    			vsErrParam=templatePath;
    			ltimer.rec("export pdf ");
    			serverHelper.exportPDF(templatePath, data1, outputStream);
    			outputStream.close();
    			boolean vbCopyMD5=false;
    			if (vbCopyMD5)
    			{
    				//vsErrPhrase="copy file to  MD5 folder";
        			//vsErrParam=vtdGenLocalFilePath+" "+vsFileNameMd5;
        			//File file2 = new File(vtdGenLocalFilePath+"md5/"+vsReceiptPrintingBillNum+"_"+vsFileNameMd5+ ".pdf") ;//File.createTempFile(vtdGenLocalFilePath+tdTemplateName, ".pdf");    			
    				//ltimer.rec("copy pdf");
    				//shaded.com.google.common.io.Files.copy(file, file2);
    				//copyFileUsingStream(file,file2);
        			//https://www.digitalocean.com/community/tutorials/java-copy-file
        			//Time taken by Stream Copy =            044582575000
        			//Time taken by Channel Copy =           104138195000
        			//Time taken by Apache Commons IO Copy = 108396714000
        			//Time taken by Java7 Files Copy =       089061578000	
    			}
    			vsFileName=vsReceiptPrintingBillNum+"_"+vsOrgUnitNum+"_"+vsFileNameMd5;//template name may containing quanjiao characters and cause error
    			vsErrParam=templatePath;
    			
    			vsErrPhrase="upload file";
    			//vsErrParam=vtdGenLocalFilePath+"md5/"+vsReceiptPrintingBillNum+"_"+vsFileNameMd5+ ".pdf";
    			if (wnTemplateLooper==0)
					va3sUploadURL[2]="/"+vsymd+"/"+vsFileName+ ".pdf";
    			
    			//vsErrParam=va3sUploadURL[wnTemplateLooper];
    			ltimer.rec("upload pdf");
									
				//is=new FileInputStream(pdfile);
				//va3sUploadURL[wnTemplateLooper]="/"+vsymd+"/"+va3sUploadURL[wnTemplateLooper];
				Ftp ftpInstance=new Ftp(kmc.getFtpHost(), kmc.getFtpUser(), kmc.getFtpPassword(), vsymd);
				ftpInstance.setPort(kmc.getFtpPort());
				FtpUtil2 ftpUtil=new FtpUtil2();
				
				String vsUploadFile=ftpUtil.sUploadFileToDir(ftpInstance,vsymd,file,vsFileName+".pdf");//to avoid %25
				if (vsUploadFile.length()>0)
					return "fail at uploading for "+vsUploadFile;
				ftpUtil.closeFtp();
				//upload file		
				
				va3sUploadURL[wnTemplateLooper]="http://"+ftpHost+"/"+vsymd+"/"+vsFileName+ ".pdf";//下载路径fileNameNew
				if ("".equals(va3sUploadURL[wnTemplateLooper]))
					return "fail to upload file "+vsFileNameMd5+" at path "+kmc.getFtpPath();
				vsErrPhrase="";
				
			}//for
			
    		vsErrPhrase="UpdateURLIafterPrint";
    		vsErrParam=wRecPrtBillInfo.getId().toString()+" "+va3sUploadURL.toString();
    		if (errMsg.length()==0)
    			vsErrPhrase = sUpdate3URLIAfterPrint(ctx,wRecPrtBillInfo,va3sUploadURL);
    		//shall be restored before deploy
    		//vsErrParam="";
    		ltimer.msPrintTimeUsage(700);
		}  catch (Exception e) {
			errMsg+= "处理PDF文件异常。 "+vsErrPhrase+" "+e.getMessage();
		}finally
		{
			try {
				if (is!=null)
					is.close();
			} catch (IOException e) {
			};
			//return errMsg+" "+vsErrPhrase+" "+vsErrParam;
		}
		if (errMsg.length()==0)
			return "";
		return errMsg+" "+vsErrPhrase+" "+vsErrParam;
    }
	
	
	
	private String sUpdate3URLIAfterPrint(Context ctx,ReceiptPrintingBillInfo pRecPrtBillInfo,String[] pa2sURL)
	{
		try {
			//setAccViewUrl
			//0 客户联 1 记账联
			ltimer.rec("save");
			pRecPrtBillInfo.setCosViewUrl(pa2sURL[0]);
			pRecPrtBillInfo.setAccViewUrl(pa2sURL[1]);
			pRecPrtBillInfo.setDownUrl(pa2sURL[2]);
			boolean vbPrinted=pRecPrtBillInfo.isIsPrint();
			pRecPrtBillInfo.setIsPrint(true);
			int vnPrintedTimes=pRecPrtBillInfo.getPrintNumber();
			vnPrintedTimes++;
			pRecPrtBillInfo.setPrintNumber(vnPrintedTimes);			
			IReceiptPrintingBill virpInstance=ctx!=null?ReceiptPrintingBillFactory.getLocalInstance(ctx):ReceiptPrintingBillFactory.getRemoteInstance();
			virpInstance.save(pRecPrtBillInfo);
			ltimer.rec("afterPrint");
			if (vbPrinted!=true)
				virpInstance.afterPrint(pRecPrtBillInfo);
			ltimer.rec("fin");
			//InvoiceIntefaceLog会留下一笔，如果最后成功，发票接口日志的流程ID、eleasing交易码、合同编号都会有值，否则失败
		} catch (Exception e) {
			return "error at afterPrint of ReceiptPrintingBill :" +e.getMessage();
		}
		return "";
	}
	private String sQueryAFieldOfSQL(Context ctx,String psQuerySQL,String psFieldKey)
	{
		//cannot find companyID from Entity
		String vsSQL=psQuerySQL;
		IRowSet rowSet;
		try {
			rowSet = com.kingdee.eas.util.app.DbUtil.executeQuery(ctx, vsSQL);
			while(rowSet.next()) {
				String rsFoundFCompanyID=rowSet.getString(psFieldKey);
				if (rsFoundFCompanyID==null)
					return "";
				return rsFoundFCompanyID;
			}
		} catch (Exception e) {
			System.out.println(" error at querying "+vsSQL);
		}
		
		return "";
	}
	private ReceiptPrintingBillInfo sQueryReceiptPrintingBill(Context ctx,String psReceiptFid)
	{
		IObjectPK pk = new ObjectUuidPK(psReceiptFid);//获取id
		String soql="select * where id='"+  psReceiptFid+"'";
		//在ControllerBean 中使用-LocalInstance 
		try {
			
			//CoreBaseCollection collection = ReceiptPrintingBillFactory.getLocalInstance(ctx).getCollection(soql);
			Object voReceiptPrintInfo;
			try {
				IReceiptPrintingBill instance = ctx!=null?ReceiptPrintingBillFactory.getLocalInstance(ctx):ReceiptPrintingBillFactory.getRemoteInstance();
				voReceiptPrintInfo = instance.getReceiptPrintingBillInfo(pk);
				if (voReceiptPrintInfo instanceof ReceiptPrintingBillInfo)
					return ((ReceiptPrintingBillInfo) voReceiptPrintInfo);
			} catch (EASBizException e) {
				System.out.println(" error at querying ReceiptPrintingBill with "+pk.toString());
			}


		} catch (BOSException e) {
			String ese_error="error at receipt printing bill: "+soql+" "+e.getMessage();
			System.out.println(ese_error);
		}//获取值对象
		return null;
	}
	
	
    public static void copyFileUsingStream(File source, File dest) throws IOException {
        InputStream is = null;
        OutputStream os = null;
        try {
            is = new FileInputStream(source);
            os = new FileOutputStream(dest);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
        } finally {
            is.close();
            os.close();
        }
    }
	public static void sendMessage(Context ctx,String title,String senderName,String body,String id)
	{
		com.kingdee.bos.service.message.agent.Sender senderAgent = com.kingdee.bos.service.message.agent.MessageSender.getInstance();
		com.kingdee.bos.service.message.Message message;
		java.util.Locale locale = ctx.getLocale();
		//com.kingdee.bos.service.message.agent
		message = com.kingdee.bos.service.message.agent.MessageFactory.newMessage("kingdee.workflow");
		message.setLocaleStringHeader("title", title, locale);
		message.setLocaleStringHeader("sender",senderName,locale);
		message.setLocaleStringHeader("body",body,locale);
		message.setIntHeader("type",com.kingdee.eas.base.message.MsgType.NOTICE_VALUE);
		message.setIntHeader("bizType",com.kingdee.eas.base.message.MsgBizType.OFFICE_VALUE);
		message.setIntHeader("sourceStatus", com.kingdee.eas.base.message.MsgSourceStatus.EMPTY_VALUE);
		message.setIntHeader("priority",com.kingdee.eas.base.message.MsgPriority.MIDDLE_VALUE);
		message.setStringHeader("databaseCenter", ctx.getAIS());
		message.setStringHeader("solution",ctx.getSolution());
		message.setStringHeader("receiver",id);
		senderAgent.sendMessage(message);
	}
	//https://blog.csdn.net/a754315344/article/details/90670185
	
	public static List<String> lsGetUserNameAsInListKISS(Context ctx,String psUserList)
	{
		List<String> rls_ids=new ArrayList<String>();
		String rs=" select id where number in ("+psUserList+") ";
		try {
			com.kingdee.eas.base.permission.IUser userInterface =ctx!=null?com.kingdee.eas.base.permission.UserFactory.getLocalInstance(ctx):com.kingdee.eas.base.permission.UserFactory.getRemoteInstance();
			CoreBaseCollection vcol_users = userInterface.getCollection(rs);
			for (int vnloop=0;vnloop<vcol_users.size();vnloop++)
				rls_ids.add(vcol_users.get(vnloop).getId().toString());
		} catch (BOSException e) {
			rs+=" "+e.getMessage();
			System.out.println(" error at executing in printing receipt at backstace "+rs);
		}finally
		{
			return rls_ids;
		}
	}
	public static String sSpecToString(List<String> vlsUserIds) 
	{
		String rs="";
		for (String ws:vlsUserIds)
			rs+=";"+ws;
		if ("".equals(rs))
			return "";
		return rs.substring(1);
	}
	public Context cChangeUserOfContext(Context ctx)
	{
		try {
			UserInfo vCurUserInfo=ContextUtil.getCurrentUserInfo(ctx);
			if ("administrator".equalsIgnoreCase(vCurUserInfo.getNumber()))
			{
				IUser iUserInstance = com.kingdee.eas.base.permission.UserFactory.getLocalInstance(ctx);
				String vsReceiptPrinterName=ResInvoice4EleasingInterfaceUtil.sGetPropWithDefault("environment.properties","ReceiptPrinterName","zhanglingyu");
				CoreBaseInfo findPrintUser = com.kingdee.eas.custom.util.moe.KHK.KHKEASQueryTool.queryOneBillInfo(iUserInstance, "select * where number='"+vsReceiptPrinterName+"'");
				if (findPrintUser!=null)
					if (findPrintUser instanceof UserInfo)
						ContextUtil.setCurrentUserInfo(ctx,(UserInfo)findPrintUser);			
			}
		} catch (BOSException e) {
		}
		return ctx;
	}

	public static String sNotifyHCEleasing(Context ctx,IReceiptPrintingBill piRecPrt, ReceiptPrintingBillInfo pRecPrtBInfo)//回传Eleasing
	{		
		if (pRecPrtBInfo==null)
			return "传来打印收据为空";
		if (pRecPrtBInfo.isIsPrint())
			return "已经打印，不回传";
		SelectorItemCollection sc=new SelectorItemCollection();
		sc.add("isPrint");
		sc.add("lastUpdateTime");
		//pRecPrtBInfo.setLastUpdateTime(new java.sql.Timestamp(System.currentTimeMillis()));
		pRecPrtBInfo.setIsPrint(true);
		String vsErrPhrase="error while update of RecPrtBill setting isPrint=1 ";
		try {
			//piRecPrt.updatePartial(pRecPrtBInfo, sc);//update partial doesnot work
			piRecPrt.save(pRecPrtBInfo);
			vsErrPhrase=" calling afterPrint";
			System.out.println(" saving success");
			piRecPrt.afterPrint(pRecPrtBInfo);
			//afterprint locates in ReceiptPrintingBillControllerBean
		} catch (Exception e) {
			String rse_err=vsErrPhrase+" "+pRecPrtBInfo.getId().toString()+" "+e.getMessage();
			System.out.println(rse_err);
			return rse_err;
		}
		return "";
	}
	@Override
	protected String[] _RecPrtNotifyPrinted(Context ctx, String[] pasRecPrtIds)
			throws BOSException 
	{
		if (pasRecPrtIds==null)
			return new String[]{};
		int vnLen=pasRecPrtIds.length;
		String[] ras_result=new String[vnLen];
		IReceiptPrintingBill viRecPrtInstance = ReceiptPrintingBillFactory.getLocalInstance(ctx);
		for (int wnl=0;wnl<vnLen;wnl++)
		{
			String wsRecPrtId=(String)pasRecPrtIds[wnl];
			String wsSendResult="";
			//CoreBaseInfo foundRecPrtBill2 = KHKEASQueryTool.queryOneBillInfo(viRecPrtInstance, " select id,isprint,lastUpdateTime where id='"+wsRecPrtId+"'");
			String wsQuery="select * where id='"+wsRecPrtId+"'";
			//wsQuery="select id,isPrint,lastUpdateTime where id='"+wsRecPrtId+"'";
			//viRecPrtInstance = ReceiptPrintingBillFactory.getLocalInstance(ctx);
			CoreBaseInfo foundRecPrtBill = queryOneBillInfo(viRecPrtInstance,wsQuery);
			if (foundRecPrtBill==null)
				wsSendResult="没找到id为"+wsRecPrtId+" 的收据打印单";
			if (foundRecPrtBill instanceof ReceiptPrintingBillInfo)
				wsSendResult=sNotifyHCEleasing(ctx,viRecPrtInstance,(ReceiptPrintingBillInfo)foundRecPrtBill);	
			else
				wsSendResult="id为"+wsRecPrtId+" 的单据无法转换为收据打印单";			
			ras_result[wnl]=wsSendResult;
		}		
		return ras_result;
	}
	
	
	//only works in not static mode
	public CoreBaseInfo queryOneBillInfo(IObjectBase pInstance,String psOqlCriteria)
	{
		String vsoqlstr=psOqlCriteria;
		IObjectCollection objectValueCollection=null;
		try {
			objectValueCollection = pInstance.getCollection(vsoqlstr);
		} catch (BOSException e) {
			String csErrMsg="error at query bill "+pInstance.getClass().getName().toString()+" with oql:"+psOqlCriteria+"\r\n"+e.getMessage();
			System.out.println(csErrMsg);
			return null;
		}
		if (objectValueCollection.size()==0)
			return null;		
		IObjectValue robj = objectValueCollection.getObject(0);
		if (robj instanceof CoreBaseInfo)
			return (CoreBaseInfo)robj;
		return null;
	}
}
