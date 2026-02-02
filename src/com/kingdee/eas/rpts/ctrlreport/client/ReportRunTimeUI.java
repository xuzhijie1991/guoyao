/*** Eclipse Class Decompiler plugin, copyright (c) 2012 Chao Chen (cnfree2000@hotmail.com) ***/
package com.kingdee.eas.rpts.ctrlreport.client;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.swing.Action;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.SwingUtilities;

import org.apache.commons.lang.StringUtils;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.appframework.client.servicebinding.IBindService;
import com.kingdee.bos.appframework.databinding.DataBinder;
import com.kingdee.bos.appframework.uip.ControllerBase;
import com.kingdee.bos.appframework.uip.UINavigator;
import com.kingdee.bos.appframework.uistatemanage.ActionManager;
import com.kingdee.bos.appframework.validator.Validator;
import com.kingdee.bos.ctrl.common.ui.worker.LongTaskWorker;
import com.kingdee.bos.ctrl.common.util.StringUtil;
import com.kingdee.bos.ctrl.ext.fulfil.ExtGuiExecutor;
import com.kingdee.bos.ctrl.ext.util.MiscUtil;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.headfootdesigner.HeadFootModel;
import com.kingdee.bos.ctrl.kdf.printprovider.headerfooter.ExtVarProvider;
import com.kingdee.bos.ctrl.kdf.table.KDTMenuManager;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.util.file.KDF;
import com.kingdee.bos.ctrl.kds.impl.SpreadContext;
import com.kingdee.bos.ctrl.kds.io.BookIOUtil;
import com.kingdee.bos.ctrl.kds.model.struct.Book;
import com.kingdee.bos.ctrl.kds.model.struct.Cell;
import com.kingdee.bos.ctrl.kds.model.struct.SortedRowArray;
import com.kingdee.bos.ctrl.swing.KDMenuBar;
import com.kingdee.bos.ctrl.swing.KDMenuItem;
import com.kingdee.bos.ctrl.swing.KDPanel;
import com.kingdee.bos.ctrl.swing.KDStatusBar;
import com.kingdee.bos.ctrl.swing.KDToolBar;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.ctrl.swing.SimpleToolBarLayout;
import com.kingdee.bos.dao.AbstractObjectValue;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.ui.face.IItemAction;
import com.kingdee.bos.ui.face.IUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.ItemAction;
import com.kingdee.bos.ui.face.UIParam;
import com.kingdee.bos.ui.util.IUIActionPostman;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.base.attachment.client.AttachmentUIContextInfo;
import com.kingdee.eas.base.commonquery.QuerySolutionInfo;
import com.kingdee.eas.base.netctrl.MutexParameter;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.base.uiframe.client.MainStatusBar;
import com.kingdee.eas.basedata.org.OrgType;
import com.kingdee.eas.basedata.org.OrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.moe.UpdateInvoiceRemarkFacadeFactory;
import com.kingdee.eas.framework.CoreBaseException;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.framework.batchHandler.RequestContext;
import com.kingdee.eas.framework.client.CoreUI;
import com.kingdee.eas.framework.client.ProductInfo;
import com.kingdee.eas.framework.client.TabbedChangeListener;
import com.kingdee.eas.framework.client.UILifeCycleHander;
import com.kingdee.eas.framework.client.mutex.IVOChangeListener;
import com.kingdee.eas.framework.client.popup.PopupMenuManager;
import com.kingdee.eas.framework.client.uicontroller.IUISupport;
import com.kingdee.eas.framework.config.ITablePreferenceHelper;
import com.kingdee.eas.framework.config.UserCustomConfigHelper;
import com.kingdee.eas.framework.print.IMultiapproveDataFilter;
import com.kingdee.eas.framework.print.MultiDataSourceProviderProxy;
import com.kingdee.eas.rpts.base.execution.InvokeFunctionUtil;
import com.kingdee.eas.rpts.base.license.EXTLicenseException;
import com.kingdee.eas.rpts.base.license.EXTLicenseService;
import com.kingdee.eas.rpts.cloud.http.CloudRptCenterHttpFetcher;
import com.kingdee.eas.rpts.cloud.service.CloudRptCenterControllerFacade;
import com.kingdee.eas.rpts.cloud.service.ICloudRptCenterController;
import com.kingdee.eas.rpts.cloud.ui.CloudRptAgreementDialog;
import com.kingdee.eas.rpts.cloud.ui.CloudRptCenterDisabledDialog;
import com.kingdee.eas.rpts.ctrlreport.DefineReportInfo;
import com.kingdee.eas.rpts.ctrlreport.audittool.ReportAuditUtil;
import com.kingdee.eas.rpts.ctrlreport.bo.DefineReportBO;
import com.kingdee.eas.rpts.ctrlreport.bo.PermissionBO;
import com.kingdee.eas.rpts.ctrlreport.data.PermissionKind;
import com.kingdee.eas.rpts.ctrlreport.data.PublishType;
import com.kingdee.eas.rpts.ctrlreport.model.ExtCallbackImpl;
import com.kingdee.eas.rpts.ctrlreport.util.MessageUtil;
import com.kingdee.eas.rpts.ctrlsqldesign.client.ProcessingBoxPanel;
import com.kingdee.eas.rpts.statistics.client.StatisticsInfoClientCollector;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;

