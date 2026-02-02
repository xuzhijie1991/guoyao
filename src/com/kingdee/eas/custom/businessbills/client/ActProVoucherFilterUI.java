/**
 * 预制证自定义查询界面
 * @author weishengli
 * @date 2019.09.09
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.swing.KDButtonGroup;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemCollection;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.account.client.AccountPromptBox;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.framework.SystemEnum;

/**
 * 预制证自定义查询界面UI
 */
public class ActProVoucherFilterUI extends AbstractActProVoucherFilterUI
{
    /**
	 * 序列化串号
	 */
	private static final long serialVersionUID = 5443885656196506150L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(ActProVoucherFilterUI.class);
    //日期格式化对象
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
	//单选组
	KDButtonGroup buttonGroup = new KDButtonGroup();
    /**
     * UI构造
     */
    public ActProVoucherFilterUI() throws Exception
    {
        super();
        buttonGroup.add(radioShowCase1);
        buttonGroup.add(radioShowCase2);
        buttonGroup.add(radioShowCase3);
    }

    /**
     * 字段存储
     */
    public void storeFields()
    {
        super.storeFields();
    }
    
    /**
     * 界面重载
     */
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	//容器不显示
    	kDPanel1.setVisible(false);
    	//时间置空
    	this.dpVoucherDateStart.setValue(null);
    	this.dpVoucherDateEnd.setValue(null);
    	this.comStatus.setSelectedIndex(1);
    	//虚体
    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
		if(!companyFI.isIsBizUnit()){
			this.isNotCurrentPeriod.setVisible(false);
		}else{
			this.isNotCurrentPeriod.setVisible(true);
		}
		//会计科目树状显示
		makeAccountF7(this.kDBpAccountView,this,false);
		//添加值改变事件
		this.showDtail.addChangeListener(new ChangeListener(){
			@Override
			public void stateChanged(ChangeEvent e) {
				boolean isShowAccount = showDtail.getSelected()== 16 ? false: true;
				if(isShowAccount){
					kDBpAccountView.setEnabled(false);
				}else{
					kDBpAccountView.setEnabled(true);
				}
			}
		});
		
