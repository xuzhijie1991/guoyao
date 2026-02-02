/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTMergeManager;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.util.style.Styles;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.bills.IncomeConfirmCollection;
import com.kingdee.eas.custom.bills.IncomeConfirmEntryInfo;
import com.kingdee.eas.custom.bills.IncomeConfirmFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryFactory;
import com.kingdee.eas.custom.bills.app.IncomeConfirmControllerBean;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.custom.businessbills.client.FootSumUtil;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.tm.im.IncomeInvoiceInfo;
import com.kingdee.eas.tm.im.client.CreatICVoucher4ThreadTask;
import com.kingdee.eas.tm.im.client.UpdateIncomeInvoiceTask;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.MultiThreadUtils;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class IncomeConfirmEditUI extends AbstractIncomeConfirmEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(IncomeConfirmEditUI.class);
    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");  
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");  
    TenantContractInfo tenantContract;
    TenBizTypeInfo tenantBizType ;
    CustomerInfo customer ;
    /**
     * output class constructor
     */
    public IncomeConfirmEditUI() throws Exception
    {
        super();
        this.refresh.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        this.confirmIncome.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        kdtEntrys.getColumn("bizType").getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.CENTER);
        kdtEntrys.getColumn("bizNumber").setWidth(150);
        kdtEntrys.getColumn("confirmAmount").setWidth(150);
        kdtEntrys.getColumn("projectName").setWidth(150);
    }
    /**
     * output loadFields method
     */
    public void loadFields()
    {
        super.loadFields();
//		String[]  columns={"bizNumber"};
//		setMergeColumn(this.kdtEntrys, columns);
		this.actionAttachment.setVisible(false);
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	
//    	this.actionAttachment.setVisible(false);
    	this.actionAuditResult.setVisible(false);
//    	this.menuBar.setVisible(false);
    	kdtEntrys_detailPanel.getAddNewLineButton().setVisible(false);
    	kdtEntrys_detailPanel.getInsertLineButton().setVisible(false);
    	kdtEntrys_detailPanel.getRemoveLinesButton().setVisible(false);
    	//事件监听
    	actProVoucher.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
    	actProVoucher.addActionListener(new ActionListener(){
//			@Override
			public void actionPerformed(ActionEvent e) {
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("生成预制证");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在生成预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
				    	ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
				    	String oql = " where company='"+companyInfo.getId()
				    	+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
				    	PeriodInfo currentPeriod = null;
				    	if (iSSC.exists(oql)) {
				    		SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
				    		if (ssc != null) {
				    			currentPeriod = ssc.getCurrentPeriod();
				    			if (currentPeriod != null) {
				    				currentPeriod = PeriodFactory.getRemoteInstance().getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));
				    			}
				    		}
				    	}
				    	//查询当月收入确认是否已存在
				    	IncomeConfirmCollection income = IncomeConfirmFactory.getRemoteInstance().getIncomeConfirmCollection("where period.id = '"+currentPeriod.getId()+"' and company.id='"+companyInfo.getId()+"'");
						//选择的单据元素
						StringBuffer errorMsg = new StringBuffer();
						//数据承载集合
						List<StringBuffer> dataList = new ArrayList<StringBuffer>();
						//遍历
						if (income.size() > 0) {
							//收入确认ID
							 BOSUuid incomId = income.get(0).getId();
							//查询
							//String sql = "SELECT COUNT(CFIncomeType) numIncomType,COUNT(CFBizTypeID) numBizType, CFIncomeType incomeType, CFBizTypeID bizType FROM CT_BIL_IncomeConfirmEntry WHERE FParentID ='"+incomId+"' GROUP BY CFBizTypeID,CFIncomeType";
							String sql = "SELECT "+
								"COUNT(CFIncomeType) numIncomType,"+
								"CFIncomeType incomeType,"+
								"'ZL' bizType "+
							"FROM "+
								" CT_BIL_IncomeConfirmEntry "+
							" WHERE"+
								" FParentID ='"+incomId+"' AND CFBizTypeID IN ( 'IBUAAAAJmQim5pt4', 'IBUAAAAJxACm5pt4' )"+
							" GROUP BY CFIncomeType"+
							" UNION ALL"+
							" SELECT"+
								" COUNT(CFIncomeType) numIncomType,"+
								" CFIncomeType incomeType,"+
								" 'WD' bizType "+
							" FROM"+
								" CT_BIL_IncomeConfirmEntry "+
							" WHERE"+
								" FParentID ='"+incomId+"' AND CFBizTypeID = 'IBUAAAAJ26am5pt4'"+
							" GROUP BY CFIncomeType"+
							" UNION ALL"+
							" SELECT"+
								" COUNT(CFIncomeType) numIncomType,"+
								" CFIncomeType incomeType,"+
								" 'BL' bizType "+
							" FROM"+
								" CT_BIL_IncomeConfirmEntry "+
							" WHERE"+
								" FParentID ='"+incomId+"' AND CFBizTypeID = 'IBUAAAAJ26em5pt4'"+
							" GROUP BY CFIncomeType"+
							" UNION ALL"+
							" SELECT"+
								" COUNT(CFIncomeType) numIncomType,"+
								" CFIncomeType incomeType,"+
								" 'JYZL' bizType "+
							" FROM"+
								" CT_BIL_IncomeConfirmEntry "+
							" WHERE"+
								" FParentID ='"+incomId+"' AND CFBizTypeID = 'IBUAAAAlpLim5pt4'"+
							" GROUP BY CFIncomeType";
							//结果集
							IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
							while (rs.next()) {
								//收入类型
								String incomeType = rs.getString("incomeType");
								//业务类型
								String bizType = rs.getString("bizType");
								//模板名称
								 String tempName = "";
								 //业务类型Str
								 String bizTypeStr = "ZL";//业务类型区分（默认租赁）
								//租赁·坑1
								if("ZL".equals(bizType)){
									 if ("0".equals(incomeType)) {//咨询费收入
										 tempName = "SRQR_ZXFSR_ZL";
									}else if("1".equals(incomeType)){//手续费收入
										 tempName = "SRQR_SXFSR_ZL";
									}else{
										tempName = "SRQR_LXSR_ZL";//利息收入
									}
									 bizTypeStr = "ZL";
								}else if("WD".equals(bizType)){//委贷
									 if ("0".equals(incomeType)) {//咨询费收入
										 tempName = "SRQR_ZXFSR_WD";
									}else if("1".equals(incomeType)){//手续费收入
										 tempName = "SRQR_SXFSR_WD";
									}else{
										tempName = "SRQR_LXSR_WD";//利息收入
									}
									 bizTypeStr = "WD";
								}else if("BL".equals(bizType)){//保理
									 if ("0".equals(incomeType)) {//咨询费收入
										 tempName = "SRQR_ZXFSR_BL";
									}else if("1".equals(incomeType)){//手续费收入
										 tempName = "SRQR_SXFSR_BL";
									}else{
										tempName = "SRQR_LXSR_BL";//利息收入
									}
									 bizTypeStr = "BL";
								}else if("JYZL".equals(bizType)){//经营租赁
									 if ("0".equals(incomeType)) {//咨询费收入
										 //tempName = "SRQR_ZXFSR_BL";
									}else if("1".equals(incomeType)){//手续费收入
										 //tempName = "SRQR_SXFSR_BL";
									}else{
										tempName = "SRQR_LXSR_JYZL";//利息收入
									}
									 bizTypeStr = "JYZL";
								}
								StringBuffer temp = new StringBuffer();
								temp.append(incomId+"_"+incomeType.toString()+"_"+bizTypeStr+"&"+tempName);
								dataList.add(temp);
								//生成预制证
								/*String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(incomId+"_"+incomeType.toString(),tempName,null);
								if (generateVoucherTemp.length() > 0) {
									errorMsg.append(generateVoucherTemp);
								}*/
							}
							//使用多线程生成预制证
							if (dataList.size() > 0) {
								//将生成预制证功能后置，放于服务端-2020-05-07
								editData.put("dataList", dataList);
								IncomeConfirmFactory.getRemoteInstance().save(editData);
								/*//创建多线程处理任务
								MultiThreadUtils<StringBuffer> threadUtils = MultiThreadUtils.newInstance(5);
								ITask<ResultBean<String>, StringBuffer> task = new CreatICVoucher4ThreadTask();
								// 执行多线程处理，并返回处理结果
								ResultBean<List<ResultBean<String>>> resultBean = threadUtils.execute(dataList, null, task);
								List<ResultBean<String>> data = resultBean.getData();
								for (int i = 0; i < data.size(); i++) {
									errorMsg.append(data.get(i).getData());
								}*/
							}
						}else{
							errorMsg.append("当期收入确认不存在，无法生成预制证！");
						}
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分单据生成预制证失败，请查看详细信息！", isSuccess.toString(), 5);
						}else{
							MsgBox.showInfo("生成预制证成功！");
						}
					}
				});
				dialog.show();
			}
		});
    	this.refresh.setEnabled(true);
    }
    
    @Override
    protected void confirmIncome_actionPerformed(final ActionEvent e)
    		throws Exception {
    	int rowIndex = kdtEntrys.getRowCount();
    	if(rowIndex<=0){
    		MsgBox.showConfirm2("请刷新");
    		return;
    	}else{
    	HashSet<IncomeConfirmEntryInfo> incomeTypeHashSet = new HashSet<IncomeConfirmEntryInfo>();
    	HashSet<IncomeConfirmEntryInfo> HashSet = new HashSet<IncomeConfirmEntryInfo>();
    	//分录收入类型放入集合
    	for (int i = 0; i < rowIndex; i++) {
    		IRow row = kdtEntrys.getRow(i);
    		IncomeConfirmEntryInfo info = new IncomeConfirmEntryInfo();
    		Object incomeType = row.getCell("incomeType").getValue();
    		Object bizType = row.getCell("bizType").getValue();
    		if(incomeType==null||"".equals(incomeType)){
    			throw new EASBizException(new NumericExceptionSubItem("","第"+(i+1)+"行，收入类型不能为空"));
    		}else if(bizType==null||"".equals(bizType)){
    			throw new EASBizException(new NumericExceptionSubItem("","第"+(i+1)+"行，业务类型不能为空"));
    		}
    		info.setIncomeType((incomeType)incomeType );
    		info.setBizType((TenBizTypeInfo) row.getCell("bizType").getValue());
    		incomeTypeHashSet.add(info);
    	}
    	for (IncomeConfirmEntryInfo info : incomeTypeHashSet) {
    		BigDecimal confirmAmount = new BigDecimal(0.0000);
    		for (int i = 0; i < rowIndex; i++) {
    			IRow row = kdtEntrys.getRow(i);
    			if(info.getIncomeType().equals(row.getCell("incomeType").getValue())&&info.getBizType().equals(row.getCell("bizType").getValue())){
    				String a =row.getCell("confirmAmount").getValue().toString();
    				BigDecimal bd=new BigDecimal(a);  
    				confirmAmount = bd.add(confirmAmount);
    			}
    		}
    		IncomeConfirmEntryInfo inComeInfo = new IncomeConfirmEntryInfo();
    		inComeInfo.setIncomeType(info.getIncomeType());
    		inComeInfo.setBizType(info.getBizType());
    		inComeInfo.setConfirmAmount(confirmAmount);
    		HashSet.add(inComeInfo);
    	}
    	Map map = new UIContext(this);
    	map.put("info", HashSet);
    	show(map, "incomeConfirm","收入确认");
//    	super.confirmIncome_actionPerformed(e);
    	
    	
    	System.out.println("保存收入确认-----start------"+new Date());
    	LongTimeDialog  dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("保存收入确认");
		((JLabel)dialog.getContentPane().getComponent(1)).setText("正在保存收入确认......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				StringBuffer errorMsg = new StringBuffer();
				try {
					actionSave_actionPerformed(e);
				} catch (Exception e2) {
					final Writer result = new StringWriter();
					final PrintWriter print = new PrintWriter(result);
					e2.printStackTrace(print);
					return errorMsg.append(result.toString());
				}
				return errorMsg;
			}
			public void afterExec(Object obj) throws Exception {
				//反馈信息
				StringBuffer isSuccess = (StringBuffer) obj;
				if (isSuccess.length() > 0) {
					MsgBox.showDetailAndOK(null, "保存收入确认失败，请查看详细信息！", isSuccess.toString(), 5);
				}else{
					MsgBox.showInfo("保存收入确认成功！");
				}
			}
		});
		dialog.show();
    	System.out.println("保存收入确认------end-----"+new Date());
    	}
    }
    
    private void show(Map map, String param,String title) throws UIException {
    	IUIWindow uiWindow = null;
    	//新建弹出界面
    	uiWindow = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
    			"com.kingdee.eas.custom.bills.client.ConfirmIncomeEditUI", map, null, OprtState.ADDNEW);
    	uiWindow.show();
    }
	
    @Override
    protected void refresh_actionPerformedd(ActionEvent e) throws Exception {
    	String firstday, lastday,today;  
    	// 获取当前月的第一天  
    	Calendar cale = Calendar.getInstance();  
    	cale.add(Calendar.MONTH, 0);  
    	cale.set(Calendar.DAY_OF_MONTH, 1);  
    	firstday = format.format(cale.getTime());  
    	// 获取当前月的最后一天  
    	cale = Calendar.getInstance();  
    	cale.add(Calendar.MONTH, 1);  
    	cale.set(Calendar.DAY_OF_MONTH, 0);  
    	lastday = format.format(cale.getTime());  
    	today = simpleDateFormat.format(new Date());

    	//收入类型对应枚举
    	Map incomeTypes = new HashMap();
    	incomeTypes.put("0", incomeType.CONSULTINGFEES);
    	incomeTypes.put("1", incomeType.POUNDAGE);
    	incomeTypes.put("2", incomeType.INTERESTINCOME);

    	CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
    	ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
    	String oql = " where company='"+companyInfo.getId()
    	+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
    	PeriodInfo currentPeriod = null;
    	if (iSSC.exists(oql)) {
    		SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
    		if (ssc != null) {
    			currentPeriod = ssc.getCurrentPeriod();
    			if (currentPeriod != null) {
    				currentPeriod = PeriodFactory.getRemoteInstance().getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));

    				MsgBox.showConfirm2("当前为：会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"的收入确认");
    			}
    		}
    	}else{
    		throw new EASBizException(new NumericExceptionSubItem("","组织为："+companyInfo.getName()+"，当前期间错误！"));
    	}
    	//查询当月收入确认是否已存在
    	IncomeConfirmCollection income = IncomeConfirmFactory.getRemoteInstance().getIncomeConfirmCollection("where period.id = '"+currentPeriod.getId()+"' and company.id='"+companyInfo.getId()+"'");
    	if(income.size()>0){
    		throw new EASBizException(new NumericExceptionSubItem("","当月收入确认已存在！"));
    	}else{
    		if(kdtEntrys.getRowCount()>0){
    			kdtEntrys.removeRows();
    			}
    		//规避贴息专用项目影响收入确认数据2020-06-02
    		IncomeDistributionEntryCollection ic = IncomeDistributionEntryFactory.getRemoteInstance().getIncomeDistributionEntryCollection("select * , parent.bizNumber.* ,bizType.* ,parent.tenant.* ,parent.bizNumber.project.* " +
    				"where period = '"+currentPeriod.getNumber()+"' and " +
    				"parent.company = '"+companyInfo.getId()+"' and  parent.bizNumber.isLast = 1 and parent.bizNumber.number not like '%_TXZY%'");
    		
    		
    		for (int i = 0; i < ic.size(); i++) {

    			BigDecimal bd = ic.get(i).getDistributionSum();
    			if(bd.compareTo(BigDecimal.ZERO)==0){
					continue;
				}
    				
    			IRow  row= kdtEntrys.addRow();
    			row.getCell("bizNumber").setValue(ic.get(i).getParent().getBizNumber());
    			row.getCell("bizType").setValue(ic.get(i).getBizType());
    			row.getCell("tenant").setValue(ic.get(i).getParent().getTenant());
    			row.getCell("incomeType").setValue(ic.get(i).getIncomeType());
    			row.getCell("confirmAmount").setValue(ic.get(i).getDistributionSum());
    			row.getCell("projectName").setValue(ic.get(i).getParent().getBizNumber().getProject().getName());
    			row.getCell("projectId").setValue(ic.get(i).getParent().getBizNumber().getProject().getId());
    		}
			prmtcompany.setValue(companyInfo);
			prmtperiod.setValue(currentPeriod);
			
//    		super.refresh_actionPerformedd(e);
//    		}else{
//    			String sql = "SELECT t2.cfbiznumberid  as 'biznumber', t1.cfperiod as 'period',t1.CFBIZTYPEID as 'biztype'," +
//    			"t1.CFINCOMETYPE as 'incometype',t1.CFDISTRIBUTIONSUM as 'distribution',t2.CFTENANTID as 'tenant' " +
//    			",t3.cfprojectid as 'projectid',t5.FNAME_l2 as 'projectname' "+
//    			"FROM CT_BIL_IncomeDistributionEntry t1 "+
//    			" left join CT_BIL_IncomeDistribution t2 on t1.fparentid = t2.fid "+
//    			" left join CT_BUS_TenantContract t3 on t3.fid = t2.cfbiznumberid"+ 
//    			" LEFT join T_BD_GeneralAsstActType t5 on t5.FID  = t3.cfprojectid"+
//    			" where t1.cfperiod = '"+currentPeriod.getNumber()+"' and " +   //currentPeriod.getNumber()"201907"
//    			" t2.cfcompanyid = '"+companyInfo.getId()+"' and t3.cfisLast = 1" +
//    			" order by biznumber ";
//
//    			ISQLExecutor executor = SQLExecutorFactory.getRemoteInstance(sql);
//    			IRowSet rs = executor.executeSQL(); //获取结果集
//    			if(rs.size()<=0){
//    				MsgBox.showConfirm2("没有会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"的收入确认数据");
//    			}
//    			ResultSetMetaData md = rs.getMetaData();
//
//    	        int columnCount = md.getColumnCount();
//    			List list = new ArrayList();
//    			
//    			while(rs.next()){
//    				String biznumber = rs.getString("biznumber");
//    				String biztype = rs.getString("biztype");
//    				String distribution = rs.getString("distribution");
//    				String incometype = rs.getString("incometype");
//    				String tenant = rs.getString("tenant");
//    				String projectid = rs.getString("projectid");
//    				String projectname = rs.getString("projectname");
//    				BigDecimal bd=new BigDecimal(distribution);
//    				if(bd.compareTo(BigDecimal.ZERO)==0){
//    					continue;
//    				}
//    				IRow  row= kdtEntrys.addRow();
//    				//合同编号
//    				tenantContract = TenantContractFactory.getRemoteInstance().getTenantContractInfo(new ObjectUuidPK(biznumber));
//    				//    			GeneralAsstActTypeFactory.getRemoteInstance().ge=   			
//    				//合同业务类型
//    				tenantBizType = TenBizTypeFactory.getRemoteInstance().getTenBizTypeInfo(new ObjectUuidPK(biztype));
//    				//承租人
//    				customer=CustomerFactory.getRemoteInstance().getCustomerInfo(new ObjectUuidPK(tenant));
//    				
//    				row.getCell("bizNumber").setValue(tenantContract);
//    				row.getCell("bizType").setValue(tenantBizType);
//    				row.getCell("tenant").setValue(customer);
//    				row.getCell("incomeType").setValue(incomeTypes.get(incometype));
//    				row.getCell("confirmAmount").setValue(distribution);
//    				row.getCell("projectName").setValue(projectname);
//    				row.getCell("projectId").setValue(projectid);
//    				
//    				//方式1  sql结果集转list
//    				IncomeConfirmEntryInfo ii = new IncomeConfirmEntryInfo();
//    				ii.setBizNumber(tenantContract);
//    				ii.setBizType(tenantBizType);
//    				ii.setTenant(customer);
//    				ii.setIncomeType((incomeType) incomeTypes.get(incometype));
//    				ii.setConfirmAmount(new BigDecimal(distribution));
//    				ii.setProjectName(projectname);
//    				ii.setProjectId(projectid);
//    				
//    				list.add(ii);
//    				
//    				
//    				//方式2 
//    				
//    				Map rowData = new HashMap();
//
//    	            for (int i = 1; i <= columnCount; i++) {
//
//    	                rowData.put(md.getColumnName(i), rs.getObject(i));
//
//    	            }
//
//    	            list.add(rowData);
//    			}
//    			
//    			System.out.println(list);
//    			
//    			MultiThreadUtils<IncomeConfirmEntryInfo> threadUtils = MultiThreadUtils.newInstance(20);
//    			ITask<ResultBean<String>, IncomeConfirmEntryInfo> task = new incomeConfirmTask();
//    			ResultBean<List<ResultBean<String>>> resultBean = threadUtils.execute(list, null, task);
//    			
//    	        }  
//    	        
//    			prmtcompany.setValue(companyInfo);
//    			prmtperiod.setValue(currentPeriod);
//
    		}    			
    			String[]  columns={"bizNumber"};
    			setMergeColumn(this.kdtEntrys, columns);
    			setTableToSumField();
    }
    
	
    //合并单元格
    public static void setMergeColumn(KDTable table, String columns[])
    {
        table.checkParsed();
        table.gerGroupManager().setGroup(true);
        table.getMergeManager().setMergeMode(KDTMergeManager.GROUP_MERGE);
        table.getGroupManager().group();
        for(int i = 0; i < columns.length; i++)
        {
            table.getColumn(columns[i]).setGroup(true);
            table.getColumn(columns[i]).setMergeable(true);
        }
    }
    //合计
    @Override
    protected void setTableToSumField() {
    	super.setTableToSumField();
    	//setTableToSumField(kdtEntrys, new String[] {"confirmAmount"});//数组中传入要统计的列
    	FootSumUtil.apendFootRow(kdtEntrys, new String[] {"confirmAmount"});
    }
    
    @Override
    public void actionSave_actionPerformed(ActionEvent e) throws Exception {
    	super.actionSave_actionPerformed(e);
    }

    @Override
    public boolean checkBeforeWindowClosing() {
    	return true;
    }
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.IncomeConfirmFactory.getRemoteInstance();
    }

    /**
     * output createNewDetailData method
     */
    protected IObjectValue createNewDetailData(KDTable table)
    {
		
        return null;
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.IncomeConfirmInfo objectValue = new com.kingdee.eas.custom.bills.IncomeConfirmInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}