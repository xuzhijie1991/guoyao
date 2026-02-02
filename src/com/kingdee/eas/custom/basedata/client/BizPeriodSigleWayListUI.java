/**
 * 业务期间
 */
package com.kingdee.eas.custom.basedata.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map.Entry;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.BizPeriodMaintainFacadeFactory;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayCollection;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayFactory;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayInfo;
import com.kingdee.eas.util.client.MsgBox;

/**
 * 业务期间ListUI
 */
public class BizPeriodSigleWayListUI extends AbstractBizPeriodSigleWayListUI
{
    /**
	 * 序列化标记
	 */
	private static final long serialVersionUID = 6295680333853224948L;
	private static final Logger logger = CoreUIObject.getLogger(BizPeriodSigleWayListUI.class);
    
    /**
     * UI构造
     */
    public BizPeriodSigleWayListUI() throws Exception
    {
        super();
    }
    
    /**
     * 界面重载
     */
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	bizPeriodInit.setEnabled(true);
    	bizPeriodManager.setEnabled(true);
    /*	EntityViewInfo mainQuery = getMainQuery();
    	FilterInfo filter = new FilterInfo();
    	if (filter != null) {
    		filter.getFilterItems().add(new FilterItemInfo("company.displayName",SysContext.getSysContext().getCurrentFIUnit().getName(),CompareType.EQUALS));
		}
    	mainQuery.setFilter(filter);*/
    }
    
    /**
     * 业务期间维护
     */
    @Override
    public void actionGenerateBizPeriod_actionPerformed(ActionEvent e) throws Exception {
    	//操作确认
    	int sureInitFlag = MsgBox.showConfirm2(null,"此功能为手动维护业务期间的是否关账和是否为当前业务期间，确认继续？");
    	if (0 == sureInitFlag) {
    		LongTimeDialog  dialog = new LongTimeDialog(new Frame());
			dialog.setTitle("业务期间维护");
			((JLabel)dialog.getContentPane().getComponent(1)).setText("正在进行业务期间维护......");
			dialog.setLongTimeTask(new ILongTimeTask() {
				public Object exec() throws Exception {
					//调用业务功能方法进行维护
		    		String errorMsg = BizPeriodMaintainFacadeFactory.getRemoteInstance().bizPeriodMaintain();
		            //返回
		            return errorMsg;
				}
				public void afterExec(Object obj) throws Exception {
					//返回的信息
					String errorMsg = (String) obj;
					if (errorMsg.length()>0) {
						MsgBox.showError(errorMsg);
					}else{
						MsgBox.showInfo("业务期间维护成功！");
					}
				}
			});
			dialog.show();
    	}
    	//界面刷新
    	super.refresh(e);
    }
    
    /**
     * 业务期间初始化（一次初始十年的数据：前5年后5年）
     */
    @Override
    public void actionInitBizPeriod_actionPerformed(ActionEvent e) throws Exception {
    	/*
    	 * 操作：
    	 * 0、判断是否已进行过初始化；
    	 * 	1、获取当前年份；
    	 * 	2、前推五年，后推五年，获取每年对应的月份并获取其对应的结束时间；
    	 * 3、给对应的业务期间对象赋值；
    	 */
    	BizPeriodSigleWayCollection bizPeriodCollection = BizPeriodSigleWayFactory.getRemoteInstance().getBizPeriodSigleWayCollection("where company = '"+SysContext.getSysContext().getCurrentFIUnit().getId()+"'");
    	if (bizPeriodCollection.size() >= 120) {//业务期间数量大于等于120，则已进行过初始化
    		MsgBox.showWarning("业务期间已进行过初始化，无需重复进行！");
		}else{
	    	//操作确认
	    	int sureInitFlag = MsgBox.showConfirm2(null,"是否确认进行业务期间初始化？");
	    	if (0 == sureInitFlag) {
	    		LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("业务期间初始化");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在进行业务期间初始化......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						// 日期对象
			            Calendar cale = Calendar.getInstance();  
			            //当前年
			            int year = cale.get(Calendar.YEAR);  
			            //前五年后五年
			            int[] beforeAndAfter5Year = {year-4,year-3,year-2,year-1,year,year+1,year+2,year+3,year+4,year+5};
			            for (int i = 0; i < beforeAndAfter5Year.length; i++) {
							HashMap<Integer, Date> allYearMonthLastDate = getAllYearMonthLastDate(beforeAndAfter5Year[i]);
							for (Entry<Integer, Date> entry : allYearMonthLastDate.entrySet()) {
								//对象封装
								BizPeriodSigleWayInfo initBizPeriodInfo = initBizPeriodInfo(beforeAndAfter5Year[i], entry.getKey(), entry.getValue());
								//数据库操作
								BizPeriodSigleWayFactory.getRemoteInstance().addnew(initBizPeriodInfo);
							}
						}
			            logger.info("→业务期间初始化成功，初始"+beforeAndAfter5Year[0]+"年~"+beforeAndAfter5Year[beforeAndAfter5Year.length-1]+"年的业务期间！");
			            //返回封装的数据
			            return beforeAndAfter5Year;
					}
					public void afterExec(Object obj) throws Exception {
						//返回的信息
						int[] beforeAndAfter5Year = (int[]) obj;
						 MsgBox.showInfo("业务期间初始化成功，初始"+beforeAndAfter5Year[0]+"年~"+beforeAndAfter5Year[beforeAndAfter5Year.length-1]+"年的业务期间！");
					}
				});
				dialog.show();
			}
		}
    	//界面刷新
    	super.refresh(e);
    }

    /**
     * 初始化业务期间对象
     * @param currentYear
     * @param monthLocal
     * @param lastDay
     * @return
     * @throws ParseException
     */
	private BizPeriodSigleWayInfo initBizPeriodInfo(int currentYear,Integer monthLocal, Date lastDay) throws ParseException {
		//日期格式化对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		//业务期间存放对象-初始化
		BizPeriodSigleWayInfo bpswi = new BizPeriodSigleWayInfo();
		//获取当前财务组织
		CompanyOrgUnitInfo currentFIUnit = SysContext.getSysContext().getCurrentFIUnit();
		CtrlUnitInfo currentCU = SysContext.getSysContext().getCurrentCtrlUnit();
		bpswi.setCU(currentCU);
		//期间年份
		bpswi.setPeriodYear(currentYear);
		//期间
		bpswi.setPeriodNumber(monthLocal.toString());
		//是否关账-默认为未关账
		bpswi.setIsClost(false);
		//是否为当前期间，默认为不是当前期间
		bpswi.setIsCurrentPeriod(false);
		//设置开始时间：当月1号
		bpswi.setStartTime(sdf.parse(currentYear+"-"+monthLocal+"-01"));
		//设置结束时间：当月最后一天
		bpswi.setEndTime(lastDay);
		//财务组织
		bpswi.setCompany(currentFIUnit);
		//期间描述信息
		bpswi.setDescription(currentYear+"年第"+monthLocal+"期");
		return bpswi;
	}
    
    /**
	 * 获取当前年份的所有月的最后一天
	 * @param currentYear
	 * @return
	 * @throws Exception
	 */
	public static HashMap<Integer, Date> getAllYearMonthLastDate(int currentYear) throws  Exception{
		// 日期对象
        Calendar cale = Calendar.getInstance();  
        //设置当前年
        cale.set(currentYear+1, 0, 0);
        //月份数据封装
        HashMap<Integer, Date> monthLastDay = new HashMap<Integer, Date>();
        //遍历月份(1~12)
        for (int i = 1; i <= 12; i++) {
        	//设置年月
        	cale.set(currentYear, i, 0);
            // 获取前月的最后一天  
            cale.add(Calendar.MONTH, 1);  
            cale.set(Calendar.DAY_OF_MONTH, 0);  
            monthLastDay.put(i, new java.sql.Date(cale.getTime().getTime()));
		}
        return monthLastDay;
	}
    
    /**
     * 字段存储
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * 业务接口
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.basedata.BizPeriodSigleWayFactory.getRemoteInstance();
    }

    /**
     * 创建新数据
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.basedata.BizPeriodSigleWayInfo objectValue = new com.kingdee.eas.custom.basedata.BizPeriodSigleWayInfo();
        return objectValue;
    }
}