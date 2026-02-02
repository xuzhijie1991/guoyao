/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.Frame;
import java.awt.event.*;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JLabel;
import javax.swing.filechooser.FileSystemView;

import org.apache.log4j.Logger;
import org.apache.tools.ant.taskdefs.Length.FileMode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfCopy;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfSmartCopy;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.MD5Util;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ctrl.kdf.form2.ui.NotePrinter;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.print.ConfigManager;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.DefaultNoteDataProvider;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper;
import com.kingdee.bos.ctrl.report.forapp.kdnote.webserver.ReceiptPrinterUtil;
import com.kingdee.bos.ctrl.reportone.r1.print.data.AbstractPrintDataProvider;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.base.param.util.ParamManager;
import com.kingdee.eas.base.permission.IPermission;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.assistant.PrintIntegrationCollection;
import com.kingdee.eas.basedata.assistant.PrintIntegrationFactory;
import com.kingdee.eas.basedata.assistant.util.CommonPrintIntegrationDataProvider;
import com.kingdee.eas.basedata.assistant.util.PrintIntegrationManager;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.businessbills.IPrintingBillFacade;
import com.kingdee.eas.custom.businessbills.IReceiptPrintingBill;
import com.kingdee.eas.custom.businessbills.PrintingBillFacadeFactory;
import com.kingdee.eas.custom.businessbills.QiyesuoFacadeFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.businessbills.ReceiptTypeEnum;
import com.kingdee.eas.custom.util.FileToBinaryHelper;
import com.kingdee.eas.custom.util.FtpUtil;
import com.kingdee.eas.custom.util.GYNoteHelper;
import com.kingdee.eas.custom.util.KmConfig;
import com.kingdee.eas.custom.util.QiyesuoHelper;
import com.kingdee.eas.custom.util.UpdateReceiptPrintingHelper;
import com.kingdee.eas.custom.util.UtilClass;
import com.kingdee.eas.fi.ap.SettlementList;
import com.kingdee.eas.fi.arap.util.MultiDataSourceDataProviderProxy;
import com.kingdee.eas.rpts.snapshot.dispatch.util.ContextUtil;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;


/**
 * output class name
 */
public class ReceiptPrintingBillListUI extends AbstractReceiptPrintingBillListUI{
    /**
	 * 串号
	 */
	private static final long serialVersionUID = -660470375433183640L;
	private static final Logger logger = CoreUIObject.getLogger(ReceiptPrintingBillListUI.class);
	//Eleasing接口重新回调*（2020.04.16）
	KDWorkButton btnRePostEleasing = new KDWorkButton();
	// 收据作废成功回传 20211201
	KDWorkButton btnRePostEleasing4CancelSuccess = new KDWorkButton();
	KDWorkButton btnCancelOperation = new KDWorkButton();
    
