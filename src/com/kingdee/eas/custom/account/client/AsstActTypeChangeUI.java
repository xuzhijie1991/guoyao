/**
 * output package name
 */
package com.kingdee.eas.custom.account.client;


import java.awt.Color;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JScrollPane;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectBlock;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectManager;
import com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTSelectListener;
import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.ctrl.swing.KDDialog;
import com.kingdee.bos.ctrl.swing.KDLayout;
import com.kingdee.bos.ctrl.swing.event.DataChangeEvent;
import com.kingdee.bos.ctrl.swing.event.DataChangeListener;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.framework.cache.CacheServiceFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.core.fi.gl.GLUtilPorcessFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.master.account.AccountFacadeFactory;
import com.kingdee.eas.basedata.master.account.AccountTableFactory;
import com.kingdee.eas.basedata.master.account.AccountTableInfo;
import com.kingdee.eas.basedata.master.account.AccountViewCollection;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.account.AccountViewParser;
import com.kingdee.eas.basedata.master.account.client.AccountPromptBox;
import com.kingdee.eas.basedata.master.account.client.FilterForAccountF7UI;
import com.kingdee.eas.basedata.master.auxacct.AsstAccountFactory;
import com.kingdee.eas.basedata.master.auxacct.AsstAccountInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActGroupDetailCollection;
import com.kingdee.eas.basedata.master.auxacct.AsstActGroupDetailInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.client.f7.NewCompanyF7;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class AsstActTypeChangeUI extends AbstractAsstActTypeChangeUI
{
    private static final Logger logger = CoreUIObject.getLogger(AsstActTypeChangeUI.class);
    
    private CompanyOrgUnitInfo company = null;
    
    private boolean isFirstOnload = true;
    
    private Set<String> acctNumberSet = new HashSet<String>();
    
    private Set<String> companyIdSet = new HashSet<String>();

	private Set<String> hashAccountIdSet = new HashSet<String>();
	
	private Set<String> txtAccountCodeSet = new HashSet<String>();
   
	private String oldTxtAcctCodeStr = "";
	
	private JScrollPane scrollPane = new JScrollPane();
    /**
     * output class constructor
     */
    public AsstActTypeChangeUI() throws Exception
    {
        super();
        
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.btnAccountDiscrete.setEnabled(true);
    	setCurrCompany(SysContext.getSysContext().getCurrentFIUnit());
    	
    	initAccountTable();
    	initCompanyF7();
    	initAccountF7();
    	
    	oldTxtAcctCodeStr = this.txtAcctCode.getText();
    		
    	initAssistTypeBizBox();
    	txtResult.setAutoscrolls(true);
		txtResult.setAutoAdjustCaret(true);
		txtResult.setSelectAllOnFocus(true);
		
		scrollPane.setBounds(new Rectangle(409, 112, 380, 480));
		scrollPane.setViewportView(txtResult);
		this.add(scrollPane, new KDLayout.Constraints(409, 112, 380, 480, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
		JScrollPane scrollAcct = new JScrollPane();
		scrollAcct.setBounds(new Rectangle(409, 112, 380, 480));
		scrollAcct.setViewportView(txtAcctCode);
		this.add(scrollAcct, new KDLayout.Constraints(10, 132, 388, 156, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM_SCALE | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
    }

	private void initAssistTypeBizBox() {
		this.kDTable1.checkParsed();
		kDTable1.getSelectManager().setSelectMode(KDTSelectManager.CELL_SELECT);
		KDBizPromptBox prmtdestAssistType = new KDBizPromptBox();
		prmtdestAssistType.setName("prmtAssistType");
		prmtdestAssistType.setVisible(true);
		prmtdestAssistType.setDisplayFormat("$name$");
		prmtdestAssistType.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.AsstAccountQuery");
		KDTDefaultCellEditor cellEditor = new KDTDefaultCellEditor(prmtdestAssistType);
		this.kDTable1.getColumn("destAssistType").setEditor(cellEditor);
		prmtdestAssistType.addDataChangeListener(new DataChangeListener(){

			@Override
			public void dataChanged(DataChangeEvent e) {
				destAssistType_DataChange(e);
			}
			
		});
		
		KDBizPromptBox prmtsrcAssistType = new KDBizPromptBox();
		prmtsrcAssistType.setName("prmtsrcAssistType");
		prmtsrcAssistType.setVisible(true);
		prmtsrcAssistType.setDisplayFormat("$name$");
		prmtsrcAssistType.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.AsstAccountQuery");
		KDTDefaultCellEditor cellEditor2 = new KDTDefaultCellEditor(prmtsrcAssistType);
		this.kDTable1.getColumn("srcAssistType").setEditor(cellEditor2);
		
		this.kDTable1.getColumn("srcAssistType").getStyleAttributes().setLocked(true);
	}

	protected void destAssistType_DataChange(DataChangeEvent e) {
		IRow row = KDTableUtil.getSelectedRow(kDTable1);
		if(e.getNewValue() != null){
			AsstAccountInfo srcAssistType = (AsstAccountInfo) row.getCell("srcAssistType").getValue();
			AsstAccountInfo destAssistType = (AsstAccountInfo) e.getNewValue();
			assistType_selectChange(srcAssistType,destAssistType,row);
		}else{
			kDTable2.removeRows();
		}
	}

	private void initAccountTable() throws BOSException {
		CoreBaseCollection acctTable = AccountTableFactory.getRemoteInstance().getCollection();
		this.cbAccountTable.setModel(new DefaultComboBoxModel(acctTable.toArray()));
	}

	private void initCompanyF7() {
//		NewCompanyF7 comF7 = new NewCompanyF7(this);
//		comF7.setMultiSelect(true);
//		comF7.setShowAssistantOrg(true);
//		comF7.setIsCUFilter(false);
//		comF7.setShowSub(true);
//		this.prmtCompany.setEditable(true);
//        this.prmtCompany.setEditFormat("$number$");
//        this.prmtCompany.setCommitFormat("$number$");
//        this.prmtCompany.setDisplayFormat("$number$");
//		this.prmtCompany.setSelector(comF7);
		
		NewCompanyF7 comF7 = new NewCompanyF7(this);
		comF7.setNeedAddOrgRange(false);
		comF7.setNeedConsiderFaultTree(false);
		comF7.setIsCUFilter(true, true);
		comF7.setMultiSelect(true);
		this.prmtCompany.setEditable(true);
        this.prmtCompany.setEditFormat("$number$");
        this.prmtCompany.setCommitFormat("$number$");
        this.prmtCompany.setDisplayFormat("$number$");
		this.prmtCompany.setSelector(comF7);
	}
	
	
	@Override
	public void actionConfirm_actionPerformed(ActionEvent e) throws Exception {
		if(prmtenablePeriod.getValue() == null){
//			MsgBox.showInfo("生效期间不能为空");
//			SysUtil.abort();
		}
		//锁定界面
		txtResult.setText("");
		new Thread(){
			@Override
			public void run() {
				try{
					int  height= 10 ;   
					Point p = new  Point();   
					lockUI(false);
//					PeriodInfo enablePeriod = (PeriodInfo) prmtenablePeriod.getValue();
					//根据公司的长编码 先变更最下级组织 一级一家组织修改
					Map map = getCompanyMap();
					int maxCompanyLevel = (Integer) map.get("maxLevel");
					Map<Integer,Set<String>> companyMap = (Map<Integer, Set<String>>) map.get("companyMap");
					//封装科目 从下级科目开始变更
					Map accountMap = getAccountMap();
					int maxAccountLevel = (Integer) accountMap.get("maxLevel");
					int flgMaxAcctLevel = maxAccountLevel;
					Map<Integer,Set<String>> acctCodeMap = (Map<Integer, Set<String>>) accountMap.get("acctMap");
					//构造类型变更对象
					Map<String,Map> changeAssistMap = getChangeAssistMap();
					final StringBuffer changeLog = new StringBuffer();
					int index = 0;
					while(maxCompanyLevel > 0){
						Set<String> companySet = companyMap.get(maxCompanyLevel--);
						if(companySet == null || companySet.size() == 0){
							continue;
						}
						//一家家公司变更
						for(String companyId:companySet){
							//一批批科目变更
							maxAccountLevel = flgMaxAcctLevel;
							index = index+1;
							while(maxAccountLevel > 0){
								Set<String> acctSet = acctCodeMap.get(maxAccountLevel--);
								if(acctSet == null || acctSet.size() == 0){
									continue;
								}
								changeLog.append("正在变更第"+index+"家财务组织"+companyId+"下科目:"+acctSet+":");
								txtResult.setText(changeLog.toString());
//							    p.setLocation(0 , txtResult.getLineCount()*height);   
//							    scrollPane.getViewport().setViewPosition(p); 
							    txtResult.setCaretPosition(txtResult.getDocument().getLength());
								for(String srcAssistType:changeAssistMap.keySet()){
									Map paramMap = changeAssistMap.get(srcAssistType);
									if(paramMap.get("destAssistType") == null){
										continue;
									}
									EntityViewInfo entity = new EntityViewInfo();
									FilterInfo filter = new FilterInfo();
									filter.getFilterItems().add(new FilterItemInfo("companyID.number",companyId));
									filter.getFilterItems().add(new FilterItemInfo("number",acctSet,CompareType.INCLUDE));
									//为明细科目
									filter.getFilterItems().add(new FilterItemInfo("isLeaf",Boolean.TRUE));
									boolean isAddNew = false;
									if(StringUtils.isEmpty(srcAssistType)){
										isAddNew = true;
									}else{
										filter.getFilterItems().add(new FilterItemInfo("caa",srcAssistType));
									}
									entity.setFilter(filter);
									AccountViewCollection acctCol = AccountViewFactory.getRemoteInstance().getAccountViewCollection(entity);
									if(acctCol.size() > 0){
										String result = "";
										try{
											//85
//											result = AccountFacadeFactory.getRemoteInstance().batchChangeAsst(acctCol, paramMap.get("destAssistType").toString(), (Map)paramMap.get("defalut"), isAddNew,enablePeriod);
											//82不需要传输期间参数
											result = AccountFacadeFactory.getRemoteInstance().batchChangeAsst(acctCol, paramMap.get("destAssistType").toString(), (Map)paramMap.get("defalut"), isAddNew);
											
										}catch(Exception e1){
											result = e1.getMessage();
										}
										if(StringUtils.isEmpty(result)){
											changeLog.append("变更成功");
										}else{
											changeLog.append(result);
										}
									}
								}
								changeLog.append("\r\n");
								txtResult.setText(changeLog.toString());
//								p.setLocation(0 , txtResult.getLineCount()*height);   
//							    scrollPane.getViewport().setViewPosition(p);
							}
							txtResult.setCaretPosition(txtResult.getDocument().getLength());
						}
					}
					CacheServiceFactory.getInstance().discardType(new AccountViewInfo().getBOSType());
					MsgBox.showInfo("变更完成，请查看日志");
				}catch(Exception e1){
					txtResult.setText(txtResult.getText()+e1.getMessage());
				}finally{
					//释放界面
					lockUI(true);
				}
			}
		}.start();
	}
	
	protected void lockUI(boolean isLock) {
		prmtCompany.setEditable(isLock);
		cbAccountTable.setEditable(isLock);
		prmtStartAcctNum.setEditable(isLock);
		prmtEndAcctNum.setEditable(isLock);
		btnAccountDiscrete.setEnabled(isLock);
		btnConfirm.setEnabled(isLock);
		kDTable1.setEnabled(isLock);
		kDTable2.setEnabled(isLock);
	}

	protected Map getAccountMap() throws BOSException, SQLException {
		StringBuffer sql = new StringBuffer();
		sql.append(" select fnumber,flevel from t_bd_accountView");
		if(txtAccountCodeSet.size() > 0){
			sql.append(" where fisleaf = 1 and (fnumber = '@@@'");
			for(String acctCode:txtAccountCodeSet){
				sql.append(" or fnumber = '"+acctCode+"'");
			}
			sql.append(")");
		}else if(hashAccountIdSet.size() > 0){
			sql.append(" where fisleaf = 1 and  (fid = '@@@'");
			for(String id:hashAccountIdSet){
				sql.append(" or fid = '"+id+"'");
			}
			sql.append(")");
		}else{
			if(prmtStartAcctNum.getValue() == null){
				MsgBox.showInfo("开始科目不能为空");
				SysUtil.abort();
			}
			if(prmtEndAcctNum.getValue() == null){
				MsgBox.showInfo("结束科目不能为空");
				SysUtil.abort();
			}
			String startAcctCode = getBeginAccountNumber();
			String endAcctCode = getEndAccountNumber();
			sql.append(" where fisleaf = 1 and  fnumber >= '"+startAcctCode+"' and fnumber <= '"+endAcctCode+"'");
		}
		IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql.toString()).executeSQL();
		Map map = new HashMap();
		Map<Integer,Set<String>> acctMap = new HashMap<Integer,Set<String>>();
		Set<String> codeSet = null;
		int maxLevel = 0;
		while(rs.next()){
			int level = rs.getInt("FLevel");
			if(level > maxLevel){
				maxLevel = level;
			}
			if(acctMap.containsKey(level)){
				codeSet = acctMap.get(level);
			}else{
				codeSet = new HashSet<String>();
			}
			codeSet.add(rs.getString("fnumber"));
			acctMap.put(level, codeSet);
		}
		map.put("acctMap", acctMap);
		map.put("maxLevel", maxLevel);
		return map;
	}
	
	protected Map getCompanyMap() throws SQLException, BOSException{
		StringBuffer sql = new StringBuffer();
		sql.append("select fnumber,FLevel from T_ORG_Company");
		sql.append(" where fid = '@@@'");
		for(String companyId:companyIdSet){
			sql.append(" or fid = '"+companyId+"'");
		}
		sql.append("order by fnumber desc");
		
		Map map = new HashMap();
		Map<Integer,Set<String>> companyMap = new HashMap<Integer,Set<String>>();
		IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql.toString()).executeSQL();
		Set<String> list = null;
		int maxLevel = 0;
		while(rs.next()){
			int level = rs.getInt("FLevel");
			if(level > maxLevel){
				maxLevel = level;
			}
			if(companyMap.containsKey(level)){
				list = companyMap.get(level);
			}else{
				list = new LinkedHashSet<String>();
			}
			list.add(rs.getString("fnumber"));
			companyMap.put(level, list);
		}
		map.put("companyMap", companyMap);
		map.put("maxLevel", maxLevel);
		return map;
	}
	

	private Map getChangeAssistMap(){
		Map<String,Map> returnMap = new HashMap<String,Map>();
		for(int i = 0;i < kDTable1.getRowCount();i++){
			Map map = new HashMap();
			IRow row = kDTable1.getRow(i);
			AsstAccountInfo srcAsstAcctInfo = (AsstAccountInfo) row.getCell("srcAssistType").getValue();
			Object obj = row.getCell("destAssistType").getValue();
			if(obj != null){
				AsstAccountInfo destAsstAcctInfo = (AsstAccountInfo) obj;
				AssistChangeInfo assistChangeInfo = (AssistChangeInfo) row.getUserObject();
				map.put("srcAssistType", assistChangeInfo.getSrcAssistTypeId());
				map.put("destAssistType", assistChangeInfo.getDestAssistTypeId());
				List<AsstActTypeDefaultInfo> defaultList = assistChangeInfo.getDefaultList();
				Map defaultMap = new HashMap();
				for(int j = 0;j < defaultList.size();j++){
					AsstActTypeDefaultInfo defaultInfo = defaultList.get(j);
					if(!defaultInfo.isContains()){
						defaultMap.put(defaultInfo.getAsstActTypeInfo(), defaultInfo.getDefaultInfo());
					}else{
						defaultMap.put(defaultInfo.getAsstActTypeInfo(), null);
					}
				}
				map.put("defalut", defaultMap);
				returnMap.put(assistChangeInfo.getSrcAssistTypeId(), map);
			}
		}
		return returnMap;
	}
	
	@Override
	public void actionCancel_actionPerformed(ActionEvent e) throws Exception {
		disposeUIWindow();
	}
	
	@Override
	protected void initListener() {
		super.initListener();
		this.prmtStartAcctNum.addDataChangeListener(new DataChangeListener(){

			@Override
			public void dataChanged(DataChangeEvent e) {
				try{
					prmtStartAcctNum_dataChanged(e);
				}catch(Exception e1){
					e1.printStackTrace();
				}
			}
			
		});
		
		this.prmtEndAcctNum.addDataChangeListener(new DataChangeListener(){

			@Override
			public void dataChanged(DataChangeEvent e) {
				try{
					prmtEndAcctNum_dataChanged(e);
				}catch(Exception e1){
					e1.printStackTrace();
				}
			}
			
		});
		
		kDTable1.getSelectManager().addKDTSelectListener(new KDTSelectListener(){

			@Override
			public void tableSelectChanged(KDTSelectEvent e) {
				KDTSelectBlock prevSelectBlock = e.getPrevSelectBlock();
				KDTSelectBlock selectBlock = e.getSelectBlock();
				if(prevSelectBlock == null || (prevSelectBlock != null && prevSelectBlock.getBottom() != selectBlock.getBottom())){
					IRow row = kDTable1.getRow(selectBlock.getBottom());
					if(row.getCell("destAssistType").getValue() != null){
						AsstAccountInfo srcAssistType = (AsstAccountInfo) row.getCell("srcAssistType").getValue();
						AsstAccountInfo destAssistType = (AsstAccountInfo) row.getCell("destAssistType").getValue();
						assistType_selectChange(srcAssistType,destAssistType,row);
					}else{
						kDTable2.removeRows();
					}
				}
			}
			
		});
		
		
		this.prmtCompany.addDataChangeListener(new DataChangeListener(){

			@Override
			public void dataChanged(DataChangeEvent e) {
				company_dataChange(e);
			}
			
		});
		
		this.cbAccountTable.addItemListener(new ItemListener(){

			@Override
			public void itemStateChanged(ItemEvent e) {
				setAccountF7Filter();
			}
			
		});
		
		txtAcctCode.addFocusListener(new FocusListener(){

			@Override
			public void focusGained(FocusEvent e) {
			}

			@Override
			public void focusLost(FocusEvent e) {
				try {
					txtAccountCode_dataChange();
				} catch (BOSException e1) {
					e1.printStackTrace();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
			
		});
		
	}

	protected void txtAccountCode_dataChange() throws BOSException, SQLException {
		String acctCodeStr = txtAcctCode.getText().trim();
		if(!StringUtils.isEmpty(acctCodeStr) && !acctCodeStr.equals(oldTxtAcctCodeStr)){
			txtAccountCodeSet = new HashSet<String>();
			String[] split = acctCodeStr.split(";");
			if(split.length > 0){
				for(int i = 0;i < split.length;i++){
					txtAccountCodeSet.add(split[i]);
				}
			}
			if(txtAccountCodeSet.size() > 0){
				setAcctCode();
			}
		}
		oldTxtAcctCodeStr = acctCodeStr;
	}

	protected void company_dataChange(DataChangeEvent e) {
		this.prmtStartAcctNum.setEnabled(true);
		this.prmtStartAcctNum.setValue(null);
		this.prmtEndAcctNum.setEnabled(true);
		this.prmtEndAcctNum.setValue(null);
		hashAccountIdSet = new HashSet<String>();
		this.kDTable1.removeRows();
		this.kDTable2.removeRows();
		this.prmtEndAcctNum.setEnabled(true);
		companyIdSet = new HashSet<String>();
		CompanyOrgUnitCollection selectCompanys = getSelectCompanys();
		for(int i = 0;i < selectCompanys.size();i++){
			companyIdSet.add(selectCompanys.get(i).getId().toString());
		}
		
		setAccountF7Filter();
	}

	protected void assistType_selectChange(AsstAccountInfo srcAssistType, AsstAccountInfo destAssistType, IRow srcRow) {
		try{
			kDTable2.removeRows();
			AssistChangeInfo assistChangeInfo = (AssistChangeInfo) srcRow.getUserObject();
			AsstActTypeInfo actTypeInfo = null;
			if(assistChangeInfo.defaultList.size() > 0 && assistChangeInfo.getDestAssistTypeId().equals(destAssistType.getId().toString())){
				for(int i = 0;i < assistChangeInfo.defaultList.size();i++){
					actTypeInfo = assistChangeInfo.getDefaultInfo(i).getAsstActTypeInfo();
					AsstActTypeDefaultInfo defaultInfo = assistChangeInfo.getDefaultInfo(i);
					if(defaultInfo.isContains()){
						addAsstActTypeRow(assistChangeInfo,actTypeInfo,srcRow,false,true);
					}else{
						addAsstActTypeRow(assistChangeInfo,actTypeInfo,srcRow,false,false);
						IRow row = kDTable2.getRow(i);
						KDBizPromptBox prmtNumber = (KDBizPromptBox) row.getCell(1).getEditor().getComponent();
						prmtNumber.setEditFormat("$number$");
						prmtNumber.setDisplayFormat("$name$");
						prmtNumber.setCommitFormat("$name$");
						KDTDefaultCellEditor itemEditor = new KDTDefaultCellEditor(prmtNumber);
						row.getCell(1).setEditor(itemEditor);
						row .getCell(1).setValue(defaultInfo.getDefaultInfo());
					}
//					String defaultId = defaultInfo.getDefalutId();
//					if(!StringUtils.isEmpty(defaultId)){
//						IRow row = kDTable2.getRow(i);
//						IObjectValue value = BosHelper.getRemoteValue(defaultId, BOSUuid.read(defaultId).getType(), prmtNumber.getQueryAgent().getSelectorCollection());
//						row .getCell(1).setValue(value);
//					}
				}
			}else{
				
				assistChangeInfo.setDefaultList(new ArrayList<AsstActTypeDefaultInfo>());
				assistChangeInfo.setDestAssistTypeId(destAssistType.getId().toString());
				
				AsstActGroupDetailCollection srcAsstActTypeColl = srcAssistType.getAsstActGpDt();
				AsstActGroupDetailCollection destAsstActTypeColl = destAssistType.getAsstActGpDt();
				SelectorItemCollection selector = new SelectorItemCollection();
				selector.add(new SelectorItemInfo("*"));
				selector.add(new SelectorItemInfo("asstActGpDt.*"));
				selector.add(new SelectorItemInfo("asstActGpDt.asstActType.*"));
				destAssistType = AsstAccountFactory.getRemoteInstance().getAsstAccountInfo(new ObjectUuidPK(destAssistType.getId()), selector);
				destAsstActTypeColl = destAssistType.getAsstActGpDt();
				
				Set<String> srcTypeSet = new HashSet<String>();
				for (int i = 0; i < srcAsstActTypeColl.size(); i++){
					actTypeInfo = srcAsstActTypeColl.get(i).getAsstActType();
					srcTypeSet.add(actTypeInfo.getName());
				}
				
				String typeName = null;
				for (int i = 0; i < destAsstActTypeColl.size(); i++){
					actTypeInfo = destAsstActTypeColl.get(i).getAsstActType();
					typeName = actTypeInfo.getName();
					if(!srcTypeSet.contains(typeName)){
						addAsstActTypeRow(assistChangeInfo,actTypeInfo,srcRow,true,false);
					}else{
						addAsstActTypeRow(assistChangeInfo,actTypeInfo,srcRow,true,true);
						
					}
				}
				
			}
			
			srcRow.setUserObject(assistChangeInfo);
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void addAsstActTypeRow(AssistChangeInfo assistChangeInfo, AsstActTypeInfo actTypeInfo, final IRow srcRow,boolean isFirstSelect,boolean isContains) throws BOSException{
		IRow row = kDTable2.addRow();
		row.getCell(0).setValue(actTypeInfo);
		row.getCell(0).getStyleAttributes().setLocked(true);
		String QueryName = actTypeInfo.getDefaultQueryName();

		KDBizPromptBox prmtNumber = new KDBizPromptBox();
		prmtNumber.setQueryInfo(QueryName);
		prmtNumber.setEditFormat("$number$");
		prmtNumber.setDisplayFormat("$name$");
		prmtNumber.setCommitFormat("$name$");
		GeneralAsstActTypeGroupInfo grp = actTypeInfo.getGlAsstActTypeGrp();

		String mappingFieldName = actTypeInfo.getAsstHGAttribute();

		GLUtilPorcessFactory.getGLUtilPorcess().assignSelector(prmtNumber, grp, mappingFieldName, actTypeInfo.isIsForCompany(), true, null, this, true);

		//add by jiangxiong 2020-01-07 去掉过滤
		prmtNumber.setEditable(true);
		EntityViewInfo entityViewInfo = prmtNumber.getEntityViewInfo();
		entityViewInfo.setFilter(new FilterInfo());
		prmtNumber.setEntityViewInfo(entityViewInfo);
		
		KDTDefaultCellEditor itemEditor2 = new KDTDefaultCellEditor(prmtNumber);
		row.getCell(1).setEditor(itemEditor2);
		
		row.setUserObject(actTypeInfo);
		if(isFirstSelect){
			AsstActTypeDefaultInfo defaultInfo = new AsstActTypeDefaultInfo();
			defaultInfo.setAsstActTypeInfo(actTypeInfo);
			if(isContains){
				defaultInfo.setContains(true);
			}else{
				defaultInfo.setContains(false);
			}
			assistChangeInfo.addDefaultInfo(defaultInfo);
		}
		if(isContains){
			row.getStyleAttributes().setLocked(true);
			row.getStyleAttributes().setBackground(new Color(191, 226, 253));
		}
		prmtNumber.addDataChangeListener(new DataChangeListener(){

			@Override
			public void dataChanged(DataChangeEvent e) {
				// TODO Auto-generated method stub
				defaultValue_dataChange(e,srcRow);
			}
			
		});
	}
	
	protected void defaultValue_dataChange(DataChangeEvent e, IRow srcRow) {
		if(e.getNewValue() != null){
			CoreBaseInfo baseInfo = (CoreBaseInfo) e.getNewValue();
			AssistChangeInfo changeInfo = (AssistChangeInfo) srcRow.getUserObject();
			int index = KDTableUtil.getSelectedRows(kDTable2)[0];
			AsstActTypeDefaultInfo defaultInfo = changeInfo.getDefaultInfo(index);
			defaultInfo.setDefaultInfo(baseInfo);
//			defaultInfo.setDefalutId(baseInfo.getId().toString());
//			defaultInfo.setDefaultNmae((String) baseInfo.get("name"));
			changeInfo.updateDefaultInfo(index, defaultInfo);
			srcRow.setUserObject(changeInfo);
		}else{
			AssistChangeInfo changeInfo = (AssistChangeInfo) srcRow.getUserObject();
			int index = KDTableUtil.getSelectedRows(kDTable2)[0];
			AsstActTypeDefaultInfo defaultInfo = changeInfo.getDefaultInfo(index);
			defaultInfo.setDefaultInfo(null);
//			defaultInfo.setDefalutId(null);
//			defaultInfo.setDefaultNmae(null);
//			changeInfo.updateDefaultInfo(index, defaultInfo);
			srcRow.setUserObject(changeInfo);
		}
		
	}

	private AccountViewCollection getSelectAccountViews() {
		 AccountViewCollection col = new AccountViewCollection();
		 Object acct = this.prmtStartAcctNum.getValue();
		 if (acct instanceof AccountViewInfo) {
			 col.add((AccountViewInfo)acct);
		 }
		 if (acct instanceof AccountViewInfo[]){
			 AccountViewInfo[] companys = (AccountViewInfo[])acct;
			 for(int i = 0;i < companys.length;i++){
				 col.add(companys[i]);
			 }
		 }
		 if (acct instanceof Object[]) {
			 Object[] companyObjs = (Object[])(Object[])acct;
			 for (int i = 0; i < companyObjs.length; ++i) {
				 if (companyObjs[i] instanceof AccountViewInfo) {
					 col.add((AccountViewInfo)companyObjs[i]);
				 }
			 }
		 }
		 return col;
	 }

	protected void startAcctNum_dataChanged(DataChangeEvent e) throws BOSException, SQLException {
		if(e.getNewValue() != e.getOldValue() && e.getNewValue() != null){
			acctNumberSet = new HashSet<String>();
			Object startAcctObj = e.getNewValue();
			if (startAcctObj instanceof AccountViewInfo) {
				acctNumberSet.add(((AccountViewInfo)startAcctObj).getNumber());
			}
			else if (startAcctObj instanceof Object[]) {
				Object[] acctObj = (Object[]) startAcctObj;
				for(int i = 0;i < acctObj.length;i++){
					acctNumberSet.add(((AccountViewInfo)acctObj[i]).getNumber());
				}
			}
			this.kDTable1.removeRows();
			this.kDTable2.removeRows();
			//获取辅助账类型
			List<AsstAccountInfo> assistTypeList = getAssistType();
			for(int i = 0;i < assistTypeList.size();i++){
				IRow row = this.kDTable1.addRow();
				AsstAccountInfo asstAccountInfo = assistTypeList.get(i);
				row.getCell("srcAssistType").setValue(assistTypeList.get(i));
				AssistChangeInfo info = new AssistChangeInfo();
				if(asstAccountInfo.getId() != null){
					info.setSrcAssistTypeId(asstAccountInfo.getId().toString());
				}
				row.setUserObject(info);
			}
		}
	}

	private List<AsstAccountInfo> getAssistType() throws BOSException, SQLException {
		List<AsstAccountInfo> list = new ArrayList<AsstAccountInfo>();
		StringBuffer sql = new StringBuffer();
		sql.append(" select DISTINCT B.FID asstID, c.FAsstActTypeID typeID,d.FNAME_L2 typeName,B.FNAME_L2 asstname from T_BD_AccountView a");
		sql.append(" left join T_BD_AsstAccount b on a.fcaa = b.fid");
		sql.append(" left join T_BD_AsstActGroupDetail c on c.FAsstAccountID = b.fid");
		sql.append(" left join T_BD_AsstActType d on c.FAsstActTypeID = d.fid");
		if(txtAccountCodeSet.size() > 0){
			sql.append(" where a.fisleaf = 1 and (a.fnumber = '@@@'");
			for(String acctCode:txtAccountCodeSet){
				sql.append(" or a.fnumber = '"+acctCode+"'");
			}
			sql.append(")");
		}else if(hashAccountIdSet.size() > 0){
			sql.append(" where a.fisleaf = 1 and a.fnumber in (select fnumber from t_bd_accountview where fid = '@@@'");
			for(String id:hashAccountIdSet){
				sql.append(" or fid = '"+id+"'");
			}
			sql.append(")");
		}else{
			String startAcctCode = getBeginAccountNumber();
			String endAcctCode = getEndAccountNumber();
//			sql.append(" where a.fisleaf = 1 and a.FNUMBER >= '"+startAcctCode+"' AND a.fnumber <= '"+endAcctCode+"Z'");
			sql.append(" where a.fisleaf = 1 and a.FNUMBER >= '"+startAcctCode+"' AND a.fnumber <= '"+endAcctCode+"'");
		}
		sql.append(" AND (a.FCOMPANYID = '@@@'");
		for(String companyId:companyIdSet){
			sql.append(" or a.FCOMPANYID = '"+companyId+"'");
		}
		sql.append(") order by  B.FID");
		
		Map<String,AsstAccountInfo> map = new HashMap<String,AsstAccountInfo>();
		AsstAccountInfo info = null;
		AsstActGroupDetailInfo detailInfo = null;
		AsstActTypeInfo actTypeInfo = null;

		IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql.toString()).executeSQL();
		while(rs.next()){
			String asstID = rs.getString("asstID");
			String typeID = rs.getString("typeID");
			String typeName = rs.getString("typeName");
			String asstname = rs.getString("asstname");
			if(map.containsKey(asstID)){
				info = map.get(asstID);
			}else{
				info = new AsstAccountInfo();
			}
			info.setName(asstname);
			info.put("id",asstID);
			detailInfo = new AsstActGroupDetailInfo();
			actTypeInfo = new AsstActTypeInfo();
			actTypeInfo.put("id", typeID);
			actTypeInfo.put("name", typeName);
			detailInfo.setAsstActType(actTypeInfo);
			detailInfo.setAsstAccount(info);
			info.getAsstActGpDt().add(detailInfo);

			map.put(asstID, info);
		}
		for(String key:map.keySet()){
			list.add(map.get(key));
		}
		return list;
	}

	protected void prmtEndAcctNum_dataChanged(DataChangeEvent e) throws BOSException, SQLException {
		if(prmtEndAcctNum.getValue() != null){
			setAcctCode();
		}
	}
	
	
	protected void setAcctCode() throws BOSException, SQLException {
		if(txtAccountCodeSet.size() > 0 || (prmtStartAcctNum.getValue() != null && prmtEndAcctNum.getValue() != null) || hashAccountIdSet.size() > 0){
			this.kDTable1.removeRows();
			this.kDTable2.removeRows();
			//获取辅助账类型
			List<AsstAccountInfo> assistTypeList = getAssistType();
			for(int i = 0;i < assistTypeList.size();i++){
				IRow row = this.kDTable1.addRow();
				AsstAccountInfo asstAccountInfo = assistTypeList.get(i);
				row.getCell("srcAssistType").setValue(assistTypeList.get(i));
				AssistChangeInfo info = new AssistChangeInfo();
				if(asstAccountInfo.getId() != null){
					info.setSrcAssistTypeId(asstAccountInfo.getId().toString());
				}
				row.setUserObject(info);
			}
		}
	}

	private String getBeginAccountNumber() {
		String startAccountNumber = null;
		Object startAcc = this.prmtStartAcctNum.getValue();
		if (startAcc instanceof Object[]) {
			Object[] startAccs = (Object[])(Object[])startAcc;
			if (startAccs[0] instanceof AccountViewInfo)
				startAccountNumber = ((AccountViewInfo)startAccs[0]).getNumber();
		}
		else {
			startAccountNumber = ((AccountViewInfo)this.prmtStartAcctNum.getValue()).getNumber();
		}
		return startAccountNumber;
	}

	private String getEndAccountNumber() {
		String endAccountNumber = null;
		Object endAcc = this.prmtEndAcctNum.getValue();
		if (endAcc instanceof Object[]) {
			Object[] endAccs = (Object[])(Object[])endAcc;
			if (endAccs[(endAccs.length - 1)] instanceof AccountViewInfo)
				endAccountNumber = ((AccountViewInfo)endAccs[(endAccs.length - 1)]).getNumber();
		}
		else {
			endAccountNumber = ((AccountViewInfo)this.prmtEndAcctNum.getValue()).getNumber();
		}
		return endAccountNumber;
	}

	
	private FilterInfo getHashAccountFilter() throws BOSException {
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("companyID", getCurrCompany().getId().toString()));
//		filter.getFilterItems().add(new FilterItemInfo("companyID", getCompanyIdSet(), CompareType.INCLUDE));
		filter.getFilterItems().add(new FilterItemInfo("accountTableID", ((AccountTableInfo)this.cbAccountTable.getSelectedItem()).getId().toString()));

		filter.getFilterItems().add(new FilterItemInfo("isLeaf", Boolean.TRUE));
		if (this.prmtStartAcctNum.getValue() != null) {
			String startAccountNumber = getBeginAccountNumber();
			if (startAccountNumber != null) {
				filter.getFilterItems().add(new FilterItemInfo("number", startAccountNumber, CompareType.GREATER_EQUALS));
			}
		}
		if (this.prmtEndAcctNum.getValue() != null) {
			String endAccountNumber = getEndAccountNumber();
			if (endAccountNumber != null) {
				filter.getFilterItems().add(new FilterItemInfo("number", endAccountNumber + 'Z', CompareType.LESS_EQUALS));
			}
		}
		FilterInfo fi = new FilterInfo();
		if (fi != null) {
			filter.mergeFilter(fi, "AND");
		}
		return filter;
	}

	protected void setAccountF7Filter()
	{
		try
		{
			AccountTableInfo accountTable = (AccountTableInfo)this.cbAccountTable.getSelectedItem();
			if (accountTable == null){
				return;
			}
			FilterInfo filter = new FilterInfo();;
			CompanyOrgUnitCollection companyColl = new CompanyOrgUnitCollection();
			companyColl.add(getCurrCompany());
//			if(prmtCompany.getValue() == null){
//			}else{
//				companyColl = getSelectCompanys();
//			}
//
//			if ((filter != null) && (filter.getFilterItems().size() > 0)) {
//				FilterInfo tf = new FilterInfo();
//				if (companyColl != null) {
//					if (companyColl.size() == 1) {
//						tf.getFilterItems().add(new FilterItemInfo("companyID.id", companyColl.get(0).getId().toString()));
//					}
//					else {
//						CompanyOrgUnitInfo company = AccountTools.getCUCompanyOrgUnitInfo(null, companyColl);
//						tf.getFilterItems().add(new FilterItemInfo("companyID.id", company.getId().toString()));
//					}
//				}
//				if (accountTable != null) {
//					tf.getFilterItems().add(new FilterItemInfo("accountTableID.id", accountTable.getId().toString()));
//				}
//				if (tf.getFilterItems().size() > 0) {
//					filter.mergeFilter(tf, "and");
//				}
//			}

			AccountPromptBox apb = new AccountPromptBox(this, companyColl, accountTable, filter, false, false, false);
			apb.setEnabledMultiSelection(false);
			this.prmtStartAcctNum.setSelector(apb);
			this.prmtEndAcctNum.setSelector(apb);
		} catch (Exception e) {
			handUIException(e);
		}
	}


	 private CompanyOrgUnitCollection getSelectCompanys() {
		 CompanyOrgUnitCollection col = new CompanyOrgUnitCollection();
		 Object company = this.prmtCompany.getValue();
		 if (company instanceof CompanyOrgUnitInfo) {
			 col.add((CompanyOrgUnitInfo)company);
		 }
		 if (company instanceof CompanyOrgUnitInfo[]){
			 CompanyOrgUnitInfo[] companys = (CompanyOrgUnitInfo[])company;
			 for(int i = 0;i < companys.length;i++){
				 col.add(companys[i]);
			 }
		 }
		 if (company instanceof Object[]) {
			 Object[] companyObjs = (Object[])(Object[])company;
			 for (int i = 0; i < companyObjs.length; ++i) {
				 if (companyObjs[i] instanceof CompanyOrgUnitInfo) {
					 col.add((CompanyOrgUnitInfo)companyObjs[i]);
				 }
			 }
		 }
		 return col;
	 }

	protected void prmtStartAcctNum_dataChanged(DataChangeEvent e) throws BOSException, SQLException {
//		Object startAcct = this.prmtStartAcctNum.getValue();
//		Object endAcct = this.prmtEndAcctNum.getValue();
//		if(startAcct != null && endAcct == null){
//			if (startAcct instanceof AccountViewInfo) {
//				this.prmtEndAcctNum.setValue(startAcct);
//			} 
//		}
		if(prmtStartAcctNum.getValue() != null){
			prmtEndAcctNum.setValue(prmtStartAcctNum.getValue());
			setAcctCode();
		}
	}

	private void initAccountF7() {
		this.prmtStartAcctNum.setEditable(true);
        this.prmtStartAcctNum.setEditFormat("$number$");
        this.prmtStartAcctNum.setCommitFormat("$number$");
        this.prmtStartAcctNum.setDisplayFormat("$number$");
        this.prmtStartAcctNum.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
        this.prmtStartAcctNum.setCommitParser(new AccountViewParser(this.prmtStartAcctNum));
        this.prmtStartAcctNum.setEnabledMultiSelection(true);
        
        this.prmtEndAcctNum.setEditable(true);
        this.prmtEndAcctNum.setEditFormat("$number$");
        this.prmtEndAcctNum.setCommitFormat("$number$");
        this.prmtEndAcctNum.setDisplayFormat("$number$ - $name$");
        this.prmtEndAcctNum.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
        this.prmtEndAcctNum.setCommitParser(new AccountViewParser(this.prmtEndAcctNum));
        
        setAccountF7Filter();
	}

	public void setCurrCompany(CompanyOrgUnitInfo company) {
		this.company = company;
	}

	public CompanyOrgUnitInfo getCurrCompany() {
		return company;
	}
	
	/**
	 * 离散选择
	 */
	@Override
	public void actionDiscrete_actionPerformed(ActionEvent e) throws Exception {
		UIContext uiContext = new UIContext(this);
		FilterInfo filterInfo = getHashAccountFilter();
		uiContext.put("filter", filterInfo);
		uiContext.put("selectedAccountIdSet", this.hashAccountIdSet);

		IUIWindow uiWindow = UIFactory.createUIFactory("com.kingdee.eas.base.uiframe.client.UIModelDialogFactory").create(FilterForAccountF7UI.class.getName(), uiContext);
		if (uiWindow instanceof KDDialog) {
		  ((KDDialog)uiWindow).setResizable(true);
		}
		FilterForAccountF7UI filterUI = (FilterForAccountF7UI)uiWindow.getUIObject();
		filterUI.getUIWindow().show();
		if (filterUI.isCancel()) {
		  return;
		}
		this.hashAccountIdSet = filterUI.getData();
		setAcctCode();
	}

	/**
	 * 辅助账类型变更值
	 * @author lsq_x
	 *
	 */
	public class AssistChangeInfo{
		private String srcAssistTypeId;
		private String destAssistTypeId;
		private List<AsstActTypeDefaultInfo> defaultList = new ArrayList<AsstActTypeDefaultInfo>();
		
		public List<AsstActTypeDefaultInfo> getDefaultList() {
			return defaultList;
		}

		public void setDefaultList(List<AsstActTypeDefaultInfo> defaultList) {
			this.defaultList = defaultList;
		}

		public AssistChangeInfo(){
			
		}
		
		public void setDestAssistTypeId(String destAssistTypeId) {
			this.destAssistTypeId = destAssistTypeId;
		}

		public AssistChangeInfo(String srcAssistTypeId,String destAssistTypeId){
			this.srcAssistTypeId = srcAssistTypeId;
			this.destAssistTypeId = destAssistTypeId;
		}
		
		public String getSrcAssistTypeId() {
			return srcAssistTypeId;
		}
		public void setSrcAssistTypeId(String srcAssistTypeId) {
			this.srcAssistTypeId = srcAssistTypeId;
		}
		public String getDestAssistTypeId() {
			return destAssistTypeId;
		}
		
		public void addDefaultInfo(AsstActTypeDefaultInfo info){
			this.defaultList.add(info);
		}
		
		public  AsstActTypeDefaultInfo getDefaultInfo(int index){
			return defaultList.get(index);
		}
		
		public void updateDefaultInfo(int index,AsstActTypeDefaultInfo info){
			this.defaultList.remove(index);
			this.defaultList.add(index, info);
		}
	}
	
	/***
	 * 新增辅助账类型变更默认值
	 * @author lsq_x
	 *
	 */
	public class AsstActTypeDefaultInfo{
		private AsstActTypeInfo asstActTypeInfo;
		private CoreBaseInfo defaultInfo;
		private boolean isContains;
		
		public void setAsstActTypeInfo(AsstActTypeInfo asstActTypeInfo) {
			this.asstActTypeInfo = asstActTypeInfo;
		}
		public AsstActTypeInfo getAsstActTypeInfo() {
			return asstActTypeInfo;
		}
		public void setDefaultInfo(CoreBaseInfo defaultInfo) {
			this.defaultInfo = defaultInfo;
		}
		public CoreBaseInfo getDefaultInfo() {
			return defaultInfo;
		}
		public void setContains(boolean isContains) {
			this.isContains = isContains;
		}
		public boolean isContains() {
			return isContains;
		}
	}
    
}