		this.bizType.addItems(new Object[]{"全部","租赁","保理"});
		this.bizType.addItemListener(new ItemListener(){
			@Override
			public void itemStateChanged(ItemEvent e) {
				bizTypeItemEvent(e);
			}
		});
    }
    
    private void bizTypeItemEvent(ItemEvent e) {
    	this.bizSubType.removeAllItems();
    	if("租赁".equals(e.getItem())) {
    		this.bizSubType.addItems(new Object[]{
    				"全部","预收核销","项目收款","红冲","投放","变更","起租","收入确认","调息","网银退款"
    		});
    	} else if("保理".equals(e.getItem())) {
    		this.bizSubType.addItems(new Object[]{
    				"全部","预收核销","项目收款","红冲","投放","变更","起租","收入确认"
    		});
    	} else {
    		this.bizSubType.addItems(new Object[]{
    				"全部"
    		});
    	}
    }
    
    /**
     * 重置过滤条件
     */
	@Override
    public FilterInfo getFilterInfo() {
		//添加定位索引
		int conditionIndex = 0;
		//查询条件对应
		StringBuffer markingStr = new StringBuffer("");
    	//事项
    	String eventStr = this.txtEvent.getText();
    	//单据状态
    	voucherState status = (voucherState)this.comStatus.getSelectedItem();
    	//公司简称
    	CompanyOrgUnitInfo company = (CompanyOrgUnitInfo)this.pmtSimpleCompanyName.getValue();
    	//合同编号
    	String contractNumber = this.txtContractNumber.getText();
    	//开始时间
    	Date startDate=(Date) this.dpVoucherDateStart.getValue();
    	//截至时间
    	Date endDate=(Date) this.dpVoucherDateEnd.getValue();
    	//非当前会计期
    	boolean isNotCurrentPeriod = this.isNotCurrentPeriod.getSelected()== 16 ? false: true;
    	//只显示基本信息2019.11.04
    	boolean isShowDetial = this.showDtail.getSelected()== 16 ? false: true;
    	//单选框·是否作废·删除标记弃用
    	//int value = buttonGroup.getValue();
    	//包含会计科目
    	AccountViewInfo includeAccount = (AccountViewInfo) this.kDBpAccountView.getValue();
    	//过滤对象
    	FilterInfo filter = new FilterInfo();
    	//添加过滤条件
    	if(eventStr!=null&&!eventStr.equals("")){
    		filter.getFilterItems().add(new FilterItemInfo("event","%"+eventStr+"%",CompareType.LIKE));//事项·类似·模糊查询
    		markingStr.append("#"+conditionIndex);
    		conditionIndex++;
    	}
    	if(status!=null && !"3".equals(status.getValue()) ){
    		filter.getFilterItems().add(new FilterItemInfo("voucherState",status.getValue(),CompareType.EQUALS));//单据状态
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" AND #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	if(company!=null){
    		filter.getFilterItems().add(new FilterItemInfo("company.number",company.getNumber(),CompareType.EQUALS));//公司简称过滤
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" AND #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	if(contractNumber!=null&&!contractNumber.equals("")){
    		filter.getFilterItems().add(new FilterItemInfo("number","%"+contractNumber+"%",CompareType.LIKE));//合同编号·类似·模糊查询
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" AND #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	if(startDate!=null){
    		filter.getFilterItems().add(new FilterItemInfo("voucherDate",startDate,CompareType.GREATER_EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" AND #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	if(endDate!=null){
    		Calendar calendar = Calendar.getInstance();
    		calendar.setTime(endDate);
    		calendar.add(calendar.HOUR_OF_DAY, 23);
    		calendar.add(Calendar.MINUTE, 59);
    		calendar.add(calendar .SECOND,59);
    		filter.getFilterItems().add(new FilterItemInfo("voucherDate", calendar.getTime(), CompareType.LESS_EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" AND #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	if(isNotCurrentPeriod){
    		//获取当前会计期间
    		try {
				PeriodInfo currentPeriod = getCurrentPeriod();				
				Date beginDate = currentPeriod.getBeginDate();
				Date finishDate = currentPeriod.getEndDate();	
				Date parseFinishDate = sdf.parse(sdf.format(finishDate).replaceAll("12:00:00", "23:59:59"));
				filter.getFilterItems().add(new FilterItemInfo("voucherDate",beginDate,CompareType.LESS));
				filter.getFilterItems().add(new FilterItemInfo("voucherDate",parseFinishDate,CompareType.GREATER));
				if(conditionIndex == 0){
					markingStr.append("("+("#"+conditionIndex+" or #"+(conditionIndex+1))+")");
	    		}else{
	    			markingStr.append(" AND ("+("#"+conditionIndex+" or #"+(conditionIndex+1))+")");
	    		}
				//条件数递增
				conditionIndex = conditionIndex+2;
			} catch (Exception e) {
				e.printStackTrace();
			}
    	}
    	/***删除标记弃用20191104****/
    	/*if (0 == value) {
    		//仅显示未作废
    		filter.getFilterItems().add(new FilterItemInfo("isDelete",0,CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("isDelete",null,CompareType.EQUALS));
			if(conditionIndex == 0){
				markingStr.append("(#"+conditionIndex+" or #"+(conditionIndex+1)+")");
    		}else{
    			markingStr.append(" AND (#"+conditionIndex+" or #"+(conditionIndex+1)+")");
    		}
			//条件数递增
			conditionIndex = conditionIndex+2;
		}else if(1 == value){
			//仅显示作废
    		filter.getFilterItems().add(new FilterItemInfo("isDelete",1,CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" AND #"+conditionIndex);
    		}
    		conditionIndex ++;
		}*///都显示、不进行过滤
    	//包含会计科目
    	if(includeAccount != null){
    		filter.getFilterItems().add(new FilterItemInfo("id in (SELECT fparentid from CT_BUS_ActProVoucherEntry  where cfaccountid = '"+includeAccount.getId().toString()+"')"));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" AND #"+conditionIndex);
    		}
    		conditionIndex ++;
    	}
    	//只显示基本信息(用ID不为空标记，不影响正常查询)
    	if(isShowDetial){
    		filter.getFilterItems().add(new FilterItemInfo("id",null,CompareType.NOTEMPTY));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" AND #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	
    	if(this.bizType.getSelectedIndex() != 0){
    		if("租赁".equals(this.bizType.getSelectedItem())) {
    			filter.getFilterItems().add(new FilterItemInfo("event","%保理%",CompareType.NOTLIKE));//事项·类似·模糊查询
    			if(conditionIndex == 0){
        			markingStr.append("#"+conditionIndex);
        		}else{
        			markingStr.append(" AND #"+conditionIndex);
        		}
    			conditionIndex++;
    			//
    			if(this.bizSubType.getSelectedIndex() != 0) {
        			filter.getFilterItems().add(new FilterItemInfo("event","%"+this.bizSubType.getSelectedItem()+"%",CompareType.LIKE));//事项·类似·模糊查询
            		if(conditionIndex == 0){
            			markingStr.append("#"+conditionIndex);
            		}else{
            			markingStr.append(" AND #"+conditionIndex);
            		}
            		conditionIndex++;
            		if("项目收款".equals(this.bizSubType.getSelectedItem())){
    					filter.getFilterItems().add(new FilterItemInfo("event","%红冲%",CompareType.NOTLIKE));//有单独的红冲选项,收款凭证不包含红冲
    					if(conditionIndex == 0){
                			markingStr.append("#"+conditionIndex);
                		}else{
                			markingStr.append(" AND #"+conditionIndex);
                		}
            		}
        		}
    		} else if("保理".equals(this.bizType.getSelectedItem())) {
    			filter.getFilterItems().add(new FilterItemInfo("event","%保理%",CompareType.LIKE));//事项·类似·模糊查询
        		if(conditionIndex == 0){
        			markingStr.append("#"+conditionIndex);
        		}else{
        			markingStr.append(" AND #"+conditionIndex);
        		}
        		conditionIndex++;
        		//
        		if(this.bizSubType.getSelectedIndex() != 0) {
        			filter.getFilterItems().add(new FilterItemInfo("event","%"+this.bizSubType.getSelectedItem()+"%",CompareType.LIKE));//事项·类似·模糊查询
            		if(conditionIndex == 0){
            			markingStr.append("#"+conditionIndex);
            		}else{
            			markingStr.append(" AND #"+conditionIndex);
            		}
            		conditionIndex++;
            		if("项目收款".equals(this.bizSubType.getSelectedItem())){
    					filter.getFilterItems().add(new FilterItemInfo("event","%红冲%",CompareType.NOTLIKE));//有单独的红冲选项,收款凭证不包含红冲
    					if(conditionIndex == 0){
                			markingStr.append("#"+conditionIndex);
                		}else{
                			markingStr.append(" AND #"+conditionIndex);
                		}
            		}
        		}
    		}
    	}
    	
    	filter.setMaskString(markingStr.toString());
    	logger.info("查询条件为："+filter.toSql());
    	return filter;
    }
	
    /**
     * 重置排序条件
     */
    @Override
    public SorterItemCollection getSorterItems() {
    	//父级排序器
    	SorterItemCollection sorter = super.getSorterItems();
    	//是否以凭证日期倒序排序
    	boolean orderByDateDesc = this.orderByDateDesc.getSelected()== 16 ? false: true;
    	if (sorter != null) {
    		//是否日期倒序排序
    		if (orderByDateDesc) {
    			SorterItemInfo itemInfo = new SorterItemInfo("voucherDate");
    			itemInfo.setSortType(SortType.DESCEND);
    			sorter.add(itemInfo);
			}
		}
    	//以id和seq排序
    	/*if(sorter != null){
    		SorterItemInfo itemInfo2 = new SorterItemInfo("id");
    		itemInfo2.setSortType(SortType.ASCEND);
    		sorter.add(itemInfo2 );
    		SorterItemInfo itemInfo = new SorterItemInfo("entrys.seq");
			itemInfo.setSortType(SortType.ASCEND);
			sorter.add(itemInfo);
    	}*/
    	return sorter;
    }
    /**
     * 获取当前会计期间
     * @return
     * @throws BOSException
     * @throws EASBizException
     */
	private PeriodInfo getCurrentPeriod() throws BOSException, EASBizException {
		CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
    	ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();//系统控制
    	String oql = " where company='"+companyInfo.getId()+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
    	PeriodInfo currentPeriod = null;
    	if (iSSC.exists(oql)) {
    		SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
    		if (ssc != null) {
    			currentPeriod = ssc.getCurrentPeriod();
    			if (currentPeriod != null) {
    				currentPeriod = PeriodFactory.getRemoteInstance().getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));
    				logger.info("→当前为：会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"!");
    			}
    		}
    	}	
		return currentPeriod;
	}
	
	/*会计科目F7过滤*/
	public static void makeAccountF7(KDBizPromptBox bizPrompt,CoreUIObject coreui, boolean isProfitCenter) {
	            CompanyOrgUnitInfo company = SysContext.getSysContext().getCurrentFIUnit();
	            try {
	                  company = GlUtils.getCompanyById(company.getId().toString());
	            } catch (EASBizException e) {
	                  logger.error(e.getMessage());
	            } catch (BOSException e) {
	                  logger.error(e.getMessage());
	            }
	            FilterInfo filter = new FilterInfo();
	            FilterItemCollection fic = filter.getFilterItems();
	            fic.add(new FilterItemInfo("companyID.id", company.getId().toString()));
	            if (company.getAccountTable() != null) {
	                  fic.add(new FilterItemInfo("accountTableID.id", company.getAccountTable().getId().toString()));
	                  if (isProfitCenter) {
	                        fic.add(new FilterItemInfo("IsProfitCenter", Boolean.TRUE));
	                        filter.setMaskString("#0 and #1 and #2");
	                  }else{
	                        filter.setMaskString("#0 and #1");
	                  }
	            } else {
	                  if (isProfitCenter) {
	                        fic.add(new FilterItemInfo("IsProfitCenter", Boolean.TRUE));
	                        filter.setMaskString("#0 and #1 ");
	                  }else{
	                        filter.setMaskString("#0");
	                  }
	            }
	            AccountPromptBox apb = new AccountPromptBox(coreui, company, filter,false, true);
	            EntityViewInfo myevi = new EntityViewInfo();
	            myevi.setFilter(filter);
	            bizPrompt.setSelector(apb);
	            bizPrompt.setEntityViewInfo(myevi);
	            bizPrompt.setEditable(true);
	            bizPrompt.setEditFormat("$number$");
	            bizPrompt.setDisplayFormat("$name$");
	            bizPrompt.setCommitFormat("$number$");
	            bizPrompt.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
	            SelectorItemCollection sc = new SelectorItemCollection();
	            sc.add(new SelectorItemInfo("*"));
	            sc.add(new SelectorItemInfo("CAA.*"));
	            bizPrompt.setSelectorCollection(sc);
	      }
}