    /**
     * output class constructor
     */
    public ReceiptPrintingBillListUI() throws Exception{
        super();
        
        // 收据手工作废
        btnCancelOperation.setVisible(true);
        btnCancelOperation.setEnabled(true);
        btnCancelOperation.setName("btnCancelOperation");
        btnCancelOperation.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        btnCancelOperation.setText("收据手工作废");
        btnCancelOperation.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				checkSelected();
				ArrayList<?> selectedIdValues = getSelectedIdValues();
				String error = "";
				for(int i=0;i<selectedIdValues.size();i++){
					try {
						ReceiptPrintingBillCollection rc = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("where id='"+selectedIdValues.get(i).toString()+"'");
						if(rc.size()>0){
						    rc.get(0).setIsCancle(true);
						    SelectorItemCollection sc = new SelectorItemCollection();
	    					sc.add("isCancle");
	    					ReceiptPrintingBillFactory.getRemoteInstance().updatePartial(rc.get(0), sc);
						}
					} catch (Exception ex) {
						error += i + ":" + ex.getMessage() + "|";
					} 
				}
				if("".equals(error)) {
					MsgBox.showInfo("作废成功");
				} else {
					MsgBox.showError(error);
				}
			}
		});
        // 收据作废成功回传 
        btnRePostEleasing4CancelSuccess.setVisible(true);
        btnRePostEleasing4CancelSuccess.setEnabled(true);
        btnRePostEleasing4CancelSuccess.setName("btnRePostEleasing4CancelSuccess");
        btnRePostEleasing4CancelSuccess.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        btnRePostEleasing4CancelSuccess.setText("收据作废成功回传");
		//按钮监听
        btnRePostEleasing4CancelSuccess.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("收据作废成功回传Eleasing系统");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在回传相应收据信息......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
						for(int i=0;i<selectedIdValues.size();i++){
				    		try {
								ReceiptPrintingBillCollection rc = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("where id='"+selectedIdValues.get(i).toString()+"'");
								if(rc.size()>0){
									    rc.get(0).setBoolean("isCancelSuccess", true);
										ReceiptPrintingBillFactory.getRemoteInstance().afterPrint(rc.get(0));
								}
							} catch (Exception e) {
								errorMsg.append(e.getMessage());
							} 
				    	}
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分收据信息回传失败，请查看详细信息！", isSuccess.toString(), 1);
						}else{
							MsgBox.showInfo("收据作废回传业务系统成功！");
						}
					}
				});
				dialog.show();
			}
		});
        
        //基础属性设置-添加权限控制-2020.04.17
        btnRePostEleasing.setVisible(true);
		btnRePostEleasing.setEnabled(true);
		/*if(SysContext.getSysContext().getCurrentStorageUnit() != null){
		    IPermission iPermission = com.kingdee.eas.base.permission.PermissionFactory.getRemoteInstance();			
		    IObjectPK userPk = new ObjectUuidPK(SysContext.getSysContext().getCurrentUserInfo().getId());
		    IObjectPK orgPk = new ObjectUuidPK(SysContext.getSysContext().getCurrentStorageUnit().getId());			
		    boolean isHavePermiss = iPermission.hasFunctionPermission(userPk, orgPk, "backToEeleasing");//第三个参数为权限项编码
		    if(isHavePermiss == true){
		    	btnRePostEleasing.setVisible(true);
				btnRePostEleasing.setEnabled(true);
		    }
		}	*/
		btnRePostEleasing.setName("btnRePostEleasing");
		btnRePostEleasing.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnRePostEleasing.setText("收据回传");
		//按钮监听
		btnRePostEleasing.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("收据信息回传Eleasing系统");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在回传相应收据信息......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
						for(int i=0;i<selectedIdValues.size();i++){
				    		try {
								ReceiptPrintingBillCollection rc = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("where id='"+selectedIdValues.get(i).toString()+"'");
								if(rc.size()>0){
										ReceiptPrintingBillFactory.getRemoteInstance().afterPrint(rc.get(0));
								}
							} catch (Exception e) {
								errorMsg.append(e.getMessage());
							} 
				    	}
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分收据信息回传失败，请查看详细信息！", isSuccess.toString(), 1);
						}else{
							MsgBox.showInfo("收据信息回传成功！");
						}
					}
				});
				dialog.show();
			}
		});
    }

    /**
     * 初始化工具菜单栏（添加重新触发动作按钮）
     */
    @Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnRePostEleasing);
		//收据作废成功回传 20211201
		this.toolBar.add(btnCancelOperation);
		this.toolBar.add(btnRePostEleasing4CancelSuccess);
	}
    
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output actionPrint_actionPerformed
     */
    public void actionPrint_actionPerformed(ActionEvent e) throws Exception
    {
    	invokePrintFunction(true);
    	//更新打印次数及标记
    	updatePrintCount();
    	//契约锁签章
    	updateUrl();
    	refreshList();
    }
    
    /*@Override
   protected IQueryExecutor getQueryExecutor(IMetaDataPK arg0,EntityViewInfo arg1) {
    	SorterItemCollection sc= getMainQuery().getSorter();
    	SorterItemInfo si = new SorterItemInfo("receiptDate");
    	si.setSortType(SortType.DESCEND);
    	sc.add(si);
    	for(int i=0;i<arg1.getSorter().size();i++){
    		sc.add(arg1.getSorter().get(i));
    	}
    	arg1.setSorter(sc);
    	return super.getQueryExecutor(arg0, arg1);
    }*/
    
    
    protected void invokePrintFunction(boolean isPrint){
    	 checkSelected();
    	List<?> idListForPrint = super.getSelectedIdForPrint();
       	ArrayList<?> idList =super.getSelectedIdValues();
       	if(idList.size() > 0){
       		//提示信息
    		boolean alertReturn = UtilClass.alertReturn("是否确认打印，如果确认且之前未打印过，则会按照当天时间更新对应的编号以及业务日期...");
    		IReceiptPrintingBill IRPBInstance=null;
    		try {
				IRPBInstance=ReceiptPrintingBillFactory.getRemoteInstance();
			} catch (BOSException e) {
			}
    		if(alertReturn){
    			for (int i = 0; i < idList.size(); i++) {
    	       		/*
    	        	 * 在打印之前更新单据编号，业务日期（控制在当天）
    	        	 * @author weishengli
    	        	 * @date 2020.03.12 11:30
    	        	 * @description 税务老师要求开票和开收据对应的日期要匹配，同时收据和发票一样，显示的日期均为开具当天的信息
    	        	 */
    	        	ReceiptPrinterUtil.updataNumberAndBizDate(null,IRPBInstance,idList.get(i).toString(),new Date());
    			}
    		}
       	}
        if (idList == null || idList.size() == 0 || getTDQueryPK() == null || getTDFileName() == null){
            return;
        }
        /*
         * 按照编号进行排序，控制打印顺序与所选顺序一致
         */
        //打印情况及打印次数
        MultiDataSourceDataProviderProxy data = new MultiDataSourceDataProviderProxy();
        AbstractPrintDataProvider Pdata = new DefaultNoteDataProvider(idListForPrint,getTDQueryPK());
        GYNoteHelper appHlp = new GYNoteHelper();
        CommonPrintIntegrationDataProvider printQueryData=new CommonPrintIntegrationDataProvider(new ReceiptPrintingBillInfo().getBOSType().toString(),PrintIntegrationManager.getPrintQueryPK());
        PrintIntegrationManager.initPrint(appHlp, new ReceiptPrintingBillInfo().getBOSType(), idListForPrint, getTDFileName(),"com.kingdee.eas.scm.common.SCMResource", true);
        data.put("PrintQuery", printQueryData);
        data.putAbstractPrint("MainQuery", Pdata);
        if(isPrint){
        	appHlp.print(getTDFileName(), data, javax.swing.SwingUtilities.getWindowAncestor(this));
        	
        	
        	//2022-05-08 luyl 默认打印功能打印的文件，要删除
        	NotePrinter printer = appHlp.getNotePrinter();
        	ConfigManager config = printer.getPrinter().getPrintConfig();
			String templateName = config.getPrintJobName();
			FileSystemView fsv = FileSystemView.getFileSystemView();
			File file = fsv.getDefaultDirectory();
			String path = file.getAbsolutePath();
			//文件
			String fileName = path+"\\"+templateName+".pdf";
			//删除pdf文件
			try {
				FileToBinaryHelper.FileDelete(fileName);
				Thread.sleep(2000);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			//end
			
			
        }	
        else{
        	appHlp.printPreview(getTDFileName(), data, javax.swing.SwingUtilities.getWindowAncestor(this));
        }
    }
    
    /**
     * 更新打印次数
     * @author fangwentao
     * @throws Exception
     */
    private void updatePrintCount()throws Exception{
    	int[]  rowIndexs=KDTableUtil.getSelectedRows(this.tblMain);
    	for(int i=0;i<rowIndexs.length;i++){
    		String id=tblMain.getRow(rowIndexs[i]).getCell("id").getValue().toString();
    		ReceiptPrintingBillCollection rc = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("where id='"+id+"'");
    		if(rc.size()>0){
    			/*
    			 * 因为多选情况下，打印控制集成中只能使用第一条ID作为标记，故此处判断第一条有对应记录即更新所有的
    			 * @date 2020-04-27
    			 */
    			PrintIntegrationCollection pi = PrintIntegrationFactory.getRemoteInstance().getPrintIntegrationCollection("where printBillID='"+tblMain.getRow(rowIndexs[0]).getCell("id").getValue().toString()+"'");
    			if(pi.size()>0){
    				rc.get(0).setIsPrint(true);
    				rc.get(0).setPrintNumber(rc.get(0).getPrintNumber()+1);//自用次数
    				SelectorItemCollection sc=new SelectorItemCollection();
    				sc.add("isPrint");sc.add("printNumber");
    				ReceiptPrintingBillFactory.getRemoteInstance().updatePartial(rc.get(0), sc);
    				//打印后续操作-不再置于此次，移动至签章完成后 add by wsl @2021-05-12
    				//ReceiptPrintingBillFactory.getRemoteInstance().afterPrint(rc.get(0));
    			} 
    		}
    	}
    }
    
    /**
     * output actionPrintPreview_actionPerformed
     */
    public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception
    {
    	invokePrintFunction(false);
        updatePrintCount();
        refreshList();
    }

    /**
     * 更新编号和业务日期
     * @author weishengli
     * @date 2020-03-12 11:30
     * @param 收据ID
     * @param currentDate	当天
     */
    private void updataNumberAndBizDate_discard(String id, Date currentDate) {
    	try {
    		//收据集合
    		ReceiptPrintingBillCollection receiptPrintingBillCollection = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("select *,companyID.* where id = '"+id+"'");
    		if(receiptPrintingBillCollection.size() > 0){
    			//收据对象
    			ReceiptPrintingBillInfo receiptPrintingBillInfo = receiptPrintingBillCollection.get(0);
    			//更新之前判断是否打印，如果已有打印，则单据编号不再重新生成
    			boolean isPrint = receiptPrintingBillInfo.isIsPrint();
    			if(!isPrint){
    				/*
    				 * 如果之前未打印-则先回收编码
    				 */
    				 /*ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory.getRemoteInstance();
    				 iCodingRuleManager.recycleNumber(receiptPrintingBillInfo, receiptPrintingBillInfo.getCompanyID().getId().toString(), receiptPrintingBillInfo.getNumber()); */
    				//提示信息
    				/*boolean alertReturn = UtilClass.alertReturn("是否确认打印，如果确认且之前未打印过，则会按照当天时间更新对应的编号以及业务日期...");
    				if(alertReturn){*/
    					logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·开始...");
    					//新编号
    					CompanyOrgUnitInfo company = receiptPrintingBillInfo.getCompanyID();
    					String newNumber = UtilClass.getNewNumber(null, receiptPrintingBillInfo,company);
    					//数据库更新
    					receiptPrintingBillInfo.setNumber(newNumber);
    					receiptPrintingBillInfo.setBizDate(currentDate);
    					//更新字段
    					SelectorItemCollection sc=new SelectorItemCollection();
    					sc.add("number");
    					sc.add("bizDate");
    					ReceiptPrintingBillFactory.getRemoteInstance().updatePartial(receiptPrintingBillInfo, sc);
    					logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·成功...");
    				/*}*/
    			}else{
    				logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·取消，该单据已打印，不用重新生成编号及日期...");
    			}
    		}
    		logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·结束！");
		} catch (Exception e) {
			logger.error("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·失败，原因："+e.getMessage()+"！");
		}
	}
    
    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo objectValue = new com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo();
        return objectValue;
    }

    /**
     * 调用契约锁接口，更新url
     * @throws Exception
     */
    public void updateUrl() throws Exception{
    	checkSelected();
    	List<?> idListForPrint = super.getSelectedIdForPrint();
    	ArrayList<?> idList =super.getSelectedIdValues();
    	/*
    	 * 校验url是否有值
    	 */
    	EntityViewInfo view=new EntityViewInfo();
    	FilterInfo filter=new FilterInfo();
    	filter.getFilterItems().add(new FilterItemInfo("id", new HashSet(idListForPrint), CompareType.INCLUDE));
    	view.setFilter(filter);
    	SelectorItemCollection sic=view.getSelector();
    	sic.add(new SelectorItemInfo("companyID.*"));
    	sic.add(new SelectorItemInfo(" * "));
    	
    	SorterItemCollection soic = new SorterItemCollection();
    	soic.add(new SorterItemInfo("number"));
    	
    	view.setSorter(soic);
    	
    	
    	ReceiptPrintingBillCollection recoll= ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection(view);
 
    	Map companyMap=new HashMap();//公司名称
    	StringBuffer isElecMsg = new StringBuffer("");
    	Boolean ispaint=false;//是否打印
    	for (int m= 0; m < recoll.size(); m++) {
    		String number = recoll.get(m).getNumber();
    		String compName=recoll.get(m).getCompanyID()!=null?recoll.get(m).getCompanyID().getName():null;
    		companyMap.put(recoll.get(m).getId().toString(), compName);
    		if(number==null||number.equals("")){
    			isElecMsg.append(recoll.get(m).getDescription()+",");
    		}
    		if(!recoll.get(m).isIsPrint()){
    			ispaint=true;
    		}
    		String url=recoll.get(m).getDownUrl();
    		if(url!=null&&!recoll.equals("")){
    			//MsgBox.showInfo("文件下载地址已存在");
    			//SysUtil.abort();
    		}
    	}
    	if(isElecMsg.length() > 0){
    		MsgBox.showInfo("["+isElecMsg.toString()+"]没有收据编号，无法进行契约锁签章！");
    		SysUtil.abort();
    	}
    	if(ispaint){
    		//MsgBox.showInfo("是否打印为否，无法进行契约锁签章！");
    		//SysUtil.abort();
    		//invalidated on 2022-10-28 said by Alex Lu YL
    	}
    	String tdFileName = getTDFileName();
    	MultiDataSourceDataProviderProxy data = new MultiDataSourceDataProviderProxy();
    	/*
    	 * 契约锁接口的配置信息
    	 */
    	String url = "https://openapi.qiyuesuo.cn";
    	String appkey = "owtas45W5i";//owtas45W5i
    	String appsecret = "erP6JT8pSjtkJfsx5SvZisK7l33qwW";
    	long category = 2815493788762378540L;
    	long sealId = 2784718045430419525L;
    	//从系统参数获取
    	CompanyOrgUnitInfo company = SysContext.getSysContext().getCurrentFIUnit();//公司
    	url = ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "url")!=null ? ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "url"):url;
    	appkey=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "appkey")!=null ? ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "appkey"):appkey;
    	appsecret=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "appsecret")!=null?ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "appsecret"):appsecret;
    	category=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "category")!=null? Long.parseLong(ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "category")):category;
    	sealId=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "sealId")!=null?Long.parseLong(ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "sealId")):sealId;
    	/*
    	 * FTP的配置信息
    	 */
    	String ftpHost="10.51.3.153";
    	int ftpPort=21;
    	String ftpUser="ftp_usr";
    	String ftpPassword="1qaz@WSXZAQ!";
    	String ftpPath="/";
    	ftpHost = ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpHost")!=null?ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpHost"):ftpHost;
    	ftpPort=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpPort")!=null?Integer.parseInt(ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpPort")):ftpPort;
    	ftpUser=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpUser")!=null?ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpUser"):ftpUser;
    	ftpPassword=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpPassword")!=null?ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpPassword"):ftpPassword;
    	ftpPath=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpPath")!=null?ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "ftpPath"):ftpPath;
    	
    	String easpath="D:/KingdeeServer/EAS82/ServerFile/pdf/";//服务上，固定地址
    	easpath = ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "easpath")!=null?ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "easpath"):easpath;

    	KmConfig kmc=new KmConfig();
    	kmc.setFtpHost(ftpHost);
    	kmc.setFtpPort(ftpPort);
    	kmc.setFtpUser(ftpUser);
    	kmc.setFtpPassword(ftpPassword);
    	kmc.setFtpPath(ftpPath);
    	/*
    	 * 拼装参数
    	 */
    	Map qyMap=new HashMap();
    	qyMap.put("url", url);
    	qyMap.put("appkey", appkey);
    	qyMap.put("appsecret", appsecret);
    	qyMap.put("category", category);
    	qyMap.put("sealId", sealId);
    	qyMap.put("easpath", easpath);

    	/*
    	 * 循环所选行数据
    	 */
    	for (int i = 0; i < recoll.size(); i++) {
    		List idListForPrintSingle = new ArrayList();
    		idListForPrintSingle.add(recoll.get(i).getId().toString());
    		//获取公司名称
    		if(companyMap.containsKey(idListForPrint.get(i))){
    			String comName=companyMap.get(idListForPrint.get(i)).toString();
    			qyMap.put("company",comName);
    		}
    		//取两个模板编码
    		String printCustNumber="ReceiptBillPrintCustA5(TJ).r1-print";//客户联模板
    		String printAgainNumber="ReceiptBillPrintCustA5Again(TJ).r1-print";//记账联模板
    		printCustNumber = ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "printCustNumber")!=null?ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "printCustNumber"):printCustNumber;
    		printAgainNumber=ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "printAgainNumber")!=null?ParamManager.getParamValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(company.getId()), "printAgainNumber"):printAgainNumber;
    		List printList=new ArrayList();
    		printList.add(printCustNumber);
    		printList.add(printAgainNumber);
    		//循环两个模板打印
    		for (int k = 0; k <printList.size(); k++) {
    			String printModeNumber=printList.get(k)!=null?printList.get(k).toString():null;//套打模板编码
    			if(printModeNumber==null){
    				continue;
    			}
    			
    			GYNoteHelper appHlp = new GYNoteHelper();
    			NotePrinter printer = appHlp.getNotePrinter();
    			AbstractPrintDataProvider Pdata = new DefaultNoteDataProvider(idListForPrintSingle,getTDQueryPK());
    			CommonPrintIntegrationDataProvider printQueryData=new CommonPrintIntegrationDataProvider(new ReceiptPrintingBillInfo().getBOSType().toString(),PrintIntegrationManager.getPrintQueryPK());
    			PrintIntegrationManager.initPrint(appHlp, new ReceiptPrintingBillInfo().getBOSType(), idListForPrintSingle, tdFileName,"com.kingdee.eas.scm.common.SCMResource", true);
    			data.put("PrintQuery", printQueryData);
    			data.putAbstractPrint("MainQuery", Pdata);
    			/*
    			 * 使用Adobe PDF驱动打印PDF文件
    			 */
    			appHlp.setPrintService("Adobe PDF"); //Microsoft Print to PDF  Adobe PDF
    			//appHlp.print(tdFileName, data, javax.swing.SwingUtilities.getWindowAncestor(this));///bim/custom/businessbills/ReceiptPrintingBill
    			appHlp.print1(tdFileName, data, javax.swing.SwingUtilities.getWindowAncestor(this), false,printModeNumber);
    			
    			ConfigManager config = printer.getPrinter().getPrintConfig();
    			String templateName = config.getPrintJobName();
    			
    			FileSystemView fsv = FileSystemView.getFileSystemView();
    			File file = fsv.getDefaultDirectory();
    			String path = file.getAbsolutePath();
    			
    			//文件
    			String pdfName=templateName.substring(8)+"_"+recoll.get(i).getNumber()+".pdf";
    			String fileName = path+"\\"+templateName+".pdf";
    			String fileNameNew = path+"\\"+pdfName;
    		
    			Thread.sleep(3000);
    			PdfNumber pdfNumber = new PdfNumber(90);
    			//PdfReader reader = new PdfReader(fileName); // 读取源文件
    			PdfReader reader=getPdfReaderForSlowPC(fileName);
    			int n = reader.getNumberOfPages(); // 获取源文件的页数
    			Document document = new Document(); // 建立文档
    			FileOutputStream output=new FileOutputStream(fileNameNew);
    			PdfCopy p = new PdfSmartCopy(document,output); // 生成的目标PDF文件
    			document.open();
    			PdfDictionary pd;
    			for(int j=1;j<=n;j++){
    				pd = reader.getPageN(j);
    				pd.put(PdfName.ROTATE, pdfNumber); // 顺时针旋转90°
    			}
    			for (int page = 0; page < n; ) {
    				p.addPage(p.getImportedPage(reader, ++page));
    			}
    			document.close();
    			reader.close();
    			output.close();
    			
    			
    			/*//转换二进制流
    			byte[] by=FileToBinaryHelper.FilebyBinary(fileNameNew);
    			if(by==null||by.length==0){
    				continue;
    			}
    			
    			 * 调用facade契约锁接口
    			 
    			qyMap.put("by", by);
    			Map map=ReceiptPrintingBillFactory.getRemoteInstance().foundDownUrl(qyMap);
    			byte[] pdfby=map.get("pdfby")!=null?(byte[]) map.get("pdfby"):null;//二进流
    			String pdfNewName=map.get("pdfname")!=null?map.get("pdfname").toString():null;//加密后的名称
    			String mess=map.get("mess")!=null?map.get("mess").toString():null;//加密后的名称
    			
    			 * 二进制流转换成文件保存
    			 
    			if((pdfby==null||pdfby.length<=0)&&pdfNewName==null){
    				System.out.println("服务端返回数据流出错"+mess);
    				MsgBox.showInfo("服务端返回数据流出错"+mess);
    				continue;
    			}
    			String pdfFileName =FileToBinaryHelper.BinarybyFile( path+"\\\\"+pdfNewName+".pdf" ,pdfby);
    			System.out.println("下载成功电子打印件：" + pdfFileName);
    			
    			 * 上传文件至 FTP server
    			 
    			//设置ftp
    			File pdfile=new File(pdfFileName);
    			InputStream is=new FileInputStream(pdfile);
    			String downUrl=FtpUtil.upLoadFileFtp(kmc, is, pdfNewName+".pdf");//下载路径fileNameNew
    			System.out.println("下载url：" + downUrl);
    			downUrl="http://"+ftpHost+downUrl;
    			System.out.println("下载全url：" + downUrl);*/
    			
    			
    			/*
    			 * 上传文件至 FTP server
    			 */
    			//设置ftp
    			File pdfile=new File(fileNameNew);
    			InputStream is=new FileInputStream(pdfile);
    			String pdfNewName=MD5Util.getMD5String(fileNameNew);//收据号+模板名称+MD5编码
				String downUrl=FtpUtil.upLoadFileFtp(kmc, is, pdfNewName+".pdf");//下载路径fileNameNew
    			//String downUrl = "";
    			System.out.println("下载url：" + downUrl);
    			String viewdownUrl="http://"+ftpHost+downUrl;
    			System.out.println("下载全url：" + viewdownUrl);
    			
    			/*
    			 * 更新收据打印单相关URL
    			 */
    			//客户联需要更新url
    			if(printList.size()==2&&k==0&&downUrl!=null){
    				String result = UpdateReceiptPrintingHelper.updateUrlToReceiptPrintingBill(idListForPrint.get(i).toString(),downUrl,viewdownUrl);
    				System.out.println("更新结果:" + result);
    			}
    			//记账联需要更新url
    			if(printList.size()==2&&k==1&&downUrl!=null){
    				String result = UpdateReceiptPrintingHelper.updateAccUrlToReceiptPrintingBill(idListForPrint.get(i).toString(),viewdownUrl);
    				System.out.println("更新结果:" + result);
    			}
    			//删除pdf文件
    			FileToBinaryHelper.FileDelete(fileName);
    			FileToBinaryHelper.FileDelete(fileNameNew);
    			//FileToBinaryHelper.FileDelete(pdfFileName);
    		}
    		//收据自动回传节点，置于签章完成后，避免数据冲突 add by wsl @2021-05-12
    		ReceiptPrintingBillCollection rc = ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("where id='"+idListForPrint.get(i)+"'");
    		if(rc.size()>0){
    			ReceiptPrintingBillFactory.getRemoteInstance().afterPrint(rc.get(0));
    		}
    	}
    	MsgBox.showWarning("完成");
    	refreshList();
    	//-----------
    }


	@Override
	public void actionRemove_actionPerformed(ActionEvent e) throws Exception {
		// TODO Auto-generated method stub
		super.actionRemove_actionPerformed(e);
	}

	//契约锁盖章手动按钮
    @Override
    public void actionQiYueSuo_actionPerformed(ActionEvent e) throws Exception {
    	  updateUrl();
    }
    
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	this.btnQiYueSuo.setEnabled(true);
    	this.actionQiYueSuo.setEnabled(true);
    	this.btnQiYueSuo.setVisible(false);
    }

    @Override
	public void actionPrintReceiptAtServer_actionPerformed(ActionEvent e)
			throws Exception {
		// TODO Auto-generated method stub
    	List<String> vls_idList =lsFilterEReceiption();
    	IPrintingBillFacade printerServerInstance = PrintingBillFacadeFactory.getRemoteInstance();
    	printerServerInstance.printByIdList(vls_idList);
	}
    
    private List<String> lsFilterEReceiption()
    {
    	List<String> rls_EReceipt=new ArrayList<String>();
    	///List<String> rls_idList =super.getSelectedIdValues();
    	int[] vanRows=KDTableUtil.getSelectedRows(tblMain);
    	for (int wnrow=0;wnrow<vanRows.length;wnrow++)
    	{
    		IRow wrow=tblMain.getRow(vanRows[wnrow]);
    		//https://vip.kingdee.com/article/43437095978074150?productLineId=8
    		Object woReceiptType=wrow.getCell("receiptType").getValue();
    		String wsReceiptType=woReceiptType.toString();
    		if ("电子收据".equals(wsReceiptType)||true)
    		{
    			Object woFid=wrow.getCell("id");
    			rls_EReceipt.add(woFid.toString());
    		}
    	}
    	return rls_EReceipt;
    }
    private PdfReader getPdfReaderForSlowPC(String fileName)
    {
    	int lnWaitInterval=2000;
    	int lnTryTimes=3;
    	for (int tryCounter=0;tryCounter<lnTryTimes;tryCounter++)
    	{
    		try{
    			PdfReader reader = new PdfReader(fileName); // 读取源文件
    			return reader;
    		}catch (Exception e)
    		{
    			try {
					Thread.sleep(lnWaitInterval);
				} catch (InterruptedException e1) {

				}
    		}
    	}
    	return null;	
    }
}