public class ReportRunTimeUI extends CoreUI {
	private String _reportID;
	private DefineReportInfo _entity;
	private Map _associativeFilter;
	private boolean isEntryFromMenu;
	private boolean _checkPermission;
	public static final Object BACK_DOOR_PERMISSION = new Object();
	public boolean mbForInvoieRemark=false;
	public KDWorkButton mkdwb_invoice=null;
	public ReportRunTimeUI() throws Exception {
		addPropertyChangeListener("closeTab", new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				ReportRunTimeUI.this.menuItemExitCurrent.doClick();
			}
		});
		
	}

	public void onLoad() throws Exception {
		Map uiCtx = getUIContext();
		if (uiCtx.get("MainMenuName").toString().contains("发票信息表"))
		{
			mbForInvoieRemark=true;
			this.enableEnterFocusTravel();
		}
		this._reportID = ((String) uiCtx.get("UIClassParam"));
		this._checkPermission = (uiCtx.get(BACK_DOOR_PERMISSION) == null);
		this.isEntryFromMenu = (uiCtx.get(BACK_DOOR_PERMISSION) == null);
		if (StringUtil.isEmptyString(this._reportID)) {
			this._entity = ((DefineReportInfo) uiCtx.get("DefineReportInfo"));
			if (this._entity != null)
				this._reportID = this._entity.getId().toString();
			this._associativeFilter = ((Map) uiCtx.get("filterMap"));
		}

		preCheck();

		Book book = null;
		try {
			book = BookIOUtil.unpack(this._entity.getContent());
		} catch (Exception e) {
			MiscUtil.handleFileCheckingException(e, null);
			if (MiscUtil.shouldLog())
				MiscUtil.log(e);
			selfDestruction();
		}
		UserInfo userInfo = SysContext.getSysContext().getCurrentUserInfo();
		String userId = userInfo.getId().toString();

		boolean isCloudRpt = book.getCloudRptUuid() != null;
		if (isCloudRpt) {
			if (this.isEntryFromMenu) {
				if (!(CloudRptCenterControllerFacade
						.isCloudRptCenterEnable(null))) {
					if (this.isEntryFromMenu) {
						MessageUtil
								.showInfo(
										"报表管理员已禁用云报表中心。\n请联系您所在企业的报表管理员，启用云报表中心。如果由于企业的信息安全策略而禁用云报表中心的，云报表将无法使用。",
										false);
					} else {
						CloudRptCenterDisabledDialog.showMessage(this);
					}
					selfDestruction();
				}

				if ((!(CloudRptCenterHttpFetcher
						.isUserAgreementSigned(SysContext.getSysContext()
								.getCurrentUserInfo().getNumber())))
						&& (!(CloudRptAgreementDialog
								.showCloudRptAgreementBox()))) {
					selfDestruction();
				}
			}
			ICloudRptCenterController controller = CloudRptCenterControllerFacade
					.getRemoteInst();
			if (book.getUserObject("CLOUD_REPORT_DEMO_BOOK_DATA") != null) {
				boolean hasDemoAuth = controller.hasDemoAuth(userId, book
						.getCloudRptUuid());
				this._checkPermission = ((!(hasDemoAuth)) && (this._checkPermission));
			}
		}
		check();

		super.onLoad();
		Object title = getUIContext().get("MainMenuName");

		if (title == null) {
			InvokeFunctionUtil.doUISetting(this, this._reportID);
		} else {
			setUITitle(String.valueOf(title));
		}
		runEXT();
		CloudRptCenterHttpFetcher.reportCloudRptUsage(this._reportID);

	}
	private void preCheck() {
		EXTLicenseService licSrsv = new EXTLicenseService(null);
		try {
			if ((licSrsv.sysLicenseModuleType() & 0x2) == 0) {
				String content = "没有合法的许可且已过试用期";
				StringBuffer detail = new StringBuffer();
				detail.append("申请License的类名称：报表运行平台[");
				detail.append(super.getClass().getName() + "]\n");
				detail.append("对应的模块名称：报表运行平台[BOS_RPTC_RUNTIME]\n");
				detail.append("对应的子系统名称：扩展报表中心[BOS_RPTC_G]\n");
				MsgBox.showDetailAndOK(this, content, detail.toString(), 0);

				selfDestruction();
			}

		} catch (EXTLicenseException e) {
			MessageUtil.showDetailAndOK(null, "失败", e);
			selfDestruction();
		}

		if ((this._reportID == null) || (this._entity != null))
			return;
		try {
			this._entity = DefineReportBO.getReportInfo(null, this._reportID);
			if (this._entity == null) {
				MessageUtil.showInfo("报表已经删除", false);
				selfDestruction();
			}
		} catch (BOSException e) {
			MessageUtil.showDetailAndOK(null, "失败", e);
			selfDestruction();
		}
	}

	private void check() {
		if (PublishType.isPublished(this._entity)) {
			if ((!(this._checkPermission))
					|| (PermissionBO.hasDataPermission(this._reportID,
							PermissionKind.VIEW))) {
				return;
			}

			MessageUtil.showInfo("没有查看该报表的权限", false);
		} else {
			MessageUtil.showInfo("报表未发布或已撤销发布", false);
		}

		selfDestruction();
	}

	private void selfDestruction() {
		abort();
	}

	public IMetaDataPK getMetaDataPK() {
		return new MetaDataPK(
				"com.kingdee.eas.rpts.ctrlreport.client.ReportRunTimeUI");
	}

	private void runEXT() {
		ExtRunner worker = new ExtRunner();
		worker.mb4Invoice=this.mbForInvoieRemark;
		if (worker.mb4Invoice)
			worker.init4Invoice(this);
		worker.start();
	}

	static {
		StatisticsInfoClientCollector.collect();
	}
	protected String sSaveInvoiceRemark()
	{
		String rs="";
			
		return rs;
	}
	
	private class ExtRunner extends LongTaskWorker {
		private ExtGuiExecutor _executor;
		private ReportRunTimeUI ui;
		private boolean mb4Invoice=false;
		public KDWorkButton ckdwb_invoice=null;
		private ExtRunner() {
			this.ui = ReportRunTimeUI.this;
			
		}
		public void init4Invoice(ReportRunTimeUI pUI) 
		{
			ckdwb_invoice =new KDWorkButton("保存备注");
			ckdwb_invoice.setIcon(EASResource.getIcon("imgTbtn_savecollate"));
			pUI.toolBar.add(ckdwb_invoice);
			pUI.mkdwb_invoice=ckdwb_invoice;
			SaveRemark actionSaveInvoiceRemark=new SaveRemark();
			actionSaveInvoiceRemark.init(pUI,this);
			ckdwb_invoice.addActionListener(actionSaveInvoiceRemark);			
		}
		public Object construct()
    {
      SwingUtilities.invokeLater(new Runnable()
      {
        public void run()
        {
          ReportRunTimeUI.this.setLayout(new BorderLayout());
          ReportRunTimeUI.this.add(new ProcessingBoxPanel(), "Center");
          ReportRunTimeUI.this.revalidate();
        }
      });
      load();
      try
      {
				if (ReportRunTimeUI.this._associativeFilter == null) {
					if (this._executor.execute()
							|| this._executor
									.execute(ReportRunTimeUI.this._associativeFilter)) {
						long execTime = System.currentTimeMillis()
								- this._executor.getRptRunStatt();
						if (ReportAuditUtil.isDeployReport(this.ui._entity)) {
							Map map = this.ui.getUIContext();
							int pathType = ReportAuditUtil.getPathType(map);
							ReportAuditUtil.updateAuditTable(null,
									this.ui._entity, execTime, pathType);
						}

						return Boolean.TRUE;
					}
				}

				this.ui.getUIWindow().close();
				return null;

			}
      catch (Exception e)
      {
        MessageUtil.showDetailAndOK(null, "执行报表出错", e);
      }
      return null;
    }

		private void load() {
			ExtCallbackImpl callbackImpl = new ExtCallbackImpl(this.ui._entity,
					false, ReportRunTimeUI.this.isEntryFromMenu);
			callbackImpl.setUIContext(this.ui.getUIContext());
			this._executor = new ExtGuiExecutor(this.ui._entity.getContent(),
					callbackImpl, false);
		}

		public void finished() {
			Object obj = get();
			if ((obj == null) || (obj != Boolean.TRUE))
				return;
			displayReport();
		}

		private void displayReport() {
			boolean back_door_permission = (ReportRunTimeUI.this.getUIContext()
					.get(ReportRunTimeUI.BACK_DOOR_PERMISSION) == null)
					&& (PermissionBO
							.hasDataPermission(ReportRunTimeUI.this._reportID,
									PermissionKind.VIEW));
			Action[] actions = (back_door_permission) ? this._executor
					.getContextualActions(0) : this._executor
					.getContextualActions(5);
			Container cr = SwingUtilities.getWindowAncestor(this.ui);
			Book book = this._executor.getSpreadContext().getBook();
			ExportCompleteRepoertAction exportAction = new ExportCompleteRepoertAction(
					"导出全信息报表", this.ui);
			exportAction.setPK(ReportRunTimeUI.this._reportID);
			exportAction.setBook(book);
			if (null == cr) {
				return;
			}
			for (int i = 0; i < actions.length; ++i) {
				this.ui.toolBar.add(actions[i]);
			}
			this.ui.toolBar.add(exportAction);
			if (book.getCloudRptUuid() != null) {
				KDWorkButton btn = new KDWorkButton(
						new ExtGuiExecutor.CloudRptCommentAction(this._executor
								.getDataProvider()));
				this.ui.toolBar.add(btn);
				LayoutManager layout = ReportRunTimeUI.this.toolBar.getLayout();
				if (layout instanceof SimpleToolBarLayout) {
					((SimpleToolBarLayout) layout)
							.setHorizontalAlwayShownAtLastComponent(btn);
				}
			}
			//
			this.ui.removeAll();
			SpreadContext context = this._executor.getSpreadContext();
			this.ui.add(context, "Center");

			Object owner = ReportRunTimeUI.this.getUIContext().get("Owner");
			ExtReportRunUI.setShowLinkage(context, owner);

			this.ui.toolBar.validate();
			cr.validate();
			cr.repaint();
		}
	}
	class SaveRemark implements ActionListener
	{
		//only for 发票信息表s
		ReportRunTimeUI cRootRptHandler;
		ExtRunner cRootRunner;
		String msPhrase="";
		public void init(ReportRunTimeUI cRootRptHandler,ExtRunner cRootRunner)
		{
			this.cRootRptHandler=cRootRptHandler;
			this.cRootRunner=cRootRunner;
		}
		
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			if (e.getSource()!=cRootRptHandler.mkdwb_invoice)
				return;
			String sUpdateInvoceRemarkErrMsg="";
			String sErrMsg="";
			try {
				sUpdateInvoceRemarkErrMsg=sUpdateInvoiceRemark();
			} catch (Exception e1) {
				sErrMsg=e1.getMessage();
			}
			if (sUpdateInvoceRemarkErrMsg.length()>0||sErrMsg.length()>0)
			{								
				SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				String esCurrentDateTime=sdf.format(new Date());
				String rsMergedErrMsg=esCurrentDateTime+" "+msPhrase+" "+sUpdateInvoceRemarkErrMsg+" "+sErrMsg;
				System.out.println(rsMergedErrMsg);
				MsgBox.showWarning(rsMergedErrMsg);
			}
				
		}
		com.kingdee.bos.ctrl.kds.model.struct.Sheet mSheet;
		private String sUpdateInvoiceRemark() throws Exception
		{
			ExtGuiExecutor vege = cRootRunner._executor;
			Book vbook = vege.getBook();
			mSheet=vbook.getSheet(0);
			SortedRowArray rows = mSheet.getRows();
			java.sql.Connection conn=null;
			SpreadContext context = cRootRunner._executor.getSpreadContext();
			if (rows.size()<3)
				return "too few rows of head";
			Map<String,String> vmss_updateRemark=new HashMap<String,String>();
			Integer[] va4nColIndex=new Integer[]{-1,-1,-1,-1};
			String[] va4sColName=new String[]{"发票号码","收据号码","备注索引","备注内容"};
			String[] va3sUpdateCMD=new String[]{"invoice","receipt","contract"};
			Integer[] vanRowRemarkKeyCol=new Integer[rows.size()];//which column as key of remark
			for (int n=0;n<rows.size();n++) vanRowRemarkKeyCol[n]=-1;
			for (int wnchecker=2;wnchecker<4;wnchecker++)
			{
				String wsLookup=va4sColName[wnchecker];
				va4nColIndex[wnchecker]=nLocateColumnByHead(mSheet,2,wsLookup);
				if (va4nColIndex[wnchecker]==-1)
					return "未能定位"+wsLookup+" 列，请确保第三行某一列为 备注内容 四字在报表工具 财务会计，报表管理 ";
			}
			for (int wnKeyColIndex=2;wnKeyColIndex<3;wnKeyColIndex++)
			{
				int wnRemarkKeyCol=va4nColIndex[wnKeyColIndex];
				vmss_updateRemark.clear();
				for (int wnRowLooper=3;wnRowLooper<rows.size()-1;wnRowLooper++)
				{
					String wnRemarkValue=sGetCellStr(wnRowLooper,va4nColIndex[3]);
					String wnRemarkKey=sGetCellStr(wnRowLooper,wnRemarkKeyCol);
					//if (StringUtils.isEmpty(wnRemarkValue))
					if (StringUtils.isNotEmpty(wnRemarkKey))
					{
						vmss_updateRemark.put(wnRemarkKey, wnRemarkValue);
						vanRowRemarkKeyCol[wnRowLooper]=wnKeyColIndex;
					}
				}
				String wsUpdateResult="";
				try {
					msPhrase="后台更新"+va4sColName[wnKeyColIndex]+"的备注信息";
					wsUpdateResult=UpdateInvoiceRemarkFacadeFactory.getRemoteInstance().UpdateInvoiceRemarkInRpt(vmss_updateRemark,va3sUpdateCMD[wnKeyColIndex]);
				} catch (BOSException e1) {
					String errmsg=wsUpdateResult+"\r\n"+e1.getMessage();
					System.out.println("error at updating remark of invoices for "+errmsg);
					return errmsg;
				}
			}
			
			return "";
		}
		private String sGetCellStr(int pnRow,int pnCol)
		{
			Cell wsCell = mSheet.getCell(pnRow,pnCol, false);
			if (wsCell!=null)
				return wsCell.getText();
			return null;
		}
		private int nLocateColumnByHead(com.kingdee.bos.ctrl.kds.model.struct.Sheet pSheet,int pnSearchInRowIndex,String psExpectHeadContent) 
		{
			//SortedRowArray and loop from Row will skip merged cells
			msPhrase="获取行不超过数据最大行数";
			//Row vRow=pSheet.getRow(pnSearchInRowIndex, false);
			for (int wnlooper=1;wnlooper<40;wnlooper++)
			{
				msPhrase="寻找表头到第"+pnSearchInRowIndex+"行第"+wnlooper+"列";
				//Cell wcHeadFinder= vRow.getCell(wnlooper, false);
				Cell wcHeadFinder = pSheet.getCell(pnSearchInRowIndex, wnlooper, false);
				if (wcHeadFinder!=null)
					if (psExpectHeadContent.equals(wcHeadFinder.getText().toString()))
						return wnlooper;
			}			
			return -1;
		}
	}
}
