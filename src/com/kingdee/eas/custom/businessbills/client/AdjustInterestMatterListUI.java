/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import javax.swing.JLabel;

import org.apache.log4j.Logger;
import org.mozilla.javascript.edu.emory.mathcs.backport.java.util.Arrays;



import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.event.KDTDataRequestEvent;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.BizPeriodMaintainFacadeFactory;
import com.kingdee.eas.custom.bills.IncomeLogCollection;
import com.kingdee.eas.custom.bills.IncomeLogFactory;
import com.kingdee.eas.custom.bills.IncomeLogInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterCollection;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterFactory;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo;
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.IncomeDisClientUtil;
import com.kingdee.eas.custom.businessbills.IncomeDisUtil;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRCollection;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRCollection;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.custom.util.IncomeDisUtilNew;
import com.kingdee.eas.custom.util.incomeDis.IncomeDisUtilEx;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class AdjustInterestMatterListUI extends AbstractAdjustInterestMatterListUI
{

	private static final Logger logger = CoreUIObject.getLogger(AdjustInterestMatterListUI.class);
	KDWorkButton btnGenerateProVoucher = new KDWorkButton();
	KDWorkButton btnCalIncome = new KDWorkButton();
	/**
	 * output class constructor
	 */
	@Override
	protected String getEditUIModal() {
		//return super.getEditUIModal();
		return "com.kingdee.eas.base.uiframe.client.UINewTabFactory";
	}
	public AdjustInterestMatterListUI() throws Exception
	{
		super();
		KDBatchExe.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		KDBatchExe.setVisible(false);
		KDBatchExe.setEnabled(false);
		btnGenerateProVoucher.setVisible(true);
		btnGenerateProVoucher.setEnabled(true);
		btnGenerateProVoucher.setName("btnGenerateProVoucher");
		btnGenerateProVoucher.setText("生成预制证");
		btnGenerateProVoucher.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnGenerateProVoucher.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("生成预制证");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在生成预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
						for (int i = 0; i < selectedIdValues.size(); i++) {
							String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(selectedIdValues.get(i).toString(),"Eleasing_BizChage_AdjustInterestMatter",null);
							if (generateVoucherTemp.length() > 0) {
								errorMsg.append(generateVoucherTemp);
							}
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
		
		
		
		
		btnCalIncome.setVisible(true);
		btnCalIncome.setEnabled(true);
		btnCalIncome.setName("btnCalIncome");
		btnCalIncome.setText("重算收入分布");
		btnCalIncome.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnCalIncome.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				//选择的单据元素
				checkSelected();
				ArrayList<?> selectedIdValues = getSelectedIdValues();
				AdjustInterestMatterCollection ac=new AdjustInterestMatterCollection();
				HashSet<String> flowidset=new HashSet<String>();
				String showList="";
				AdjustInterestMatterInfo ai = null;
				for (int i = 0; i < selectedIdValues.size(); i++) {
					try{
                   ai = AdjustInterestMatterFactory.getRemoteInstance().getAdjustInterestMatterInfo(new ObjectUuidPK(BOSUuid.read(selectedIdValues.get(i).toString())));
				  if(!flowidset.contains(ai.getFlowUnid())){
                     if(showList==""){
                    	 showList=ai.getFlowUnid();
                     }
                     else{
                    	 showList+=(","+ai.getFlowUnid());
                     }				  
					  flowidset.add(ai.getFlowUnid());
				  }
				  ac.add(ai);
					}catch(Exception ee){}
				}
				int rs=MsgBox.showConfirm2("是否确认重新计算以下调息流程号关联合同的收入分布？("+showList+")");
				if(rs==0){
					final AdjustInterestMatterCollection acc=ac;
				final LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("计算收入分布");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在重算所选调息单关联合同的收入分布......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						StringBuffer errorMsg = new StringBuffer();
						//HashSet<String> idSet=new HashSet<String>();//记录算过的，防止重复计算
					    //ExecutorService executor  = Executors.newCachedThreadPool(); 
						
						IncomeDisUtilEx util=new IncomeDisUtilEx(null);
						TenantContractCollection contracts= null;
						StringBuilder sb = new StringBuilder();
						ITenantContract instance = TenantContractFactory.getRemoteInstance();
						TenantContractInfo contract = null;
					    for(int i=0;i<acc.size();i++){
					    	sb.setLength(0);
					    	sb.append(acc.get(i).getFlowUnid()).append("_").append(acc.get(i).getId());
                    	    try{
                    	    contract = instance.getTenantContractInfo(new ObjectUuidPK(acc.get(i).getContractNo().getId()));
                			//dialog.setTitle("计算进度("+(i+1)+"/"+acc.size()+")");
                		    contracts.add(contract);
                		    util.addData(sb.insert(0, "调息单").toString(), contracts);
                		    System.out.println("正在处理第" + (i + 1) + "个合同");
                			/*
                			if(idSet.contains(acc.get(i).getContractNo().getId().toString())){
                				IncomeLogInfo incomeLogInfo = new IncomeLogInfo();
                				IncomeLogCollection collection = IncomeLogFactory.getRemoteInstance().getIncomeLogCollection("where biznumberid = '"+contract.getId()+"' and isNotDispose = 0");
                				if(collection.size()>0){
                					incomeLogInfo = collection.get(0);
                				}
                				incomeLogInfo.setDescription("调息单"+acBillNumber+"关联合同本批次已重算，跳过");
                			    incomeLogInfo.setExceptionMsg("");
                				incomeLogInfo.setNumber(contract.getNumber());
                				incomeLogInfo.setBizNumberId(contract.getId().toString());
                				incomeLogInfo.setIsNotDispose(true);
                				incomeLogInfo.setBizDate(new Date());
                				IObjectPK pk = IncomeLogFactory.getRemoteInstance().save(incomeLogInfo);            				
                				continue;
                			}
                			else{
                				idSet.add(acc.get(i).getContractNo().getId().toString());
                			}
                			((JLabel)dialog.getContentPane().getComponent(1)).setText("正在重算租赁合同("+contract.getNumber()+")的收入分布......"); 
                			calOneIncomeDisByThread(executor,acBillNumber,contract);
                			//calOneIncomeDis(acBillNumber,contract);
                    	    */
                    	    }catch(Exception e){
                    	    	errorMsg.append(e.getMessage());
                    	    }
                       }
					    String rs= util.doIncomeDisAndCreateLog();
					    errorMsg.append(rs);
                       // executor.shutdown();
                       // executor.awaitTermination(acc.size()*10, TimeUnit.SECONDS);
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分调息单关联合同计算收入分布失败，请查看详细信息！", isSuccess.toString(), 5);
						}else{
							//更新
							SelectorItemCollection sic = new SelectorItemCollection();
					        sic.add(new SelectorItemInfo("number"));
					        for(int i=0;i<acc.size();i++){
					        	AdjustInterestMatterInfo txd = acc.get(i);
					        	txd.setNumber("已重算0321");
				                AdjustInterestMatterFactory.getRemoteInstance().updatePartial(txd, sic);
					        }
							MsgBox.showInfo("重算收入分布完成！");
							try
				            {
				                refreshList();
				            }
				            catch(Exception e1)
				            {
				                e1.printStackTrace();
				            }
						}
					}
					
					
				});
				dialog.show();
			}
			}
		});
		
	}
	
	public void calOneIncomeDisByThread(ExecutorService executor,final String acBillNumber,final TenantContractInfo contract){
		executor.submit(new Runnable(){
			@Override
			public void run() {
				try{
				calOneIncomeDis(acBillNumber,contract);
				}catch(Exception e){
					throw new RuntimeException(e.getMessage());
				}
			}});
	}
		
	
	public void calOneIncomeDis(String acBillNumber,TenantContractInfo contract)throws Exception{
		
		//更新字段
		SelectorItemCollection sc=new SelectorItemCollection();
		sc.add("bizDate");
		sc.add("description");
		sc.add("exceptionMsg");
		sc.add("isNotDispose");
		
		//开始执行收入分布计算
		//先记录日志
		IncomeLogInfo incomeLogInfo = new IncomeLogInfo();
		IncomeLogCollection collection = IncomeLogFactory.getRemoteInstance().getIncomeLogCollection("where biznumberid = '"+contract.getId()+"' and isNotDispose = 0");
		if(collection.size()>0){
			incomeLogInfo = collection.get(0);
		}
		incomeLogInfo.setDescription("调息单"+acBillNumber+"发起收入分布计算中");
	    incomeLogInfo.setExceptionMsg("");
		incomeLogInfo.setNumber(contract.getNumber());
		incomeLogInfo.setBizNumberId(contract.getId().toString());
		incomeLogInfo.setIsNotDispose(true);
		incomeLogInfo.setBizDate(new Date());
		IObjectPK pk = IncomeLogFactory.getRemoteInstance().save(incomeLogInfo);
		
		try{
		//长时间的计算        	
			IncomeDisUtilNew util=new IncomeDisUtilNew(null,contract);	
		    util.incomeCount();
			//IncomeDisClientUtil.incomeCount(contract);
		long spentTime=new Date().getTime()-incomeLogInfo.getBizDate().getTime();
		String spentStr= (spentTime/60000)+"分"+ ((spentTime%60000)/1000)+"秒"+(spentTime%1000)+"毫秒";
		incomeLogInfo=IncomeLogFactory.getRemoteInstance().getIncomeLogInfo(pk);
		incomeLogInfo.setBizDate(new Date());
		incomeLogInfo.setDescription("调息单"+acBillNumber+"发起收入分布计算完成，耗时"+spentStr);
		incomeLogInfo.setExceptionMsg("");
		IncomeLogFactory.getRemoteInstance().updatePartial(incomeLogInfo, sc);
		
	}catch(Exception e) {
		try {
			Writer result = new StringWriter();
			PrintWriter print = new PrintWriter(result);
			e.printStackTrace(print);
			long spentTime=new Date().getTime()-incomeLogInfo.getBizDate().getTime();
			String spentStr= (spentTime/60000)+"分"+ ((spentTime%60000)/1000)+"秒"+(spentTime%1000)+"毫秒";
			//数据库字段类型需要注意（varchar(max)）
			incomeLogInfo.setExceptionMsg(result.toString());
			incomeLogInfo.setNumber(contract.getNumber());
			incomeLogInfo.setBizNumberId(contract.getId().toString());
			incomeLogInfo.setDescription("调息单"+acBillNumber+"发起收入分布计算出错，耗时"+spentStr);
			incomeLogInfo.setIsNotDispose(false);
			result.close();
			print.close();
			IncomeLogFactory.getRemoteInstance().updatePartial(incomeLogInfo, sc);
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		throw new Exception(e.getMessage());
	}
		
	}
	
	
	
	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		actionAddNew.setVisible(false);
		actionEdit.setVisible(false);
		//actionRemove.setVisible(false);
		actionView.setVisible(false);
		this.actionAttachment.setVisible(false);
		this.actionAuditResult.setVisible(false);
		//this.tblMain.getGroupManager().setGroup(false);
		this.tblMain.getColumn("flowBatch").setGroup(true);
		this.tblMain.getColumn("flowBatch").setMergeable(true);
		this.tblMain.getColumn("flowUnid").setGroup(true);
		this.tblMain.getColumn("flowUnid").setMergeable(true);
		//刷新记录
		AdjustInterestMatterCollection ac = AdjustInterestMatterFactory.getRemoteInstance().getAdjustInterestMatterCollection("where (flowBatch is null or flowBatch = '') and (flowUnid is null or flowUnid = '')");
		for (int i = 0; i < ac.size(); i++) {
			AdjustInterestMatterInfo ai = ac.get(i);
    		//查询调息执行情况
        	ImplementationLPRCollection ilprc = ImplementationLPRFactory.getRemoteInstance().getImplementationLPRCollection("where adjustBill.id = '"+ai.getId().toString()+"'");
    		if(ilprc.size() > 0){
    			ImplementationLPRInfo ilpri = ilprc.get(0);
    			//调息流程号
    			String flowUnid = ilpri.getFlowUnid();
    			//所属批次号
    			String currentBatch = ilpri.getCurrentBatch()+"";
    			//更新
    			ai.setFlowUnid(flowUnid);
    			ai.setFlowBatch(currentBatch);
    			AdjustInterestMatterFactory.getRemoteInstance().update(new ObjectUuidPK(ai.getId()), ai);
    			System.out.println(">>>第"+i+"条调息记录流水号，批次刷新成功...<<<");
    		}
		}
		KDBatchExe.setVisible(false);
		KDBatchExe.setEnabled(false);
	}

    /**
     * 根据合同编号、收入类型和期间排序
     */
    @Override
    protected void beforeExcutQuery(EntityViewInfo ev) {
    	SorterItemCollection sortCol = new SorterItemCollection();
    	SorterItemInfo sort1 = new SorterItemInfo("createTime");		
    	sort1.setSortType(SortType.DESCEND);	
    	SorterItemInfo sort2 = new SorterItemInfo("contractNo.number");		
    	sort2.setSortType(SortType.DESCEND);	
    	SorterItemInfo sort3 = new SorterItemInfo("entrys.befIssue");		
    	sort3.setSortType(SortType.ASCEND);
    	sortCol.add(sort1);
    	sortCol.add(sort2);
    	sortCol.add(sort3);
    	ev.setSorter(sortCol);
    	super.beforeExcutQuery(ev);
    }
    
	@Override
	protected FilterInfo getDefaultFilterForQuery() {
		FilterInfo filter = new FilterInfo();
		CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
		String id=companyFI.getId().toString();
		String longName = companyFI.getLongNumber().toString()+"%";
		//是否是虚体 
		//是：true 否：false 
		if(!companyFI.isIsBizUnit()){
			filter.getFilterItems().add(new FilterItemInfo("CU.longNumber" ,longName , CompareType.LIKE));
		}else{
			filter.getFilterItems().add(new FilterItemInfo("CU.id" ,id , CompareType.EQUALS));
		}
		return filter;
		//      	return super.getDefaultFilterForQuery();
	}


	/**
	 * 初始化工具菜单栏
	 */
	@Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnGenerateProVoucher);
		this.toolBar.add(btnCalIncome);
	}

	@Override
	protected void afterTableFillData(KDTDataRequestEvent e) {
		super.afterTableFillData(e);
		//this.tblMain.checkParsed();
		//FootSumUtil.apendFootRow(this.tblMain, new String[]{"entrys.rentDifferences","entrys.intDifferences","entrys.taxDifferences"});
	}

    @Override
    protected boolean isFootVisible() {
    	return true;
    }
    
    /**
     * 调息确认
     */
    @Override
    protected void KDBatchExe_actionPerformed(ActionEvent e) throws Exception {
    	int confirm = MsgBox.showConfirm2("是否对所选中的记录相关联同一流程号的记录进行确认调息？");
    	if(confirm == 0){
    		/**
        	 * Update：
        	 * 		2021-02-24
        	 * 		通过选择单据的流程号的所有调息单的确认
        	 * 		Weishengli
        	 */
        	//选择的单据元素
    		checkSelected();
    		//错误信息承接
    		StringBuffer errorSb = new StringBuffer("");
    		//选择的ID
    		ArrayList<?> selectedIdValues = getSelectedIdValues();
    		//流水号提示拼接
    		StringBuffer flowUnids = new StringBuffer("");
    		//上一个流水号：屏蔽重复执行
        	String lastFlowUnid = "";
    		for (int m = 0; m < selectedIdValues.size(); m++) {
    			//查询条件：ID+未确认
    			//AdjustInterestMatterCollection ac = AdjustInterestMatterFactory.getRemoteInstance().getAdjustInterestMatterCollection("where id = '"+selectedIdValues.get(m)+"' ischange = 0 and  contractNum is null or contractNum = ''");
    			AdjustInterestMatterCollection ac = AdjustInterestMatterFactory.getRemoteInstance().getAdjustInterestMatterCollection("where id = '"+selectedIdValues.get(m)+"'");
    			for (int i = 0; i < ac.size(); i++) {
    	    		AdjustInterestMatterInfo ai = ac.get(i);
    	    		//查询调息执行情况
    	        	ImplementationLPRCollection ilprc = ImplementationLPRFactory.getRemoteInstance().getImplementationLPRCollection("where adjustBill.id = '"+ai.getId().toString()+"'");
    	    		if(ilprc.size() > 0){
    	    			ImplementationLPRInfo ilpri = ilprc.get(0);
    	    			//调息流程号
    	    			String flowUnid = ilpri.getFlowUnid();
    	    			//如果所选记录关联的上一流水号与当前记录一直，则跳过
    	    			if(!"".equals(lastFlowUnid) && lastFlowUnid.equals(flowUnid)){
    	    				continue;
    	    			}
    	    			//缺项检查
    	    			errorSb = checkLoseMsg(errorSb, ilpri);
    	    			//调息流程流水号关联的执行情况表
    	    			ImplementationLPRCollection ilprcs = ImplementationLPRFactory.getRemoteInstance().getImplementationLPRCollection("where flowUnid = '"+flowUnid+"'");
    	    			//判断是否已经全部确认
    	    			boolean isAllSure = true;
    	    			for (int o = 0; o < ilprcs.size(); o++) {
    	    				if(ilprcs.get(o).getAdjustBill() != null){
    	    					AdjustInterestMatterCollection acs = AdjustInterestMatterFactory.getRemoteInstance().getAdjustInterestMatterCollection("where id = '"+ilprcs.get(o).getAdjustBill().getId()+"' and ischange = 0 and  contractNum is null or contractNum = ''");
    	    					for (int p = 0; p < acs.size(); p++) {
    	    						isAllSure = false;
    	    						AdjustInterestMatterInfo aimi = acs.get(p);
    	    						aimi.setContractNum("已确认");
    		    					AdjustInterestMatterFactory.getRemoteInstance().update(new ObjectUuidPK(aimi.getId()), aimi);
    	    					}
    	    				}
    	    			}
    	    			if(isAllSure){
    	    				MsgBox.showInfo("调息流水号【"+flowUnid+"】相关调息记录已全部被确认，无需重复确认！");
    	    			}else{
    	    				//流程号拼接
    	    				flowUnids.append("【").append(flowUnid).append("】");
    	    			}
    	    			lastFlowUnid = flowUnid;
    	    		}
    			}
    		}
        	//校验调息流程是否传输完成-是否漏项
        	MsgBox.showInfo("允许调息的流水号"+flowUnids.toString()+"相关调息记录确认成功，等待执行！");
    	}
    	super.KDBatchExe_actionPerformed(e);
    }
    
    /**
     * 流程缺项检查
     * @date 2021-02-24
     * @param errorSb 错误信息
     * @param ai 调息单
     * @param ilpri 调息执行情况
     * @return
     * @throws BOSException
     * @throws EASBizException
     */
	private StringBuffer checkLoseMsg(StringBuffer errorSb, ImplementationLPRInfo ilpri)throws BOSException, EASBizException {
		//查询调息汇总情况
		SummaryLPRCollection slprc = SummaryLPRFactory.getRemoteInstance().getSummaryLPRCollection("where flowUnid = '"+ilpri.getFlowUnid()+"'");
		if(slprc.size() > 0){
			//总批次数
			int allBatch = slprc.get(0).getAllBatch();
			//生成的数组
			int[] range = range(1,allBatch+1,1);
			//所传批次数组
			int[] temp = new int[slprc.size()];
			for (int j = 0; j < slprc.size(); j++) {
				temp[j] = slprc.get(j).getCurrentBatch();
			}
			//流程缺项检查
			for (int k = 0; k < range.length; k++) {
				//不包含，提示信息
				if(!contains(temp, range[k])){
					errorSb.append("流程：【"+ilpri.getFlowUnid()+"】所传批次中缺少第【"+range[k]+"】批，当前流程关联调息单不允许确认调息操作！");
					System.out.println("流程：【"+ilpri.getFlowUnid()+"】所传批次中缺少第【"+range[k]+"】批，当前流程关联调息单不允许确认调息操作！");
				}
			}
			//提示信息
			if(errorSb.length() > 0){
				//将提示信息更新至执行情况
				ilpri.setAdjustWrongMsg(errorSb.toString());
				//更新
				ImplementationLPRFactory.getRemoteInstance().update(new ObjectUuidPK(ilpri.getId().toString()), ilpri);
				//将提示置为空
				errorSb = new StringBuffer("");
			}
		}
		return errorSb;
	}
    
	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}

	/**
	 * output tblMain_tableClicked method
	 */
	protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception{
		if(e.getClickCount()>=2){
    		return;
    	}
		super.tblMain_tableClicked(e);
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception{
		return com.kingdee.eas.custom.businessbills.AdjustInterestMatterFactory.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData(){
		com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo objectValue = new com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo();
		return objectValue;
	}
	
	/**
	 * HUTOOL
	 * 生成一个数字列表<br>
	 * 自动判定正序反序
	 * @param includedStart 开始的数字（包含）
	 * @param excludedEnd   结束的数字（不包含）
	 * @param step          步进
	 * @return 数字列表
	 */
	public int[] range(int includedStart, int excludedEnd, int step) {
		if (includedStart > excludedEnd) {
			int tmp = includedStart;
			includedStart = excludedEnd;
			excludedEnd = tmp;
		}
		if (step <= 0) {
			step = 1;
		}
		int deviation = excludedEnd - includedStart;
		int length = deviation / step;
		if (deviation % step != 0) {
			length += 1;
		}
		int[] range = new int[length];
		for (int i = 0; i < length; i++) {
			range[i] = includedStart;
			includedStart += step;
		}
		return range;
	}
	/**
	 * HUTOOL
	 * 数组中元素未找到的下标，值为-1
	 */
	public final int INDEX_NOT_FOUND = -1;
	/**
	 * HUTOOL
	 * 返回数组中指定元素所在位置，未找到返回{@link #INDEX_NOT_FOUND}
	 * @param array 数组
	 * @param value 被检查的元素
	 * @return 数组中指定元素所在位置，未找到返回{@link #INDEX_NOT_FOUND}
	 * @since 3.0.7
	 */
	public  int indexOf(int[] array, int value) {
		if (null != array) {
			for (int i = 0; i < array.length; i++) {
				if (value == array[i]) {
					return i;
				}
			}
		}
		return INDEX_NOT_FOUND;
	}
	/**
	 * 数组中是否包含元素
	 *
	 * @param array 数组
	 * @param value 被检查的元素
	 * @return 是否包含
	 * @since 3.0.7
	 */
	public boolean contains(int[] array, int value) {
		return indexOf(array, value) > INDEX_NOT_FOUND;
	}
}