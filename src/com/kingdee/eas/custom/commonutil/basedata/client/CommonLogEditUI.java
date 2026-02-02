/**
 * output package name
 */
package com.kingdee.eas.custom.commonutil.basedata.client;

import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.filechooser.FileSystemView;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.excel.model.struct.Book;
import com.kingdee.bos.ctrl.swing.KDMenuBar;
import com.kingdee.bos.ctrl.swing.KDMenuItem;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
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
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.multiapprove.ISqlFacade;
import com.kingdee.eas.base.multiapprove.SqlFacadeFactory;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.master.account.AccountView;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.account.IAccountView;
import com.kingdee.eas.basedata.master.auxacct.AsstAccountInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.ISupplier;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bills.IIncomeDistributionEntry;
import com.kingdee.eas.custom.bills.IPutPayment;
import com.kingdee.eas.custom.bills.IPutPaymentEntry;
import com.kingdee.eas.custom.bills.IRevVerify;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryInfo;
import com.kingdee.eas.custom.bills.PutPaymentCollection;
import com.kingdee.eas.custom.bills.PutPaymentEntryCollection;
import com.kingdee.eas.custom.bills.PutPaymentEntryFactory;
import com.kingdee.eas.custom.bills.PutPaymentEntryInfo;
import com.kingdee.eas.custom.bills.PutPaymentFactory;
import com.kingdee.eas.custom.bills.PutPaymentInfo;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyFactory;
import com.kingdee.eas.custom.bills.RevVerifyInfo;
import com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog;
import com.kingdee.eas.custom.bizinterface.IInvoiceMapping;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageInfo;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.IActProVoucher;
import com.kingdee.eas.custom.businessbills.IChangeManage;
import com.kingdee.eas.custom.businessbills.IInterfaceLog;
import com.kingdee.eas.custom.businessbills.IReceiptPrintingBill;
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.ITenantContractAssEntry;
import com.kingdee.eas.custom.businessbills.ITenantContractEntry;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.custom.businessbills.PrintingBillFacadeFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.custom.commonutil.basedata.StatusEnum;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.commonutil.utils.LargeDataExporter;
import com.kingdee.eas.custom.commonutil.utils.MulProcessor;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.cf.CapitalBizPostFacadeFactory;
import com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4QuotaLimit;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.custom.util.SysSupplierUtil;
import com.kingdee.eas.ep.DataBaseCustomFactory;
import com.kingdee.eas.ep.IDataBaseCustom;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.fi.gl.IVoucher;
import com.kingdee.eas.fi.gl.IVoucherAssistRecord;
import com.kingdee.eas.fi.gl.IVoucherEntry;
import com.kingdee.eas.fi.gl.VoucherAssistRecordCollection;
import com.kingdee.eas.fi.gl.VoucherAssistRecordFactory;
import com.kingdee.eas.fi.gl.VoucherAssistRecordInfo;
import com.kingdee.eas.fi.gl.VoucherCollection;
import com.kingdee.eas.fi.gl.VoucherEntryCollection;
import com.kingdee.eas.fi.gl.VoucherEntryFactory;
import com.kingdee.eas.fi.gl.VoucherEntryInfo;
import com.kingdee.eas.fi.gl.VoucherException;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.fi.gl.VoucherInfo;
import com.kingdee.eas.fi.rpt.ITemplate;
import com.kingdee.eas.fi.rpt.TemplateFactory;
import com.kingdee.eas.fi.rpt.TemplateInfo;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.tm.im.IMakeInvoiceEntry;
import com.kingdee.eas.tm.im.IMakeInvoiceReq;
import com.kingdee.eas.tm.im.IMakeInvoiceReqEntry;
import com.kingdee.eas.tm.im.MakeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceReqEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceReqEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceReqFactory;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.util.UuidException;

/**
 * output class name
 */
public class CommonLogEditUI extends AbstractCommonLogEditUI {
	private static final Logger logger = CoreUIObject
			.getLogger(CommonLogEditUI.class);

	
	private KDWorkButton tools = new KDWorkButton();
	private KDMenuItem btnCallBack = new KDMenuItem();
	private KDMenuItem btnhHstoryName = new KDMenuItem();
	private KDMenuItem btnVoucherTemp = new KDMenuItem();
	private KDMenuItem btnVoucherZXF = new KDMenuItem();
	//收入分布测算
	private KDMenuItem btnSRFBCS = new KDMenuItem();
	//发票差额
	private KDMenuItem btnVoucherFP = new KDMenuItem();
	private KDMenuItem btnTest = new KDMenuItem();
	private KDMenuItem btnCheckProVoucher = new KDMenuItem();
	private KDMenuItem btnCheckProVoucher4ZXF = new KDMenuItem();
	private KDMenuItem btnCheckFPIsDone = new KDMenuItem();
	private KDMenuItem btnSWReturn = new KDMenuItem();
	//租金序列
	private KDMenuItem btnZJXL = new KDMenuItem();
	//收据打印
	private KDMenuItem btnPrintBill = new KDMenuItem();
	//区分起租凭证报错类型
	private KDMenuItem btnTreatActProType = new KDMenuItem();
	private KDMenuItem btnCheckSRFB = new KDMenuItem();
	private KDMenuItem btnImportSupplier = new KDMenuItem();
	
	private KDMenuItem btnAddSRFB = new KDMenuItem();
	private KDMenuItem btnStopSRFB = new KDMenuItem();
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
	private SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMM");
	private SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy/MM/dd");
	

	private KDMenuItem btnRePeriod = new KDMenuItem();

	private KDMenuBar extendTools = new KDMenuBar();
	/**
	 * output class constructor
	 */
	public CommonLogEditUI() throws Exception {
		super();
	}

	@Override
	public void onLoad() throws Exception {
		// TODO Auto-generated method stub
		super.onLoad();
		txtrequestMsg.setMaxLength(100000000);
		this.actionAddNew.setVisible(false);
		this.actionAddNew.setEnabled(false);
		this.actionEdit.setVisible(false);
		this.actionEdit.setEnabled(false);
		this.actionRemove.setVisible(false);
		this.actionRemove.setEnabled(false);
		this.actionCopy.setVisible(false);
		this.actionCopy.setEnabled(false);
		this.actionToolBarCustom.setVisible(false);
		this.menuFile.remove(menuItemSave);
		this.menuEdit.setVisible(false);
		this.actionSave.setVisible(false);
		this.actionSubmit.setVisible(false);

		// this.status.setEnabled(false);
		// this.status.setEditable(false);

		// this.pkbizDate.setEditable(false);
		// this.pkbizDate.setEnabled(false);
//		this.txtName.setEnabled(false);
		Map map = getUIContext();
		Object interfaceType = map.get("interfaceType");

		if (interfaceType != null) {

			this.actionSave.setVisible(true);
		}

		// this.txtDescription.setEnabled(true);
		// this.txtDescription.setEditable(false);
		btnCallBack.setVisible(true);
		btnCallBack.setEnabled(true);
		btnCallBack.setName("btnCallBack");
		btnCallBack.setText("重新执行");
		btnCallBack.setIcon(EASResource.getIcon("imgTbtn_archivesreturn"));
		btnCallBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					callBack();
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

		});
		
		this.tools.setVisible(true);
		this.tools.setEnabled(true);
		this.tools.setName("tools");
		this.tools.setText("运维工具");
		this.tools.setIcon(EASResource.getIcon("tbtn_setting"));
		
		
		btnhHstoryName.setVisible(true);
		btnhHstoryName.setEnabled(true);
		btnhHstoryName.setName("btnhHstoryName");
		btnhHstoryName.setText("修复业财报文问题");
		btnhHstoryName.setIcon(EASResource.getIcon("tbtn_setting"));
		btnhHstoryName.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
//							toProVoucher();
							historyName();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						}
					}
					
				}.start();
			}

		});
		
		
		
		btnCheckProVoucher.setVisible(true);
		btnCheckProVoucher.setEnabled(true);
		btnCheckProVoucher.setName("btnCheckProVoucher");
		btnCheckProVoucher.setText("校验预制证");
		btnCheckProVoucher.setIcon(EASResource.getIcon("tbtn_setting"));
		btnCheckProVoucher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							checkProVoucher();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						}
					}
				}.start();
			}

		});
		btnVoucherTemp.setVisible(true);
		btnVoucherTemp.setEnabled(true);
		btnVoucherTemp.setName("btnVoucherTemp");
		btnVoucherTemp.setText("临时预制证");
		btnVoucherTemp.setIcon(EASResource.getIcon("tbtn_setting"));
		btnVoucherTemp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							voucherTemp();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						}
					}
				}.start();
			}
		});
		btnVoucherFP.setVisible(true);
		btnVoucherFP.setEnabled(true);
		btnVoucherFP.setName("btnVoucherFP");
		btnVoucherFP.setText("起租发票差额");
		btnVoucherFP.setIcon(EASResource.getIcon("tbtn_setting"));
		btnVoucherFP.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							voucherFP();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						}
					}
				}.start();
			}
		});
		
		btnZJXL.setVisible(true);
		btnZJXL.setEnabled(true);
		btnZJXL.setName("btnZJXL");
		btnZJXL.setText("租金序列排查");
		btnZJXL.setIcon(EASResource.getIcon("tbtn_setting"));
		btnZJXL.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							zjxl();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						} catch (ParseException e) {
							MsgBox.showError(e.getMessage());
						}
					}
					
				}.start();
			}
		});
		btnPrintBill.setVisible(true);
		btnPrintBill.setEnabled(true);
		btnPrintBill.setName("btnPrintBill");
		btnPrintBill.setText("收据打印");
		btnPrintBill.setIcon(EASResource.getIcon("tbtn_setting"));
		btnPrintBill.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							printBill();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						} 
					}
				}.start();
			}
		});
		btnTreatActProType.setVisible(true);
		btnTreatActProType.setEnabled(true);
		btnTreatActProType.setName("btnTreatActProType");
		btnTreatActProType.setText("起租异常划分");
		btnTreatActProType.setIcon(EASResource.getIcon("tbtn_setting"));
		btnTreatActProType.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							treatActProType();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						} 
					}

				}.start();
			}
		});
		
		btnVoucherZXF.setVisible(true);
		btnVoucherZXF.setEnabled(true);
		btnVoucherZXF.setName("btnVoucherZXF");
		btnVoucherZXF.setText("咨询费坐扣");
		btnVoucherZXF.setIcon(EASResource.getIcon("tbtn_setting"));
		btnVoucherZXF.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							voucherZXF();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						}
					}
				}.start();
			}
		});
		btnCheckProVoucher4ZXF.setVisible(true);
		btnCheckProVoucher4ZXF.setEnabled(true);
		btnCheckProVoucher4ZXF.setName("btnCheckProVoucher4ZXF");
		btnCheckProVoucher4ZXF.setText("排查咨询费坐扣");
		btnCheckProVoucher4ZXF.setIcon(EASResource.getIcon("tbtn_setting"));
		btnCheckProVoucher4ZXF.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							checkProVoucher4ZXF();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						}
					}
				}.start();
			}
		});
		
		btnAddSRFB.setVisible(true);
		btnAddSRFB.setEnabled(true);
		btnAddSRFB.setName("btnAddSRFB");
		btnAddSRFB.setText("收入分布累加");
		btnAddSRFB.setIcon(EASResource.getIcon("tbtn_setting"));
		btnAddSRFB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							addSrbf();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						} catch (EASBizException e) {
							MsgBox.showError(e.getMessage());
						}
					}
				}.start();
			}

		});
		
		btnStopSRFB.setVisible(true);
		btnStopSRFB.setEnabled(true);
		btnStopSRFB.setName("btnStopSRFB");
		btnStopSRFB.setText("收入停止确认");
		btnStopSRFB.setIcon(EASResource.getIcon("tbtn_setting"));
		btnStopSRFB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							stopSrbf();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						} catch (EASBizException e) {
							MsgBox.showError(e.getMessage());
						}
					}
				}.start();
			}

		});
		btnCheckSRFB.setVisible(true);
		btnCheckSRFB.setEnabled(true);
		btnCheckSRFB.setName("btnCheckSRFB");
		btnCheckSRFB.setText("收入分布核查");
		btnCheckSRFB.setIcon(EASResource.getIcon("tbtn_setting"));
		btnCheckSRFB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							checkSRFB();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						} 
					}
				}.start();
			}

		});
		
		btnSRFBCS.setVisible(true);
		btnSRFBCS.setEnabled(true);
		btnSRFBCS.setName("btnSRFBCS");
		btnSRFBCS.setText("收入分布批量测算");
		btnSRFBCS.setIcon(EASResource.getIcon("tbtn_setting"));
		btnSRFBCS.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							csSRFB();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						} 
					}
				}.start();
			}

		});
		
		btnRePeriod.setVisible(true);
		btnRePeriod.setEnabled(true);
		btnRePeriod.setName("btnRePeriod");
		btnRePeriod.setText("调整期间");
		btnRePeriod.setIcon(EASResource.getIcon("tbtn_setting"));
		btnRePeriod.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							rePeriod();
						} catch (BOSException e1) {
							MsgBox.showError(e1.getMessage());
						} 
					}
				}.start();
			}

		});
		btnTest.setVisible(true);
		btnTest.setEnabled(true);
		btnTest.setName("btnTest");
		btnTest.setText("测试专用");
		btnTest.setIcon(EASResource.getIcon("tbtn_setting"));
		btnTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							showParams();
						} catch (BOSException e) {
							MsgBox.showError(e.getMessage());
						} catch (UnsupportedEncodingException e) {
							MsgBox.showError(e.getMessage());
						}
					}
				}.start();
			}

		});
		btnCheckFPIsDone.setVisible(true);
		btnCheckFPIsDone.setEnabled(true);
		btnCheckFPIsDone.setName("btnCheckFPIsDone");
		btnCheckFPIsDone.setText("校验票据是否已开");
		btnCheckFPIsDone.setIcon(EASResource.getIcon("tbtn_setting"));
		btnCheckFPIsDone.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							checkFPIsDone();
						} catch (BOSException e) {
							MsgBox.showError(e.getMessage());
						}
					}
				}.start();
			}

		});
		btnSWReturn.setVisible(true);
		btnSWReturn.setEnabled(true);
		btnSWReturn.setName("btnSWReturn");
		btnSWReturn.setText("税务数据回调");
		btnSWReturn.setIcon(EASResource.getIcon("tbtn_setting"));
		btnSWReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							returnINVAndREC();
						} catch (BOSException e) {
							MsgBox.showError(e.getMessage());
						} catch (EASBizException e) {
							MsgBox.showError(e.getMessage());
						} catch (SQLException e) {
							MsgBox.showError(e.getMessage());
						}
					}
				}.start();
			}

		});
		
		
		btnImportSupplier.setVisible(true);
		btnImportSupplier.setEnabled(true);
		btnImportSupplier.setName("btnImportSupplier");
		btnImportSupplier.setText("引入供应商");
		btnImportSupplier.setIcon(EASResource.getIcon("tbtn_setting"));
		btnImportSupplier.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Thread(){
					@Override
					public void run() {
						try {
							importSupplier();
						} catch (BOSException e) {
							MsgBox.showError(e.getMessage());
						} 
					}
				}.start();
			}

		});
	}
	@Override
	public void initUIToolBarLayout() {
		// TODO Auto-generated method stub
		super.initUIToolBarLayout();
		this.toolBar.add(this.tools);
		this.toolBar.add(this.btnCallBack);
		
		this.tools.addAssistMenuItem(this.btnhHstoryName);
		this.tools.addAssistMenuItem(this.btnCheckProVoucher);
		this.tools.addAssistMenuItem(this.btnVoucherTemp);
		this.tools.addAssistMenuItem(this.btnTreatActProType);
		this.tools.addAssistMenuItem(this.btnVoucherZXF);
		this.tools.addAssistMenuItem(this.btnVoucherFP);
		this.tools.addAssistMenuItem(this.btnAddSRFB);
		this.tools.addAssistMenuItem(this.btnStopSRFB);
		this.tools.addAssistMenuItem(this.btnCheckSRFB);
		this.tools.addAssistMenuItem(this.btnSRFBCS);
		this.tools.addAssistMenuItem(this.btnRePeriod);
		this.tools.addAssistMenuItem(this.btnCheckFPIsDone);
		this.tools.addAssistMenuItem(this.btnSWReturn);
		this.tools.addAssistMenuItem(this.btnZJXL);
		this.tools.addAssistMenuItem(this.btnPrintBill);
		this.tools.addAssistMenuItem(this.btnImportSupplier);
		this.tools.addAssistMenuItem(this.btnTest);
		
	}
	private void importSupplier() throws BOSException {
		int sureInitFlag = MsgBox.showConfirm2(null,"导入金融机构，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String supplierStr = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(supplierStr)) {
    		throw new BOSException("请求报文里输入要引入的金融机构信息");
    	}
    	JSONArray arr = null;
    	try {
			arr = JSONObject.parseArray(supplierStr);
		} catch (Exception e) {
			throw new BOSException("请求报文里输入要导入的金融机构信息");
		}
    	if (arr == null || arr.size() == 0) {
    		throw new BOSException("金融机构数据解析为空");
    	}
    	JSONObject json = null;
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	for (int i = 0; i < arr.size(); i++) {
        	try {
				json = (JSONObject) arr.get(i);
			} catch (Exception e) {
				printDetails(sb, "第" + (i + 1) + "个元素解析异常");
				continue;
			}
			String number = json.getString("number");
			String name = json.getString("name");
			String msg = CapitalBizPostFacadeFactory.getRemoteInstance().sysBank("MUANAL" + number, json.toJSONString());
			printDetails(sb,  name + "(" + number + ")导入结果：" + msg);
    	}
    	printDetails(sb, "结束");
	}
	private void csSRFB() throws BOSException {
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String ctNums = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(ctNums)) {
    		throw new BOSException("请求报文里输入要合同号");
    	}
    	String[] split = ctNums.split(";");
		StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	ITenantContract remoteInstance = TenantContractFactory.getRemoteInstance();
    	TenantContractInfo contractInfo = null;
    	StringBuffer flag = null;
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i].trim();
    		if (StringUtils.isEmpty(ctNum)) {
    			continue;
    		}
    		flag = new StringBuffer();
    		flag.append("(").append(i + 1).append("/").append(split.length).append(")").append(ctNum);
    		contractInfo = remoteInstance.getTenantContractCollection("where isLast = 1 and number = '" + ctNum + "'").get(0);
    		if (contractInfo == null) {
    			printDetails(sb,  flag.toString() + "合同未找到对应的合同");
    			continue;
    		}
    		contractInfo.put("culateIncome", true);
    		try {
				remoteInstance.submit(contractInfo);
			} catch (EASBizException e) {
				printDetails(sb,  flag.toString() + "合同测算失败：" + e.getMessage());
				continue;
			}
			printDetails(sb,  flag.toString() + "合同测算收入分布成功");
    	}
    	printDetails(sb, "结束");
	}
	private void checkSRFB() throws BOSException {
		int sureInitFlag = MsgBox.showConfirm2(null,"排查收入分布异常问题，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
    	txtresponseMsg.setMaxLength(100000000);
//		Object pwdObj = txtDescription.getSelectedItemData();
//    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
//    		throw new BOSException("该功能无法使用，请联系管理员！");
//    	}
    	String companyNum = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(companyNum)) {
    		throw new BOSException("请求报文里输入要执行的SQL的公司");
    	}
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
//    	select a.fid from CT_BUS_TenantContract a 
//    	left join T_ORG_COMPANY b
//    	on b.fid = a.cFCompanyID
//    	where a.CFEndDate > N'2025-01-01'
//    	and a.cfislast = 1 and b.fnumber = 'HBZL'
    	MulProcessor.runWithoutCtx(companyNum);
//    	String sqlCount = "/*dialect*/select count(a.fid) total from CT_BUS_TenantContract a "
//			+ " left join T_ORG_COMPANY b "
//			+ " on b.fid = a.cFCompanyID "
//			+ " where a.CFEndDate > N'2025-01-01' "
//			+ " and a.cfislast = 1 and b.fnumber = '" + companyNum + "'";
//		int size = 0;
//		try {
//			IRowSet rowSetTotal = SQLExecutorFactory
//					.getRemoteInstance(sqlCount).executeSQL();
//	
//			while (rowSetTotal.next()) {
//				size = rowSetTotal.getInt(1);
//			}
//		} catch (BOSException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		if (size == 0) {
//			printDetails(sb, sqlCount + "语句未查询到数据");
//			return;
//		}
//	    	String sql = "/*dialect*/select a.fid from CT_BUS_TenantContract a "
//				+ " left join T_ORG_COMPANY b " + " on b.fid = a.cFCompanyID "
//				+ " where a.CFEndDate > N'2025-01-01' "
//				+ " and a.cfislast = 1 and b.fnumber = '" + companyNum + "'";
//	    	List<Object> paramList = new ArrayList<Object>();
//		try {
//			IRowSet rowSet = SQLExecutorFactory.getRemoteInstance(sql)
//					.executeSQL();
//			String groupSQL = null;
//			StringBuilder sb1 = null;
//			Object[] valObj = null;
//			int index = 0;
//			while (rowSet.next()) {
//				index++;
//				printDetails(sb, "正在处理：" + index + "/" + (size + 1));
//				groupSQL = "select a.fid, a.fnumber, a.CFCharge, a.CFConsult, a.CFTotalInterestNoTax , " +
//				" sum(b.CFNoTaxInterest) sumInt, sum(b.CFNoTaxAccrualBud) sumIntYG," +
//				" sum(CFNoTaxHandFee) sumHand, sum(CFNoTaxHandFeeBud) sumHandYG," +
//				" sum(CFNoTaxConsultFee) sumConsult, sum(CFNoTaxConsultFeeBud) sumConsultYG" +
//				" from CT_BUS_TenantContract a inner join  CT_BUS_TenantCRCE b" +
//				" on a.fid = b.fparentid  " +
//				" group by a.fid, a.fnumber, a.CFCharge, a.CFConsult , a.CFTotalInterestNoTax" +
//				" having a.fid = '" + rowSet.getString("fid") + "'";
//				sb1 = new StringBuilder();
//				IRowSet rowSetTemp = SQLExecutorFactory.getRemoteInstance(groupSQL).executeSQL();
//				valObj = new Object[5];
//				valObj[0] = rowSet.getString("fid").toString();
//				while (rowSetTemp.next()) {
//					valObj[1] = rowSetTemp.getString("fnumber");
//					sb1.append(rowSetTemp.getString("fnumber")).append(":");
//					if (rowSetTemp.getBigDecimal("CFTotalInterestNoTax").compareTo(rowSetTemp.getBigDecimal("sumInt")) == 0
//							&& rowSetTemp.getBigDecimal("CFTotalInterestNoTax").compareTo(rowSetTemp.getBigDecimal("sumIntYG")) == 0) {
//						sb1.append("利息:正常:");
//						valObj[2] = "正常";
//					} else {
//						sb1.append("利息:异常:");
//						valObj[2] = "异常";
//					}
//					if (rowSetTemp.getBigDecimal("sumHand").compareTo(rowSetTemp.getBigDecimal("sumHandYG")) == 0
//							&& (rowSetTemp.getBigDecimal("CFCharge").compareTo(BigDecimal.ZERO) == 0 || rowSetTemp.getBigDecimal("sumHand").compareTo(rowSetTemp.getBigDecimal("CFCharge")) < 0)) {
//						sb1.append("手续费:正常:");
//						valObj[3] = "正常";
//					} else {
//						sb1.append("手续费:异常:");
//						valObj[3] = "异常";
//					}
//					if (rowSetTemp.getBigDecimal("sumConsult").compareTo(rowSetTemp.getBigDecimal("sumConsultYG")) == 0
//							&& (rowSetTemp.getBigDecimal("CFConsult").compareTo(BigDecimal.ZERO) == 0 || rowSetTemp.getBigDecimal("sumConsult").compareTo(rowSetTemp.getBigDecimal("CFConsult")) < 0)) {
//						sb1.append("咨询费:正常:");
//						valObj[4] = "正常";
//					} else {
//						sb1.append("咨询费:异常:");
//						valObj[4] = "异常";
//					}
//				}
//				
//		    	paramList.add(valObj);
//				
//			}
//			printDetails(sb, "正在批量更新后台表CT_CUS_CHECKSRFB");
//			StringBuilder sqlSB = new StringBuilder();
//			sqlSB.append(" /*dialect*/ ");
//			sqlSB.append(" insert into CT_CUS_CHECKSRFB(ctid, ctnum, intResut, handResult, consultResult) values(?,?,?,?,?) ");
//			FMIsqlFacadeFactory.getRemoteInstance().executeSql(sqlSB.toString(), paramList.toArray());
//		} catch (BOSException e1) {
//			e1.printStackTrace();
//		} catch (UuidException e1) {
//			e1.printStackTrace();
//		} catch (SQLException e1) {
//			e1.printStackTrace();
//		} catch (EASBizException e) {
//			e.printStackTrace();
//		}
		printDetails(sb, "结束");
		
	}
	private void treatActProType() throws BOSException {
		// TODO Auto-generated method stub
		
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String ctNums = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(ctNums)) {
    		throw new BOSException("请求报文里输入要合同号");
    	}
    	String[] split = ctNums.split(";");
		StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	IChangeManage instance = ChangeManageFactory.getRemoteInstance();
    	StringBuffer sbCE = new StringBuffer();
    	StringBuffer sbZXF = new StringBuffer();
    	StringBuffer sbSFK = new StringBuffer();
    	StringBuffer sbOTHER = new StringBuffer();
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i].trim();
    		if (StringUtils.isEmpty(ctNum)) {
    			continue;
    		}
    		ChangeManageCollection collection = instance.getChangeManageCollection("select id, consultBefore, initialPaymentBefore where contract.number = '" + ctNum + "' and contract.isLast = 1 and description = '合同起租'");
    		if (collection.size() == 0) {
    			printDetails(sb, ctNum + "合同号未找到数据");
    			continue;
    		}
    		if (collection.size() > 1) {
    			printDetails(sb, ctNum + "合同号找到多笔合同");
    			continue;
    		}
    		ChangeManageInfo info = collection.get(0);
    		BigDecimal consult = info.getConsultBefore();
    		BigDecimal initialPayment = info.getInitialPaymentBefore();
    		//差额
    		String ceStr = new com.kingdee.eas.custom.commonutil.utils.GenerateVoucherTempUtil().generateVoucherTemp(info.getId().toString() , "UP_MODEL_TEMPLATE", null, 4);
    		Set<String> typeSet = new HashSet<String>();
    		if (ceStr.length() > 0) {
    			BigDecimal chae = BigDecimal.ZERO;
				try {
					chae = new BigDecimal(ceStr).abs();
				} catch (Exception e) {
					printDetails(sb, ctNum + "合同号处理异常：" + ceStr);
					continue;
				}
    			if (BigDecimal.ONE.compareTo(chae) > 0) {
    				typeSet.add("差额");
    				sbCE.append(ctNum).append(";");
    			} 
    			if (consult != null && consult.compareTo(chae) == 0) {
    				typeSet.add("咨询费");
    				sbZXF.append(ctNum).append(";");
    			}
    			if (initialPayment != null && initialPayment.compareTo(chae) == 0) {
    				typeSet.add("首付款");
    				sbSFK.append(ctNum).append(";");
    			} 
    			printDetails(sb, "[" + (i + 1) + "/" + split.length + "]" + ctNum + "合同号异常类型：" + typeSet.toString());
    		} else {
    			printDetails(sb, "[" + (i + 1) + "/" + split.length + "]" + ctNum + "合同号生成预制证：成功");
    		}
    	}
    	printDetails(sb, "打印汇总");
    	printDetails(sb, "差额");
    	printDetails(sb, sbCE.toString());
    	printDetails(sb, "咨询费");
    	printDetails(sb, sbZXF.toString());
    	printDetails(sb, "首付款");
    	printDetails(sb, sbSFK.toString());
    	printDetails(sb, "结束");
	}
	private void printBill() throws BOSException {
		// TODO Auto-generated method stub
		int sureInitFlag = MsgBox.showConfirm2(null,"收据打印，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String billIDs = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(billIDs)) {
    		throw new BOSException("请求报文里输入要打印的收据ID");
    	}
		String[] split = billIDs.split(";");
		StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	if (split != null && split.length > 0) {
    		printDetails(sb, "批量打印中");
    		PrintingBillFacadeFactory.getRemoteInstance().printByIdArray(split);
    		printDetails(sb, "批量打印结束");
    	} else {
        	printDetails(sb, "输入的收据ID为空");
    	}
    	printDetails(sb, "结束");
	}
	private void zjxl() throws BOSException, ParseException {
		// TODO Auto-generated method stub
		int sureInitFlag = MsgBox.showConfirm2(null,"租金序列排查，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String request = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(request)) {
    		throw new BOSException("请求报文里输入要排查的租金序列");
    	}
    	JSONArray arr = null;
    	try {
			arr = JSONObject.parseArray(request);
		} catch (Exception e) {
			throw new BOSException("请求报文里输入要校验的数组格式的租金序列");
		}
    	if (arr == null || arr.size() == 0) {
    		throw new BOSException("租金序列数据解析为空");
    	}
    	JSONObject json = null;
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	ITenantContractEntry remoteInstance = TenantContractEntryFactory.getRemoteInstance();
    	TenantContractEntryInfo entryInfo = null;
    	ArrayList<String> ctFailList = new ArrayList<String>();
    	for (int i = 0; i < arr.size(); i++) {
        	try {
				json = (JSONObject) arr.get(i);
			} catch (Exception e) {
				printDetails(sb, "第" + (i + 1) + "个元素解析异常");
				continue;
			}
			String ctNum = json.getString("ctNum");
			int qc = json.getIntValue("qc");
			BigDecimal amt = json.getBigDecimal("amt");
			Date revDate = sdf2.parse(json.getString("revDate"));
			entryInfo = remoteInstance.getTenantContractEntryCollection("where parent.isLast = 1 and parent.number = '" + ctNum +"' and issue = " + qc).get(0);
			if (entryInfo == null) {
				printDetails(sb, "合同" + ctNum + "第" + qc +"期未找到对应的数据");
			} else {
//				printDetails(sb, "合同" + ctNum + "第" + qc +"期的实收金额"+ amt + "匹配：成功");
				BigDecimal revRent = entryInfo.getRevRent();
				if (revRent == null || revRent.compareTo(BigDecimal.ZERO) == 0) {
					printDetails(sb, "合同" + ctNum + "第" + qc +"期的实收金额"+ amt + "实收日期" + revDate +"匹配：失败");
				} else {
					if (revRent.compareTo(amt) == 0) {
						printDetails(sb, "合同" + ctNum + "第" + qc +"期的实收金额"+ amt + "实收日期" + revDate +"匹配：成功");
					} else {
						printDetails(sb, "合同" + ctNum + "第" + qc +"期的实收金额"+ amt + "实收日期" + revDate +"匹配：部分成功，实际金额" + revRent);
					}
				}
			}
    	}
    	printDetails(sb, "失败合同：" + ctFailList.toString());
    	printDetails(sb, "结束");
	}
	private void returnINVAndREC() throws BOSException, EASBizException, SQLException {
		// TODO Auto-generated method stub
		int sureInitFlag = MsgBox.showConfirm2(null,"税务数据回调，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String request = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(request)) {
    		throw new BOSException("请求报文里输入要回推的数据");
    	}
    	JSONArray arr = null;
    	try {
			arr = JSONObject.parseArray(request);
		} catch (Exception e) {
			throw new BOSException("请求报文里输入要校验的数组格式的票据报文");
		}
    	if (arr == null || arr.size() == 0) {
    		throw new BOSException("报文数据解析为空");
    	}
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	IMakeInvoiceEntry instance = MakeInvoiceEntryFactory.getRemoteInstance();
    	IReceiptPrintingBill instance2 = ReceiptPrintingBillFactory.getRemoteInstance();
    	JSONObject json = null;
    	ArrayList<?> invoiceList = new ArrayList<Object>();
    	for (int i = 0; i < arr.size(); i++) {
        	try {
				json = (JSONObject) arr.get(i);
			} catch (Exception e) {
				printDetails(sb, "第" + (i + 1) + "个元素解析异常");
				continue;
			}
			String ctNum = json.getString("ctNum");
			String bizNum = json.getString("bizNum");
			BigDecimal amt = json.getBigDecimal("amt");
			String bizType = json.getString("bizType");
			
			if ("发票".equals(bizType)) {
				MakeInvoiceEntryCollection reqEntryCol = instance.getMakeInvoiceEntryCollection("where contractNumber = '" + ctNum + "' and priceTax = " + amt);
				if (reqEntryCol == null || reqEntryCol.size() == 0) {
					printDetails(sb, bizNum + "未找到发票");
				} else if (reqEntryCol.size() > 1) {
					printDetails(sb, bizNum + "找到多个发票");
				} else {
					printDetails(sb, bizNum + "正在回调");
					((ArrayList<Object>) invoiceList).add(reqEntryCol.get(0).getMakeInvoice().getId().toString()); //
				}
			} else if ("收据".equals(bizType)) {
				ReceiptPrintingBillCollection printingBillCol = instance2.getReceiptPrintingBillCollection("where contractNumber.number = '" + ctNum + "' and amount = " + amt);
				if (printingBillCol == null || printingBillCol.size() == 0) {
					printDetails(sb, ctNum + "未找到收据");
				} else if (printingBillCol.size() > 1) {
					printDetails(sb, bizNum + "找到多个收据");
				} else {
					ReceiptPrintingBillInfo printingBillInfo = printingBillCol.get(0);
					if (printingBillInfo.isIsPrint() && !StringUtils.isEmpty(printingBillInfo.getNumber())) {
						printDetails(sb, bizNum + "正在回调");
						ReceiptPrintingBillFactory.getRemoteInstance().afterPrint(printingBillInfo);
					} else {
						printDetails(sb, bizNum + "已开收据，但是未打印或者编号为空");
					}
				}
			} else {
				printDetails(sb, ctNum + "bizType值非法");;
			}
    	}

    	printDetails(sb, "正在回调发票");
    	kpCallBack(invoiceList);
    	printDetails(sb, "结束");
	}
	private void kpCallBack(ArrayList<?> selectedIdValues) throws BOSException, EASBizException, SQLException {
		if (selectedIdValues == null || selectedIdValues.size() == 0) {
			return;
		}
		Map<String, JSONArray> map = BizUpdateUtils.newPackBill2024(null, selectedIdValues, "invoice");
		for (Entry<String, JSONArray> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            String bizSysNo = entry.getKey();
            logger.info("开票回传" + bizSysNo + "系统");
            String data = entry.getValue().toJSONString();
//            new BizInterfaceLogUtils().interfaceEntrance(null, bizSysNo, null, null, data, 6);
            BizInteractLogHelperFacadeFactory.getRemoteInstance().deal(bizSysNo, null, null, data, 6);
		}
		/*
		 * step3：更新税务数据映射
		 * @author&date weishengli&2019-11-15
		 */
		BizUpdateUtils.updateInvoiceMapping(null, selectedIdValues);
	}
	private void checkFPIsDone() throws BOSException {
		// TODO Auto-generated method stub
		int sureInitFlag = MsgBox.showConfirm2(null,"校验税务报文是否已执行，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String request = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(request)) {
    		throw new BOSException("请求报文里输入要校验的票据报文");
    	}
    	JSONArray arr = null;
    	try {
			arr = JSONObject.parseArray(request);
		} catch (Exception e) {
			throw new BOSException("请求报文里输入要校验的数组格式的票据报文");
		}
    	if (arr == null || arr.size() == 0) {
    		throw new BOSException("报文数据解析为空");
    	}
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	JSONObject json = null;
    	IMakeInvoiceReqEntry instance = MakeInvoiceReqEntryFactory.getRemoteInstance();
    	IReceiptPrintingBill instance2 = ReceiptPrintingBillFactory.getRemoteInstance();
    	IInvoiceMapping instance3 = InvoiceMappingFactory.getRemoteInstance();
    	JSONArray arrNew = new JSONArray();
    	for (int i = 0; i < arr.size(); i++) {
        	try {
				json = (JSONObject) arr.get(i);
			} catch (Exception e) {
				printDetails(sb, "第" + (i + 1) + "个元素解析异常");
				continue;
			}
			if (json == null) {
				printDetails(sb, "第" + (i + 1) + "个元素为空");
			} else {
				String fpNum = json.getString("bizID");
				String bizTypeNum = json.getString("bizTypeNumber");
				String produceName = json.getString("produceName");
				BigDecimal amt = json.getBigDecimal("amount");
				String result = "已开票据";
				if ("INV".equals(bizTypeNum)) {
					MakeInvoiceReqEntryCollection reqEntryCol = instance.getMakeInvoiceReqEntryCollection("where productName = '" + produceName +"' and priceIncludingTax = " + amt);
					if (reqEntryCol == null || reqEntryCol.size() == 0) {
						//未开票
						arrNew.add(json);
						result = "未开票据";
						//查看映射关系
						InvoiceMappingInfo mappingInfo = instance3.getInvoiceMappingCollection("select transNo where invoiceTaskId = '" + fpNum +"'").get(0);
						if (mappingInfo != null) {
							String transNo = mappingInfo.getTransNo();
							result = result + "且交易码为:" + transNo;
						}
					} else if (reqEntryCol.size() > 1) {
						result = "可能开多张发票";
					}
				} else if ("REC".equals(bizTypeNum)) {
					ReceiptPrintingBillCollection printingBillCol = instance2.getReceiptPrintingBillCollection("where description = '" + produceName +"' and amount = " + amt);
					if (printingBillCol == null || printingBillCol.size() == 0) {
						//未开收据
						arrNew.add(json);
						result = "未开票据";
						InvoiceMappingInfo mappingInfo = instance3.getInvoiceMappingCollection("select transNo where invoiceTaskId = '" + fpNum +"'").get(0);
						if (mappingInfo != null) {
							String transNo = mappingInfo.getTransNo();
							result = result + "且交易码为:" + transNo;
						}
					} else if (printingBillCol.size() > 1) {
						result = "可能开多张收据";
					}
				} else {
					result = "bizTypeNumber值非法";
				}
				printDetails(sb, fpNum + ":" + result);
			}
    	}
    	printDetails(sb, "结束");
    	String formatJsonStr = JSON.toJSONString(arrNew,
				SerializerFeature.PrettyFormat,
				SerializerFeature.WriteMapNullValue,
				SerializerFeature.WriteDateUseDateFormat);
    	txtrequestMsg.setText(formatJsonStr);
    	
	}
	private void rePeriod() throws BOSException {
		// TODO Auto-generated method stub
		int sureInitFlag = MsgBox.showConfirm2(null,"调整凭证期间，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String voucherNos = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(voucherNos)) {
    		throw new BOSException("请求报文里输入要操作的凭证号");
    	}
    	String periodStr = txteleasingCode.getText();
    	if (StringUtils.isEmpty(periodStr)) {
    		throw new BOSException("请求交易码里输入要调整的期间");
    	}
    	
    	PeriodInfo periodInfo = PeriodFactory.getRemoteInstance().getPeriodCollection("where number = '" + periodStr + "'").get(0);
    	if (periodInfo == null) {
    		throw new BOSException(periodStr + "未找到对应的期间");
    	}
    	
    	String[] split = voucherNos.split(";");
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	String fieldStr = this.txtclientIP.getText();
    	String field = "number";
    	if (!StringUtils.isEmpty(fieldStr)) {
    		field = fieldStr;
    	}
    	printDetails(sb, "通过" + field + "字段匹配凭证信息，如果需要通过其他字段请修改访问IP字段");
    	IVoucher instance = VoucherFactory.getRemoteInstance();
    	IVoucherEntry instance1 = VoucherEntryFactory.getRemoteInstance();
    	IVoucherAssistRecord instance2 = VoucherAssistRecordFactory.getRemoteInstance();
    	SelectorItemCollection sic = new SelectorItemCollection();
    	sic.add(new SelectorItemInfo("period"));
    	sic.add(new SelectorItemInfo("bizDate"));
    	sic.add(new SelectorItemInfo("bookedDate"));
    	

    	sic.add(new SelectorItemInfo("entries.id"));

    	sic.add(new SelectorItemInfo("entries.assistRecords.id"));
//    	sic.add(new SelectorItemInfo("entries.assistRecords.bizDate"));
    	

		EntityViewInfo evi = new EntityViewInfo();
		evi.setSelector(sic);
		
		SelectorItemCollection sic1 = new SelectorItemCollection();
    	sic1.add(new SelectorItemInfo("period"));
    	
    	SelectorItemCollection sic2 = new SelectorItemCollection();
    	sic2.add(new SelectorItemInfo("period"));
    	sic2.add(new SelectorItemInfo("bizDate"));
    	
    	for (int i = 0; i < split.length; i++) {
    		String voucherNum = split[i];
    		FilterInfo filter = new FilterInfo();
        	filter.getFilterItems().add(new FilterItemInfo(field, voucherNum, CompareType.EQUALS));
        	filter.getFilterItems().add(new FilterItemInfo("bizStatus", 0, CompareType.EQUALS));
        	evi.setFilter(filter);
        	VoucherCollection collection = instance.getVoucherCollection(evi);
    		if (collection.size() == 0) {
    			printDetails(sb, "处理失败：" + voucherNum + "未找到暂存的凭证");
    			continue;
    		}
    		if (collection.size() > 1) {
    			printDetails(sb, "处理失败：" + voucherNum + "找到多笔的凭证");
    			continue;
    		}
    		VoucherInfo info = collection.get(0);
    		info.setPeriod(periodInfo);
    		info.setBizDate(periodInfo.getEndDate());
    		info.setBookedDate(periodInfo.getEndDate());
    		
    		VoucherEntryCollection entries = info.getEntries();
    		for (int j = 0; j < entries.size(); j++) {
    			VoucherEntryInfo entryInfo = entries.get(j);
    			entryInfo.setPeriod(periodInfo);
    			try {
    				instance1.updatePartial(entryInfo, sic1);
        		} catch (EASBizException e) {
					printDetails(sb, "处理失败：" + voucherNum + "更新分录" + (j + 1) + "行报错：" + e.getMessage());
	    			continue;
				}
    			VoucherAssistRecordCollection assistRecords = entryInfo.getAssistRecords();
    			for (int z = 0; z < assistRecords.size(); z++) {
    				VoucherAssistRecordInfo assistRecordInfo = assistRecords.get(z);
    				assistRecordInfo.setBizDate(periodInfo.getEndDate());
    				assistRecordInfo.setPeriod(periodInfo);
    				try {
						instance2.updatePartial(assistRecordInfo, sic2);
					} catch (EASBizException e) {
						printDetails(sb, "处理失败：" + voucherNum + "更新辅助账" + (z + 1) + "行报错：" + e.getMessage());
		    			continue;
					}
    			}
    		}
			try {
				instance.updatePartial(info, sic);
			} catch (EASBizException e) {
				printDetails(sb, "处理失败：" + voucherNum + "更新报错：" + e.getMessage());
    			continue;
			}
			printDetails(sb, "处理成功：" + voucherNum);
    	}
    	printDetails(sb, "结束");
	}
	private void addSrbf() throws BOSException, EASBizException {
		int sureInitFlag = MsgBox.showConfirm2(null,"收入分布累加，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		// TODO Auto-generated method stub
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String inputBillId = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(inputBillId)) {
    		throw new BOSException("请求报文里输入要操作的合同号");
    	}
    	IIncomeDistributionEntry instance2 = IncomeDistributionEntryFactory.getRemoteInstance();
    	String[] split = inputBillId.split(";");
    	StringBuffer sb = new StringBuffer();
    	Set<String> doList = new HashSet<String>();
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i];
    		if (doList.contains(ctNum)) {
    			printDetails(sb, ctNum + "合同号本次已处理，跳过");
    			continue;
    		}
    		doList.add(ctNum);
    		IncomeDistributionEntryCollection srfbEntry = instance2.getIncomeDistributionEntryCollection("where period = '202501' and distributionSum > 0 and parent.bizNumber.number = '" 
    				+ ctNum + "'");
        	
    		if (srfbEntry.size() == 0) {
    			printDetails(sb, ctNum + "合同号未找到数据");
    			continue;
    		}
    		
    		for (int j = 0; j < srfbEntry.size(); j++) {
    			//处理
    			
    			printDetails(sb, addSrfbDetails(srfbEntry.get(j), ctNum));
    		}
    	}
    	
    	printDetails(sb, "合同刷新收入分布结束");
	}
	private void stopSrbf() throws BOSException, EASBizException {
		int sureInitFlag = MsgBox.showConfirm2(null,"收入分布停止确认，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		// TODO Auto-generated method stub
		txtresponseMsg.setMaxLength(100000000);
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String inputBillId = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(inputBillId)) {
    		throw new BOSException("请求报文里输入要操作的合同号");
    	}
    	String periodStr = txteleasingCode.getText();
    	if (StringUtils.isEmpty(periodStr)) {
    		throw new BOSException("请求交易码里输入要清空收入的期间");
    	}
    	IIncomeDistributionEntry instance2 = IncomeDistributionEntryFactory.getRemoteInstance();
    	String[] split = inputBillId.split(";");
    	StringBuffer sb = new StringBuffer();
    	SelectorItemCollection sc = new SelectorItemCollection();
		sc.add("distributionSum");
		Set<String> doList = new HashSet<String>();
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i];
    		if (doList.contains(ctNum)) {
    			printDetails(sb, ctNum + "合同号本次已处理，跳过");
    			continue;
    		}
    		doList.add(ctNum);
    		IncomeDistributionEntryCollection srfbEntryC = instance2.getIncomeDistributionEntryCollection("where period >= '" + periodStr + "' and distributionSum <> 0 and parent.bizNumber.number = '" 
    				+ ctNum + "'");
    		if (srfbEntryC.size() == 0) {
    			printDetails(sb, ctNum + "合同号未找到数据");
    			continue;
    		}
    		for (int j = 0; j < srfbEntryC.size(); j++) {
    			IncomeDistributionEntryInfo entryInfo = srfbEntryC.get(j);
    			entryInfo.setDistributionSum(BigDecimal.ZERO);
    			instance2.updatePartial(entryInfo, sc);
    		}
    		printDetails(sb, ctNum + "合同号处理结束");
    	}
    	printDetails(sb, "合同停止收入分布结束");
	}

	private String addSrfbDetails(IncomeDistributionEntryInfo entryInfo,
			String ctNum) throws BOSException, EASBizException {
		StringBuffer sb = new StringBuffer();
		IIncomeDistributionEntry instance2 = IncomeDistributionEntryFactory.getRemoteInstance();
		// TODO Auto-generated method stub
		BigDecimal amt1 = entryInfo.getDistributionSum();
		incomeType type = entryInfo.getIncomeType();
		IncomeDistributionEntryCollection entryCol = instance2.getIncomeDistributionEntryCollection("where period = '202502' and parent.bizNumber.number = '" 
    				+ ctNum + "' and incomeType = '" + type.getValue() + "'");
		SelectorItemCollection sc = new SelectorItemCollection();
		sc.add("distributionSum");
		if (entryCol == null || entryCol.size() == 0) {
			sb.append("202502期无数据，已新增");
			//如果为空，则新增
			IncomeDistributionEntryInfo entry02 = (IncomeDistributionEntryInfo) entryInfo.clone();
			entry02.setId(BOSUuid.create("24520A1E"));
			entry02.setPeriod("202502");
			entry02.setDistributionSum(amt1);
			entry02.setSeq(entryInfo.getSeq() + 3);
			instance2.addnew(entry02);
		} else {
			//累加
			IncomeDistributionEntryInfo entry02 = entryCol.get(0);
			sb.append("202502期有数据，已累加");
			entry02.setDistributionSum(amt1.add(entry02.getDistributionSum()));
			instance2.updatePartial(entry02, sc);
		}
		entryInfo.setDistributionSum(BigDecimal.ZERO);
		instance2.updatePartial(entryInfo, sc);
		return "合同" + ctNum + type.getAlias() + "已处理：" + sb.toString();
	}

	private void callBack() throws Exception {
		int sureInitFlag = MsgBox.showConfirm2(null,"重新执行报文，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		StatusEnum status = (StatusEnum)this.status.getSelectedItem();
		if (StatusEnum.SUCCESS.equals(status)) {
			MsgBox.showInfo("成功数据不支持回调");
			abort();
		}
		String requestMsg = this.txtrequestMsg.getText();
		if (StringUtils.isEmpty(requestMsg)) {
			MsgBox.showInfo("请求报文数据为空，回调失败");
			abort();
		}
		String[] requestMsgArr = requestMsg.split("__");
		if (requestMsgArr.length == 2) {
			// 文件存储的requestMsg
			String filePath = requestMsgArr[1];
			requestMsg = CommonUtilFacadeFactory.getRemoteInstance()
					.getTxtContents(filePath);
			if (requestMsg == null) {
				MsgBox.showInfo("报文文件解析失败，目录：" + filePath + "，回调失败");
				abort();
			}
		}
		String methodName = (String)this.txtDescription.getSelectedItemData();
		if (StringUtils.isEmpty(methodName)) {
			MsgBox.showInfo("描述中的方法不存在，回调失败");
			abort();
		}
		String eleasingCode = this.editData.getEleasingCode();

		ICapitalBizPostFacade remoteInstance = CapitalBizPostFacadeFactory
				.getRemoteInstance();
		Class class1 = remoteInstance.getClass();
		class1.getMethods();
		Method method2 = class1.getMethod(methodName, String.class,
				String.class);
		// method2.invoke(remoteInstance, origCode + "复" + total, requestMsg);
		method2.invoke(remoteInstance, eleasingCode, requestMsg);
		MsgBox.showInfo("执行结束");
//		this.loadFields();
	}

	/**
	 * output loadFields method
	 */
	public void loadFields() {
		super.loadFields();
	}

	/**
	 * output storeFields method
	 */
	public void storeFields() {
		super.storeFields();
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface()
			throws Exception {
		return com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory
				.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData() {
		com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo objectValue = new com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo();
		objectValue
				.setCreator((com.kingdee.eas.base.permission.UserInfo) (com.kingdee.eas.common.client.SysContext
						.getSysContext().getCurrentUser()));

		Map map = getUIContext();
		Object interfaceType = map.get("interfaceType");

		if (interfaceType != null) {

			objectValue.setName(interfaceType.toString());
			objectValue.setBizDate(new Date());
			objectValue.put("prefix", "JKRZ");
			String num = null;
			try {
				num = CommonUtilFacadeFactory.getRemoteInstance().getCustomNum(
						objectValue, 6);
			} catch (EASBizException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (StringUtils.isEmpty(num)) {
				MsgBox.showError("编码初始化失败，请联系管理员！");
				SysUtil.abort();
			}
			objectValue.setNumber(num);
		}

		return objectValue;
	}
	
	private void printDetails(StringBuffer details, String text){
		StringBuffer temp = new StringBuffer();
		temp.append("[").append(sdf.format(new Date())).append("]").append(text).append("\n");
		details.insert(0, temp.toString());
		txtresponseMsg.setText(details.toString());
//		txtresponseMsg.setCaretPosition(txtresponseMsg.getDocument().getLength());
	}
	
	private void checkProVoucher4ZXF() throws BOSException {
		int sureInitFlag = MsgBox.showConfirm2(null,"排查咨询费坐扣，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		// TODO Auto-generated method stub
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "正在查询起租未生成预制证的数据");
    	StringBuilder sql = new StringBuilder();
		sql.append(" /*dialect*/ ");
		sql.append(" select .a.fid from CT_BUS_ChangeManage a ");
		sql.append(" left join CT_BUS_ActProVoucher b ");
		sql.append(" on a.fid = b.FSourceBillID ");
		sql.append(" where ");
		sql.append(" 	a.cfisStart = 1 and ");
		sql.append(" 	a.cfisxw = 0 and ");
		sql.append(" 	a.fcreateTime > '");
		sql.append(initDateByMonth());
		sql.append("' and ");
		sql.append(" 	a.FSourceFunction is null and  ");
		sql.append(" 	b.fid is null ");
		sql.append(" 	order by a.fcreateTime asc ");
		IRowSet rowSet = SQLExecutorFactory.getRemoteInstance(sql.toString()).executeSQL();
		
		
    	List<String> billIdList = new ArrayList<String>();
    	try {
			while (rowSet.next()) {
				billIdList.add(rowSet.getString("fid"));
			}
		} catch (SQLException e) {
			printDetails(sb, "SQL执行异常");
			return;
		}
		if (billIdList.size() == 0) {
			printDetails(sb, "无数据");
			return;
			
		} 
		printDetails(sb, "存在未生成预制证的起租，" + billIdList.size() + "条");
		IChangeManage instance = ChangeManageFactory.getRemoteInstance();
		for (int i = 0; i < billIdList.size(); i++) {
			String qzId = billIdList.get(i);
			ChangeManageInfo qzInfo = instance.getChangeManageCollection("select contract.number where id = '" + qzId +"'").get(0);
			
			String ctNunm = qzInfo.getContract().getNumber();		
			printDetails(sb, "正在处理第" + (i + 1) + "条起租，合同号：" + ctNunm);
			
		}
		
    	String inputBillId = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(inputBillId)) {
    		throw new BOSException("请求报文里输入要生成预制证的单据ID");
    	}
    	
    	
    	String[] split = inputBillId.split(";");
    	printDetails(sb, "咨询费坐扣开始，共" + split.length + "笔合同");
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i];
    		ChangeManageCollection collection = instance.getChangeManageCollection("select id where contract.number = '" + ctNum + "'");
    		if (collection.size() == 0) {
    			printDetails(sb, ctNum + "合同号未找到数据");
    			continue;
    		}
    		if (collection.size() > 1) {
    			printDetails(sb, ctNum + "合同号扎到多笔合同");
    			continue;
    		}
    		ChangeManageInfo info = collection.get(0);
    		String generateVoucherTemp = new com.kingdee.eas.custom.commonutil.utils.GenerateVoucherTempUtil().generateVoucherTemp(info.getId().toString() , "UP_MODEL_TEMPLATE", null, 2);
    		if (generateVoucherTemp.length() > 0) {
    			printDetails(sb, ctNum + "合同号生成预制证异常：" + generateVoucherTemp);
    		} else {
    			printDetails(sb, ctNum + "合同号生成预制证结束");
    		}
    	}
    	
    	printDetails(sb, "生成预制证结束");
	}
	private void voucherZXF() throws BOSException {
		// TODO Auto-generated method stub
		int sureInitFlag = MsgBox.showConfirm2(null,"咨询费坐扣，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String inputBillId = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(inputBillId)) {
    		throw new BOSException("请求报文里输入要生成预制证的合同号");
    	}
    	
    	IChangeManage instance = ChangeManageFactory.getRemoteInstance();
    	String[] split = inputBillId.split(";");
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "咨询费坐扣开始，共" + split.length + "笔合同");
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i];
    		ChangeManageCollection collection = instance.getChangeManageCollection("select id where contract.number = '" + ctNum + "' and contract.isLast = 1");
    		if (collection.size() == 0) {
    			printDetails(sb, ctNum + "合同号未找到数据");
    			continue;
    		}
    		if (collection.size() > 1) {
    			printDetails(sb, ctNum + "合同号扎到多笔合同");
    			continue;
    		}
    		ChangeManageInfo info = collection.get(0);
    		String generateVoucherTemp = new com.kingdee.eas.custom.commonutil.utils.GenerateVoucherTempUtil().generateVoucherTemp(info.getId().toString() , "UP_MODEL_TEMPLATE", null, 2);
    		if (generateVoucherTemp.length() > 0) {
    			printDetails(sb, "[" + i + "/" + split.length + "]" + ctNum + "合同号生成预制证异常：" + generateVoucherTemp);
    		} else {
    			printDetails(sb, "[" + i + "/" + split.length + "]" + ctNum + "合同号生成预制证结束");
    		}
    	}
    	
    	printDetails(sb, "生成预制证结束");
	}
	private void voucherTemp() throws BOSException {
		int sureInitFlag = MsgBox.showConfirm2(null,"生成临时预制证，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		// TODO Auto-generated method stub
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String inputBillId = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(inputBillId)) {
    		throw new BOSException("请求报文里输入要生成预制证的合同号");
    	}
    	//凭证模板编码
    	String voucherTempNum = txteleasingCode.getText();
    	if (StringUtils.isEmpty(voucherTempNum)) {
    		voucherTempNum = "UP_MODEL_TEMPLATE";
    	}
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始生成临时预制证");
    	String generateVoucherTemp = new com.kingdee.eas.custom.commonutil.utils.GenerateVoucherTempUtil().generateVoucherTemp(inputBillId, voucherTempNum, null, 1);
		if (generateVoucherTemp.length() > 0) {
			printDetails(sb, "生成预制证异常：" + generateVoucherTemp);
		} else {
			printDetails(sb, "生成预制证结束");
		}
	}
	private void voucherFP() throws BOSException {
		int sureInitFlag = MsgBox.showConfirm2(null,"起租凭证发票差额，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
		// TODO Auto-generated method stub
		Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	String inputBillId = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(inputBillId)) {
    		throw new BOSException("请求报文里输入要生成预制证的单据ID");
    	}
    	
    	IChangeManage instance = ChangeManageFactory.getRemoteInstance();
    	String[] split = inputBillId.split(";");
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "起租发票差额开始，共" + split.length + "笔合同");
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i];
    		ChangeManageCollection collection = instance.getChangeManageCollection("select id where contract.number = '" + ctNum + "' and contract.isLast = 1");
    		if (collection.size() == 0) {
    			printDetails(sb, ctNum + "合同号未找到数据");
    			continue;
    		}
    		if (collection.size() > 1) {
    			printDetails(sb, ctNum + "合同号找到多笔合同");
    			continue;
    		}
    		ChangeManageInfo info = collection.get(0);
    		String generateVoucherTemp = new com.kingdee.eas.custom.commonutil.utils.GenerateVoucherTempUtil().generateVoucherTemp(info.getId().toString() , "UP_MODEL_TEMPLATE", null, 3);
    		if (generateVoucherTemp.length() > 0) {
    			printDetails(sb, "[" + i + "/" + split.length + "]" + ctNum + "合同号生成预制证异常：" + generateVoucherTemp);
    		} else {
    			printDetails(sb, "[" + i + "/" + split.length + "]" + ctNum + "合同号生成预制证结束");
    		}
    	}
    	printDetails(sb, "结束");
	}
    private void toProVoucher() throws BOSException, EASBizException{
    	txtresponseMsg.setMaxLength(100000000);
    	Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	Date startDate = new Date();
    	String inputNum = txtrequestMsg.getText();
    	int collectionSize = 50;
    	if (!StringUtils.isEmpty(inputNum) && isNumeric(inputNum)) {
    		collectionSize = Integer.valueOf(inputNum);
    	}
    	StringBuffer details = new StringBuffer();
    	printDetails(details, "开始处理收款核销生成预制证");
    	printDetails(details, "本次默认最多处理" + collectionSize + "条数据（如果需要调整，在请求报文框里输入对应的条数）");
    	String NO_NEED_EXEC = "不符合执行要求";
    	
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_SKHX";
    	//收款核销单
    	List<String> revVerifyIdList = new ArrayList<String>();
    	printDetails(details, "查询本月未生成预制证的收款核销单");
    	String searchSql = 
    		" select fid from CT_BIL_RevVerify " +
    		" where cfreceiptamount = cfsumclaimamount " +
			" and fcreateTime >= '" + initDateByMonth() + "' " +
//			" and fcreateTime >= '2021-01-01 00:00:00' " +
			" and fid not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%项目收款%' ) ";
    	IRowSet rowSet = SQLExecutorFactory.getRemoteInstance(searchSql).executeSQL();
    	int index = 0;
    	
    	String fid = null;
    	int totalCount = 0, succsCount = 0, errorCount = 0;
    	try {
    		while(rowSet.next()) {
    			index++;
    			if (index > collectionSize) {
    				break;
    			}
    			fid = rowSet.getString("fid");
        		revVerifyIdList.add(fid);
        	}
    	} catch (Exception ex) {
    		throw new BOSException(ex);
    	}
    	totalCount = revVerifyIdList.size();
    	printDetails(details, "本次生成预制证的收款核销单有：" + totalCount + "条");
    	if (totalCount > 0) {
        	//更新特殊标记
//        	if(revVerifyIdList.size() <= collectionSize){
//        		collectionSize = revVerifyIdList.size();
//        	}
        	//遍历更新
//        	int successNumber = 0;
        	ISqlFacade sqlFacade = SqlFacadeFactory.getRemoteInstance();
//        	for (int i = 0; i < revVerifyIdList.size(); i++) {
//        		String updateSql = "update CT_BIL_RevVerify set FDescription = '"+specialFlag+"' where FID = '"+revVerifyIdList.get(i)+"'";
//        		int executeSql = sqlFacade.executeSql(updateSql);
//        		successNumber += executeSql;
//        	}
        	printDetails(details, "批量标记本次生成预制证的收款核销标记为：" + specialFlag);
        	String updateSql = "update CT_BIL_RevVerify set FDescription = '"+specialFlag+"' where FID in (" + getInCond(revVerifyIdList) + ")";
        	int executeSql = sqlFacade.executeSql(updateSql);
        	printDetails(details, "本次生成预制证的收款核销更新特殊标记结束，共："+executeSql+"条记录！");
        	logger.info("时间："+sdf.format(new Date())+"，收款核销事务更新特殊标记，共："+executeSql+"条记录！");
        	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
        	IRevVerify revVerifyRemote = RevVerifyFactory.getRemoteInstance();
        	//只查询当月前后一月的满足条件的数据-查询特殊标记数据
        	printDetails(details, "查询特殊标记为"+specialFlag+"的收款核销单");
    		RevVerifyCollection revVerifyCollectionSpecial = revVerifyRemote.getRevVerifyCollection("select id, entrys.bizNumber.id, entrys.bizNumber.tenBizType.id, entrys.bizNumber.tenBizType.number where description = '"+specialFlag+"'");
    		printDetails(details, "一共：" + revVerifyCollectionSpecial.size() + "条");
    		RevVerifyInfo info = null;
    		RevVerifyEntryCollection entrys = null;
    		TenantContractInfo bizNumber = null;
    		SelectorItemCollection sc2 = new SelectorItemCollection();
    		sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    		CoreBaseCollection updateCol = new CoreBaseCollection();
    		revVerifyIdList = new ArrayList<String>();
    		printDetails(details, "开始遍历循环生成预制证");
        	for (int i = 0; i < revVerifyCollectionSpecial.size(); i++) {
        		String tempTypeStr = "Eleasing_BizChage_ReceiptManagement";
    	    		/*
    				 * 保理、委贷、租赁区分
    				 * @date 2019.11.07
    				 * @author weishengli
    				 */
    				//业务类型判断·默认为租赁
//        		    info = revVerifyRemote.getRevVerifyInfo("select *,entrys.*,entrys.bizNumber.tenBizType.* where id = '"+revVerifyCollectionSpecial.get(i).getId().toString()+"'");
        			info = revVerifyCollectionSpecial.get(i);
        		    entrys = info.getEntrys();
    				for (int j = 0; j < entrys.size(); j++) {
    					bizNumber = entrys.get(j).getBizNumber();
    					if(bizNumber != null){
    						if("YWLX_3".equals(bizNumber.getTenBizType().getNumber())){//委贷
    							tempTypeStr = "Eleasing_BizChage_ReceiptManagementWD";
    						}else if("YWLX_4".equals(bizNumber.getTenBizType().getNumber())){//保理
    							tempTypeStr = "Eleasing_BizChage_ReceiptManagementBl";
    						}
    					}
    				}
    				printDetails(details, "正在处理" + (i + 1) + "/" + totalCount + "，单据ID为：" + info.getId().toString() + "预制证模板为：" + tempTypeStr);
    				//不同的模板处理
    				String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(info.getId().toString(),tempTypeStr, null);
//        			String errorMsg = new ProVoucherUtils().generateVoucherTemp(info.getId().toString(),tempTypeStr);
        			printDetails(details, "生成预制证结束，响应结果为（如果成功无响应结果）：" + errorMsg);
        			if (errorMsg.length() > 0) {
//        				//2020-02-17 反写原始单据字段，提供错误信息提示
//        				info.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
//            			//更新字段·分录
//        				
//        				//数据库更新
//        				revVerifyRemote.updatePartial(info,sc2);
        				//执行失败，释放特殊标记
        				revVerifyIdList.add(info.getId().toString());
        				printDetails(details, "生成预制证失败，本单加入释放特殊标记集合中");
//        				String updateSql = "update CT_BIL_RevVerify set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+info.getId().toString()+"'";
//        				sqlFacade.executeSql(updateSql);
        				errorCount++;
        			}
        			else {
//        				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
//        				info.setErrorMsg4Voucher("");
//        				//数据库更新
//        				revVerifyRemote.updatePartial(info,sc2);
        				succsCount++;
        			}
        			info.setErrorMsg4Voucher(errorMsg);
        			updateCol.add(info);
        			
        	}
        	if (revVerifyIdList.size() > 0) {
        		printDetails(details, "批量释放生成预制证失败的收款核销单特殊标记");
            	updateSql = "update CT_BIL_RevVerify set FDescription = '" + NO_NEED_EXEC + "' where FID in (" + getInCond(revVerifyIdList) + ")";
            	int result = sqlFacade.executeSql(updateSql);
            	printDetails(details, "批量释放生成预制证失败的收款核销单特殊标记结束，共：" + result + "条记录！");
        	}
        	printDetails(details, "批量更新收款核销errorMsg4Voucher字段");
    		revVerifyRemote.updateBatchData(updateCol);
    	}
    	
		long spentTime = new Date().getTime() - startDate.getTime();
		String spentStr= (spentTime/60000)+"分"+ ((spentTime%60000)/1000)+"秒"+(spentTime%1000)+"毫秒";
		printDetails(details, "收款核销预制证生成结束，共处理" + totalCount + "条，成功" + succsCount + "条，失败" + errorCount + "条，耗时：" + spentStr);
    }
    
	public static String getInCond(List<String> idList) {
  		StringBuffer sb = new StringBuffer();
  		for(int i = 0;i < idList.size(); i++){
  	  		if (i == idList.size() - 1) {
  	  			sb.append("'" + idList.get(i) + "'");
  	  		}else{
  	  			sb.append("'" + idList.get(i) + "',");
  	  		}
  	  	}
  	  	return sb.toString();
  	}
	public static boolean isNumeric(String str) {
		Pattern pattern = Pattern.compile("^(\\-|\\+)?\\d+(\\.\\d+)?$");
		Matcher isNum = pattern.matcher(str);
		if (!isNum.matches()) {
			return false;
		}
		Double qty = new Double(str);
		/*if (qty == 0) {
			return false;
		}*/
		return true;
	}
    public static  String initDateByMonth(){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.add(Calendar.MONTH, -1);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		return sdf.format(calendar.getTime());
	}
    
    private void checkProVoucher() throws BOSException{
    	int sureInitFlag = MsgBox.showConfirm2(null,"校验预制证，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
    	StringBuffer csvSb = new StringBuffer("凭证日期,公司简称,单据编号,事项,失败原因\n");
    	txtresponseMsg.setMaxLength(100000000);
    	Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	int totalCount = 0, succsCount = 0, errorCount = 0;
    	Date startDate = new Date();
    	String inputNum = txtrequestMsg.getText();
    	
    	StringBuffer details = new StringBuffer();
    	printDetails(details, "开始核对预制证");
    	IActProVoucher remoteInstance = ActProVoucherFactory.getRemoteInstance();
//    	select * from CT_BUS_ActProVoucher where fid ='IBUAAAB5dj7p5yls'
    	String oql = "select number, company.id, company.number, company.CU.id, voucherDate, event, "
    			+ " entrys.credit, entrys.debit, entrys.account.number, entrys.account.isLeaf, "
    		 	+ " entrys.seq, entrys.asstActTypeID1, entrys.asstActTypeID2, "
    			+ " entrys.account.isGFreeze, entrys.account.isSelfFreeze, entrys.account.CAA.count, "
    			+ " entrys.asstAccount1.id, entrys.asstAccount1.name, entrys.asstAccount2.id, entrys.asstAccount2.name "
    			+ " where voucherState = '2'";
    	if (!StringUtils.isEmpty(inputNum)) {
    		oql = oql + " and " + inputNum;
    	}
    	
		ActProVoucherCollection actProVoucherCollection = null;
		try {
			actProVoucherCollection = remoteInstance.getActProVoucherCollection(oql + " order by voucherDate desc");
		} catch (Exception e1) {
			MsgBox.showError("条件（" + inputNum + "）格式错误，无法查询预制证");
			SysUtil.abort();
		}
		ActProVoucherInfo actProVoucherInfo = null;
		if (actProVoucherCollection != null) {
			totalCount = actProVoucherCollection.size();
			double percent = 0d;
			for (int i = 0; i < totalCount; i++) {
				percent = (i + 1) /(totalCount*0.01);
				txtclientIP.setText("整体进度：" + String.format("%.2f", percent) +  "%");
				actProVoucherInfo = actProVoucherCollection.get(i);
				txteleasingCode.setText(actProVoucherInfo.getNumber() + "【" + actProVoucherInfo.getEvent() + "】");
				try {
					checkProVoucherHead(actProVoucherInfo);
					checkProVoucherEntry(actProVoucherInfo);
				} catch (EASBizException e) {
					printDetails(details, actProVoucherInfo.getNumber() + "【" + actProVoucherInfo.getEvent() + "】校验失败：" + e.getMessage());
					errorCount++;
					genCSVOutContent(csvSb, actProVoucherInfo.getVoucherDate(), actProVoucherInfo.getCompany().getNumber(), actProVoucherInfo.getNumber(), actProVoucherInfo.getEvent(), e.getMessage());
					continue;
				}
				succsCount++;
				printDetails(details, actProVoucherInfo.getNumber() + "【" + actProVoucherInfo.getEvent() + "】校验成功");
			}
		}
		
    	long spentTime = new Date().getTime() - startDate.getTime();
		String spentStr= (spentTime/60000)+"分"+ ((spentTime%60000)/1000)+"秒"+(spentTime%1000)+"毫秒";
		
		printDetails(details, "收款核销预制证生成结束，共处理" + totalCount + "条，成功" + succsCount + "条，失败" + errorCount + "条，耗时：" + spentStr);
		if (errorCount > 0) {
			FileSystemView fsv = FileSystemView.getFileSystemView();
			File com = fsv.getHomeDirectory();
			//桌面路径
			String desktop = com.getPath();
			String fileName = "预制证核对结果" + System.currentTimeMillis() + ".csv";
			try {
				File file = new File(desktop + java.io.File.separator + fileName);
				BufferedWriter writer = new BufferedWriter(new FileWriter(file));
				writer.write(csvSb.toString());
				writer.flush();
				writer.close();
				Desktop.getDesktop().open(file);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
   
    }
    private void genCSVOutContent(StringBuffer csvSb, Date voucherDate, String companyNum, String voucherNum, String voucherEvent, String msg){
    	csvSb.append(voucherDate).append(",")
    		.append(companyNum).append(",")
    		.append(voucherNum).append(",")
    		.append(voucherEvent).append(",")
    		.append(msg).append("\n");
    }
    private void checkProVoucherHead(ActProVoucherInfo voucherInfo) throws EASBizException, BOSException{
		if (voucherInfo.getCompany() == null) {
			throw new VoucherException(VoucherException.COMPANY_CANNOT_NULL);
		}
		if (voucherInfo.getVoucherDate() == null) {
			throw new VoucherException(VoucherException.PERIOD_CANNOT_NULL);
		}
		checkPeriod(voucherInfo);
    }
    
    private void checkProVoucherEntry(ActProVoucherInfo voucherInfo) throws VoucherException{
    	if (voucherInfo.getEntrys() == null || voucherInfo.getEntrys().size() == 0) {
			throw new VoucherException(VoucherException.ONE_ENTRY_AT_LEAST);
		}
    	CompanyOrgUnitInfo org = voucherInfo.getCompany();
		if ((org == null) || (org.getCU() == null)
				|| (org.getCU().getId() == null)) {
			org = SysContext.getSysContext().getCurrentFIUnit();
		}
		ActProVoucherEntryCollection entrys = voucherInfo.getEntrys();
		StringBuffer sb = new StringBuffer();
		BigDecimal creAmt = BigDecimal.ZERO, debAmt = BigDecimal.ZERO;
		for (int i = 0; i < entrys.size(); ++i) {
			ActProVoucherEntryInfo entryInfo = entrys.get(i);
			AccountViewInfo accountViewInfo = entryInfo.getAccount();
			if (accountViewInfo == null) {
				sb.append("第").append(i + 1).append("行科目为空。");
				continue;
			}
		
			String number = accountViewInfo.getNumber();
			if ((accountViewInfo.isIsGFreeze())
					|| (accountViewInfo.isIsCFreeze())
					|| (accountViewInfo.isIsSelfFreeze())) {
				sb.append("第").append(entryInfo.getSeq()).append("行科目").append(number).append("禁用。");
				continue;
			}
		
			boolean isleaf = accountViewInfo.isIsLeaf();
			if (!(isleaf)) {
				sb.append("第").append(entryInfo.getSeq()).append("行科目").append(number).append("非明细。");
				continue;
			}
			creAmt = creAmt.add(getAmt(entryInfo.getCredit()));	
			debAmt = debAmt.add(getAmt(entryInfo.getDebit()));
			
			AsstAccountInfo aai = accountViewInfo.getCAA();
			AsstActTypeInfo asstAccount1 = entryInfo.getAsstAccount1();
			AsstActTypeInfo asstAccount2 = entryInfo.getAsstAccount2();
			int entryCountAAI = 0;
			if (asstAccount1 != null) {
				entryCountAAI++;
				if(StringUtils.isEmpty(entryInfo.getAsstActTypeID1())){
					sb.append("第").append(entryInfo.getSeq()).append("行科目").append(number).append("的核算项目").append(asstAccount1.getName()).append("没有值。");
					continue;
				}
			}
			if (asstAccount2 != null) {
				entryCountAAI++;
				if(StringUtils.isEmpty(entryInfo.getAsstActTypeID2())){
					sb.append("第").append(entryInfo.getSeq()).append("行科目").append(number).append("的核算项目").append(asstAccount2.getName()).append("没有值。");
					continue;
				}
			}
			if (aai != null) {
				if (aai.getCount() != entryCountAAI) {
					sb.append("第").append(entryInfo.getSeq()).append("行科目").append(number).append("缺少核算项目组合。");
					continue;
				}
			}
		}
		if (debAmt.compareTo(creAmt) != 0) {
			sb.append("借贷不相等（借方金额").append(debAmt).append("；贷方金额").append(creAmt).append("；尾差").append(debAmt.subtract(creAmt).abs()).append("）");
		}
		
		if (!"".equals(sb.toString())) {
			throw new VoucherException(new NumericExceptionSubItem("", sb.toString()));
		}
    }
    
    private BigDecimal getAmt(BigDecimal amt){
    	BigDecimal result = BigDecimal.ZERO;
    	if (amt != null) {
    		return amt;
    	}
    	return result;
    }
    
    private void checkPeriod(ActProVoucherInfo voucherInfo) throws EASBizException, BOSException{
    	PeriodInfo currPeriod = GlUtils.getCurrentPeriod(null, voucherInfo
				.getCompany().getId().toString());
    	PeriodInfo vouPeriod = parsePeriodFromDate(voucherInfo.getVoucherDate());
    	if (vouPeriod == null) {
    		throw new VoucherException(VoucherException.BOOKEDDATENOTPERIOD);
    	}
		if ((vouPeriod.isIsAdjustPeriod())
				&& (vouPeriod.getPeriodYear() == currPeriod
						.getPeriodYear() - 1)) {
			return;
		}
		if (vouPeriod.getNumber() >= currPeriod.getNumber())
			return;
		throw new VoucherException(VoucherException.AUDIT_CUR_PERIOD);
    }
    private PeriodInfo parsePeriodFromDate(Date date) throws BOSException{
    	String number = sdf1.format(date);
    	PeriodInfo periodInfo = PeriodFactory.getRemoteInstance().getPeriodCollection("where number = '" + number + "'").get(0);
    	return periodInfo;
    }
    
    
    private void testDemo() throws EASBizException, BOSException{
    	int sureInitFlag = MsgBox.showConfirm2(null,"咨询费坐扣投放凭证修复，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
    	txtresponseMsg.setMaxLength(100000000);
    	String billIDs = txtrequestMsg.getText();
    	String ctNums = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(ctNums)) {
    		throw new BOSException("请求报文里输入要合同号");
    	}
    	String[] split = ctNums.split(";");
		StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	
    	StringBuffer flag = null;
    	IActProVoucher instance = ActProVoucherFactory.getRemoteInstance();
    	IAccountView instance2 = AccountViewFactory.getRemoteInstance();
    	AccountViewInfo accountViewInfo = instance2.getAccountViewCollection("where number = '1531002003'").get(0);
    	AccountViewInfo accountViewInfo1 = instance2.getAccountViewCollection("where number = '1531003003'").get(0);
    	if (accountViewInfo == null || accountViewInfo1 == null) {
    		printDetails(sb, "长收咨询费科目未找到");
    		return;
    	}
    	BigDecimal tax = new BigDecimal("0.06");
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i].trim();
    		if (StringUtils.isEmpty(ctNum)) {
    			continue;
    		}
    		flag = new StringBuffer();
    		flag.append("(").append(i + 1).append("/").append(split.length).append(")").append(ctNum);
    		
    		String dateStr = txteleasingCode.getText();
    		
    		String oql = "select entrys.*, entrys.account.number, entrys.credit where event like '项目投放%' and number = '" + ctNum + "' ";
    		if (!StringUtils.isEmpty(dateStr)) {
    			oql += " and voucherDate >= '" + dateStr + "'";
    		}
    		ActProVoucherCollection proVoucherCollection = instance.getActProVoucherCollection(oql);
    		if (proVoucherCollection == null || proVoucherCollection.size() == 0) {
    			printDetails(sb,  flag.toString() + "合同号未找到对应的项目投放预制证");
    			continue;
    		}
    		if (proVoucherCollection.size() > 1) {
    			printDetails(sb,  flag.toString() + "合同号对应的项目投放预制证条目大于1");
    			continue;
    		}
    		ActProVoucherInfo proVoucherInfo = proVoucherCollection.get(0);
    		ActProVoucherEntryCollection actProVoucherEntryCollection = proVoucherInfo.getEntrys();
    		ActProVoucherEntryInfo item = null;
			BigDecimal zxf = BigDecimal.ZERO;
			BigDecimal noTaxAmt = BigDecimal.ZERO;
    		for (int j = 0; j < actProVoucherEntryCollection.size(); j++) {
    			ActProVoucherEntryInfo actProVoucherEntryInfo = actProVoucherEntryCollection.get(j);
    			if ("2203001004".equals(actProVoucherEntryInfo.getAccount().getNumber())) {
					//如果是咨询费
					item = (ActProVoucherEntryInfo) actProVoucherEntryInfo.clone();
					actProVoucherEntryInfo.setAccount(accountViewInfo);
					actProVoucherEntryInfo.setAccountNumber("1531002003");
					zxf = actProVoucherEntryInfo.getCredit();
					
					
					noTaxAmt = zxf.divide(BigDecimal.ONE.add(tax), 2, RoundingMode.HALF_UP);
					actProVoucherEntryInfo.setCredit(noTaxAmt);
				}
    		}
    		if (item == null) {
    			printDetails(sb,  flag.toString() + "合同号对应的项目投放预制证没有预收咨询费科目");
    			continue;
			} 
    		item.setId(BOSUuid.create("E175F266"));
    		item.setAccount(accountViewInfo1);
    		item.setAccountNumber("1531003003");
    		item.setCredit(zxf.subtract(noTaxAmt));
    		item.setSeq(actProVoucherEntryCollection.size() + 1);
    		proVoucherInfo.getEntrys().add(item);
    		
    		
    		instance.save(proVoucherInfo);
    		printDetails(sb,  flag.toString() + "合同号保存成功");
    	}
    	
    	printDetails(sb, "结束");
    	
    }
    
    private void testDemo3() throws EASBizException, BOSException{
    	int sureInitFlag = MsgBox.showConfirm2(null,"咨询费坐扣投放凭证修复辅助账，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
    	txtresponseMsg.setMaxLength(100000000);
    	String ctNums = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(ctNums)) {
    		throw new BOSException("请求报文里输入要合同号");
    	}
    	String[] split = ctNums.split(";");
		StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	
    	StringBuffer flag = null;
    	IActProVoucher instance = ActProVoucherFactory.getRemoteInstance();
    	ISupplier instance2 = SupplierFactory.getRemoteInstance();
    	IVoucher voucherInstance = VoucherFactory.getRemoteInstance();
    	SupplierCollection suppliers = instance2.getSupplierCollection("where number = '04-999999'");
    	if (suppliers == null || suppliers.size() == 0) {
    		printDetails(sb, "04-999999默认供应商未找到");
    		return;
    	}
    	if (suppliers.size() > 1) {
    		printDetails(sb, "04-999999默认供应商找到多个");
    		return;
    	}
    	SupplierInfo supplierInfo = suppliers.get(0);
//    	BigDecimal tax = new BigDecimal("0.06");
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i].trim();
    		if (StringUtils.isEmpty(ctNum)) {
    			continue;
    		}
    		flag = new StringBuffer();
    		flag.append("(").append(i + 1).append("/").append(split.length).append(")").append(ctNum);
    		
    		String dateStr = txteleasingCode.getText();
    		
    		String oql = "select entrys.*, entrys.account.number, entrys.credit where event like '项目投放%' and number = '" + ctNum + "' ";
    		if (!StringUtils.isEmpty(dateStr)) {
    			oql += " and voucherDate >= '" + dateStr + "'";
    		}
    		ActProVoucherCollection proVoucherCollection = instance.getActProVoucherCollection(oql);
    		if (proVoucherCollection == null || proVoucherCollection.size() == 0) {
    			printDetails(sb,  flag.toString() + "合同号未找到对应的项目投放预制证");
    			continue;
    		}
    		if (proVoucherCollection.size() > 1) {
    			printDetails(sb,  flag.toString() + "合同号对应的项目投放预制证条目大于1");
    			continue;
    		}
    		ActProVoucherInfo proVoucherInfo = proVoucherCollection.get(0);
    		
    		VoucherInfo voucherInfo = voucherInstance.getVoucherCollection("where sourceBillId = '" + proVoucherInfo.getId().toString() + "'").get(0);
			if (voucherInfo != null) {
				voucherInstance.delete(new ObjectUuidPK(voucherInfo.getId()));
			}
    		ActProVoucherEntryCollection actProVoucherEntryCollection = proVoucherInfo.getEntrys();
    		for (int j = 0; j < actProVoucherEntryCollection.size(); j++) {
    			ActProVoucherEntryInfo actProVoucherEntryInfo = actProVoucherEntryCollection.get(j);
    			if ("1531002003".equals(actProVoucherEntryInfo.getAccount().getNumber()) || "1531003003".equals(actProVoucherEntryInfo.getAccount().getNumber())) {
					//如果是咨询费
    				actProVoucherEntryInfo.setAsstActTypeID2(supplierInfo.getId().toString());
    				actProVoucherEntryInfo.setAsstActTypeName2(supplierInfo.getName());
				}
    		}

    		proVoucherInfo.setVoucherState(voucherState.vouchered);
    		proVoucherInfo.setCreatVoucherUserName("张凌宇");
    		instance.save(proVoucherInfo);
    		//推凭证
    		instance.generateVoucher(new ObjectUuidPK(proVoucherInfo.getId()));
    		printDetails(sb,  flag.toString() + "投放预制证操作成功");
    	}
    	
    	printDetails(sb, "结束");
    	
    }
    
    private void showParams() throws BOSException, UnsupportedEncodingException{
    	IDataBaseCustom instance = DataBaseCustomFactory.getRemoteInstance();
		BOSObjectType bostype = BOSUuid.create("23143DBB").getType();
		instance.setType(bostype);
//		select params, request, response 
		CoreBaseInfo info = instance.getCollection("select params, request, response where id = 'A+zxpVPMCESQn1SZJYHG1SMUPbs='").get(0); 
		if (info != null) {
			byte[] data = info.getBytes("params");
			txtresponseMsg.setText(new String(data, "GBK"));
		}
    }
    
    private void checkNotCT() throws BOSException, EASBizException {
		// TODO Auto-generated method stub
    	int sureInitFlag = MsgBox.showConfirm2(null,"合同未找到异常，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
    	txtresponseMsg.setMaxLength(100000000);
    	String dateStr = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(dateStr)) {
    		dateStr = "2025-09-01";
    	}
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	IInvoiceIntefaceLog remoteInstance = InvoiceIntefaceLogFactory.getRemoteInstance();
    	String oql = "select returnParam, startDate, eleasingCode, dataParam where startDate > '" + dateStr + "' and statusInteface = 6 order by createTime desc";
    	InvoiceIntefaceLogCollection collection = remoteInstance.getInvoiceIntefaceLogCollection(oql);
    	printDetails(sb,  dateStr + "之后的异常报文有" + collection.size() + "条");
    	IMakeInvoiceReqEntry instance = MakeInvoiceReqEntryFactory.getRemoteInstance();
    	IReceiptPrintingBill instance2 = ReceiptPrintingBillFactory.getRemoteInstance();
    	IInvoiceMapping instance3 = InvoiceMappingFactory.getRemoteInstance();
    	for (int i = 0; i < collection.size(); i++) {
    		InvoiceIntefaceLogInfo logInfo = collection.get(i);
    		byte[] returnParam = logInfo.getReturnParam();
    		if (returnParam == null) {
    			continue;
    		}
    		String returnStr = file2String(returnParam);
    		if (StringUtils.isEmpty(returnStr)) {
    			continue;
    		}
    		if (returnStr.contains("接口所传合同") && returnStr.contains("在EAS系统中未找到")) {
    			Date startDate = logInfo.getStartDate();
    			String eleasingCode = logInfo.getEleasingCode();
//    			printDetails(sb,  "交易码[" + eleasingCode + "]" + sdf.format(startDate) + "存在问题");
    			StringBuffer sbTemp = new StringBuffer();
    			sbTemp.append("交易码[").append(eleasingCode).append("]").append(sdf.format(startDate)).append("存在合同未找到，解析结果如下：");
    			byte[] dataParam = logInfo.getDataParam();
    			if (dataParam == null) {
    				sbTemp.append("请求报文BYTE为空");
        			continue;
        		}
    			String dataParamStr = file2String(dataParam);
        		if (StringUtils.isEmpty(dataParamStr)) {
        			sbTemp.append("请求报文SRING为空");
        			continue;
        		}
        		JSONArray arr = JSONArray.parseArray(dataParamStr);
        		for (int j = 0; j < arr.size();j++) {
        			JSONObject json = null;
        			try {
        				json = (JSONObject) arr.get(i);
        			} catch (Exception e) {
        				sbTemp.append("请求报文JSON解析异常");
        				continue;
        			}
        			if (json == null) {
        				sbTemp.append("请求报文JSON为空");
        				continue;
        			} else {
        				String fpNum = json.getString("bizID");
        				String bizTypeNum = json.getString("bizTypeNumber");
        				String produceName = json.getString("produceName");
        				sbTemp.append(produceName);
        				BigDecimal amt = json.getBigDecimal("amount");
        				String result = "已开票据";
        				if ("INV".equals(bizTypeNum)) {
        					MakeInvoiceReqEntryCollection reqEntryCol = instance.getMakeInvoiceReqEntryCollection("where productName = '" + produceName +"' and priceIncludingTax = " + amt);
        					if (reqEntryCol == null || reqEntryCol.size() == 0) {
        						//未开票
        						result = "未开票据";
        						//查看映射关系
        						InvoiceMappingInfo mappingInfo = instance3.getInvoiceMappingCollection("select transNo where invoiceTaskId = '" + fpNum +"'").get(0);
        						if (mappingInfo != null) {
        							String transNo = mappingInfo.getTransNo();
        							result = result + "且交易码为:" + transNo;
        						}
        					} else if (reqEntryCol.size() > 1) {
        						result = "可能开多张发票";
        					}
        				} else if ("REC".equals(bizTypeNum)) {
        					ReceiptPrintingBillCollection printingBillCol = instance2.getReceiptPrintingBillCollection("where description = '" + produceName +"' and amount = " + amt);
        					if (printingBillCol == null || printingBillCol.size() == 0) {
        						//未开收据
        						result = "未开票据";
        						InvoiceMappingInfo mappingInfo = instance3.getInvoiceMappingCollection("select transNo where invoiceTaskId = '" + fpNum +"'").get(0);
        						if (mappingInfo != null) {
        							String transNo = mappingInfo.getTransNo();
        							result = result + "且交易码为:" + transNo;
        						}
        					} else if (printingBillCol.size() > 1) {
        						result = "可能开多张收据";
        					}
        				} else {
        					result = "bizTypeNumber值非法";
        				}
        				sbTemp.append(result);
        			}
        		}
        		printDetails(sb, sbTemp.toString());
    		}
    			
    	}
    	printDetails(sb, "结束");
    }
    private void testDemo1() throws BOSException, EASBizException {
		// TODO Auto-generated method stub
    	int sureInitFlag = MsgBox.showConfirm2(null,"坐扣投放修复，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
    	txtresponseMsg.setMaxLength(100000000);
    	String billIDs = txtrequestMsg.getText();
    	String ctNums = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(ctNums)) {
    		throw new BOSException("请求报文里输入要合同号");
    	}
    	String[] split = ctNums.split(";");
		StringBuffer sb = new StringBuffer();
    	printDetails(sb, "开始");
    	ITenantContract remoteInstance = TenantContractFactory.getRemoteInstance();
    	ITenantContractAssEntry entryInstance = TenantContractAssEntryFactory.getRemoteInstance();
    	IPutPayment putPaymentInstance = PutPaymentFactory.getRemoteInstance();
    	TenantContractInfo contractInfo = null;
    	IActProVoucher actProVoucherInstance = ActProVoucherFactory.getRemoteInstance();
    	TenantContractAssEntryCollection entryCollection = null;
    	StringBuffer flag = null;
    	TenantContractAssEntryInfo assEntryInfo = null;
    	PutPaymentCollection putPaymentCollection = null;
    	IVoucher voucherInstance = VoucherFactory.getRemoteInstance();
    	SelectorItemCollection paramSelectorItemCollection = new SelectorItemCollection();
    	paramSelectorItemCollection.add(new SelectorItemInfo("cancelAmount"));
    	paramSelectorItemCollection.add(new SelectorItemInfo("notCancelAmount"));
    	for (int i = 0; i < split.length; i++) {
    		String ctNum = split[i].trim();
    		if (StringUtils.isEmpty(ctNum)) {
    			continue;
    		}
    		flag = new StringBuffer();
    		flag.append("(").append(i + 1).append("/").append(split.length).append(")").append(ctNum);
    		entryCollection = entryInstance.getTenantContractAssEntryCollection("where parent.isLast = 1 and parent.number = '" + ctNum + "' and costType.name = '设备款'");
    		if (entryCollection == null) {
    			printDetails(sb,  flag.toString() + "合同号未找到对应的设备款");
    			continue;
    		}
    		if (entryCollection.size() > 1) {
    			printDetails(sb,  flag.toString() + "合同号对应的设备款条数大于1");
    			continue;
    		}
    		assEntryInfo = entryCollection.get(0);
    		BigDecimal cancelAmount = assEntryInfo.getCancelAmount();
    		
    		if (cancelAmount == null || BigDecimal.ZERO.compareTo(cancelAmount) == 0) {
    			printDetails(sb,  flag.toString() + "合同号对应的设备款未核销");
    			continue;
    		}
    		putPaymentCollection = putPaymentInstance.getPutPaymentCollection("select id, entrys.amount where bizNumber.number = '" + ctNum +"'");
    		if (putPaymentCollection == null) {
    			printDetails(sb,  flag.toString() + "合同号未找到对应的投放记录");
    			continue;
    		}
    		if (putPaymentCollection.size() > 1) {
    			printDetails(sb,  flag.toString() + "合同号对应的投放记录条数大于1");
    			continue;
    		}
    		PutPaymentEntryCollection putPaymentEntryCollection = putPaymentCollection.get(0).getEntrys();
    		if (putPaymentEntryCollection == null || putPaymentEntryCollection.size() == 0) {
    			printDetails(sb,  flag.toString() + "合同号对应的投放记录没有明细");
    			continue;
    		}
    		if (putPaymentEntryCollection.size() > 1) {
    			printDetails(sb,  flag.toString() + "合同号对应的投放记录的明细条数大于1");
    			continue;
    		}
    		StringBuffer sb1 = new StringBuffer();
    		if (putPaymentEntryCollection.get(0).getAmount().compareTo(cancelAmount) == 0) {
    			sb1.append("满足条件");
    			ActProVoucherInfo proVoucherInfo = actProVoucherInstance.getActProVoucherCollection("where sourceBillId = '" + putPaymentCollection.get(0).getId().toString() +"'").get(0);
    			if (proVoucherInfo != null) {
    				sb1.append("，存在预制证");
    				if (proVoucherInfo.getVoucherState().equals(voucherState.vouchered)) {
    					sb1.append("，已制证");
    					//删除凭证
    					VoucherInfo voucherInfo = voucherInstance.getVoucherCollection("where sourceBillId = '" + proVoucherInfo.getId().toString() + "'").get(0);
    					if (voucherInfo == null) {
    						sb1.append("，无凭证");
    		    			continue;
    					} else {
    						sb1.append("，有凭证");
    						voucherInstance.delete(new ObjectUuidPK(voucherInfo.getId()));
    					}
    				}
    				//删除预制证
    				actProVoucherInstance.delete(new ObjectUuidPK(proVoucherInfo.getId()));
    			} else {
    				sb1.append("，不存在预制证");
    			}
    			//删除投放
    			putPaymentInstance.delete(new ObjectUuidPK(putPaymentCollection.get(0).getId()));
    			//修复合同坐扣明细
    			
    			assEntryInfo.setCancelAmount(BigDecimal.ZERO);
    			assEntryInfo.setNotCancelAmount(assEntryInfo.getNotCancelAmount() == null ? cancelAmount : assEntryInfo.getNotCancelAmount().add(cancelAmount));
    			
				entryInstance.updatePartial(assEntryInfo, paramSelectorItemCollection);
    		} else {
    			sb1.append("不满足条件");
    		}
    		printDetails(sb,  flag.toString() + sb1.toString());
    	}
    	printDetails(sb, "结束");
//    	if (StringUtils.isEmpty(bankCash)) {
//    		throw new BOSException("网银编号");
//    	}
//    	StringBuffer sb = new StringBuffer();
//    	printDetails(sb, "正在计算" + bankCash);
//    	try {
//			BigDecimal[] returnAmountArr = FactoringUtil.caculateReturnAmount(null, bankCash);
//			for (int i = 0; i < returnAmountArr.length; i++) {
//				printDetails(sb, "第" + i + "元素：" + returnAmountArr[i].toString());
//			}
//		} catch (Exception e) {
//			throw new BOSException("计算错误：" + e.getMessage());
//		}
//		printDetails(sb, "计算结束");
    	
//    	if (StringUtils.isEmpty(billIDs)) {
//    		throw new BOSException("输入单据ID");
//    	}
//    	String accountNum = txteleasingCode.getText();
//    	if (StringUtils.isEmpty(accountNum)) {
//    		throw new BOSException("请输入要对比的银行账号");
//    	}
//    	String[] split = billIDs.split(";");
//    	StringBuffer sb = new StringBuffer();
//    	IActProVoucher instance = ActProVoucherFactory.getRemoteInstance();
//    	IPutPayment instance2 = PutPaymentFactory.getRemoteInstance();
//    	IInterfaceLog instance3 = InterfaceLogFactory.getRemoteInstance();
//    	for (int i = 0; i < split.length; i++) {
//    		String billID = split[i];
//    		ActProVoucherInfo voucherInfo = instance.getActProVoucherCollection("where id = '" + billID +"'").get(0);
//    		String sourceBillId = voucherInfo.getSourceBillId();
//    		PutPaymentInfo paymentInfo = instance2.getPutPaymentCollection("select logId, bizNumber.number where id = '" + sourceBillId +"'").get(0);
//    		String logId = paymentInfo.getLogId();
//    		InterfaceLogInfo logInfo = instance3.getInterfaceLogInfo("select jsonFile where id = '" + logId + "'");
//    		String json = file2String(logInfo.getJsonFile());
//    		if (StringUtils.isEmpty(json)) {
//    			printDetails(sb, "预制证：" + billID + "对应的报文无json数据；");
//    			continue;
//    		}
//    		if (!json.contains(accountNum)) {
////        	if (!json.contains(eleNumber)) {
//    			printDetails(sb, "预制证：" + voucherInfo.getEvent() + "，合同：" + paymentInfo.getBizNumber().getNumber() + "：匹配错误，需要手工处理；");
//    		} 
//    	}
//    	printDetails(sb, "结束");
    	
	}
    private void reportTest() throws BOSException{
    	ITemplate template = TemplateFactory.getRemoteInstance();
    	TemplateInfo templateInfo = template.getTemplateCollection("").get(0);
    }
    
    private void testBZJTK() throws BOSException{
    	txtresponseMsg.setMaxLength(100000000);
    	String bankCash = txtrequestMsg.getText();
    	if (StringUtils.isEmpty(bankCash)) {
    		throw new BOSException("网银编号");
    	}
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "正在计算" + bankCash);
    	BigDecimal[] returnAmountArr = null;
    	try {
    		returnAmountArr = FactoringUtil.caculateReturnAmount(null, bankCash);
			for (int i = 0; i < returnAmountArr.length; i++) {
				printDetails(sb, "第" + i + "元素：" + returnAmountArr[i].toString());
			}
		} catch (Exception e) {
			throw new BOSException("计算错误：" + e.getMessage());
		}
		
		String refundAmountStr = txteleasingCode.getText();
    	if (!StringUtils.isEmpty(refundAmountStr)) {
    		printDetails(sb, "==================================");
    		BigDecimal refundAmount = new BigDecimal(refundAmountStr);
    		
    		if(returnAmountArr == null || returnAmountArr[5].compareTo(refundAmount) >= 0) {
    		            // 可退
    			printDetails(sb, "可以正常生成退款单");
    		    } else {
    		            // 不可退
    		    	printDetails(sb, "网银编码" + bankCash + "的退款金额"
                            + refundAmount + "大于可退金额"
                            + returnAmountArr[5]
                            + "(C:"+returnAmountArr[0]+"|D:"+returnAmountArr[1]+"|F:"+returnAmountArr[2]+"|G:"+returnAmountArr[3]+"|H:"+returnAmountArr[4]+")，不能退款，请检查");
    		    }
    	}
		printDetails(sb, "计算结束");
    }
    private void testDemo2() throws BOSException, EASBizException {
		// TODO Auto-generated method stub
    	txtresponseMsg.setMaxLength(100000000);
    	String billIDs = txtrequestMsg.getText();
    	
    	if (StringUtils.isEmpty(billIDs)) {
    		throw new BOSException("输入单据ID");
    	}
    	String[] split = billIDs.split(";");
    	StringBuffer sb = new StringBuffer();
    	IActProVoucher instance = ActProVoucherFactory.getRemoteInstance();
    	IPutPayment instance2 = PutPaymentFactory.getRemoteInstance();
    	IInterfaceLog instance3 = InterfaceLogFactory.getRemoteInstance();
    	for (int i = 0; i < split.length; i++) {
    		String billID = split[i];
    		ActProVoucherInfo voucherInfo = instance.getActProVoucherCollection("where id = '" + billID +"'").get(0);
    		String sourceBillId = voucherInfo.getSourceBillId();
    		PutPaymentInfo paymentInfo = instance2.getPutPaymentCollection("where id = '" + sourceBillId +"'").get(0);
    		String logId = paymentInfo.getLogId();
    		InterfaceLogInfo logInfo = instance3.getInterfaceLogInfo("select jsonFile where id = '" + logId + "'");
    		String json = file2String(logInfo.getJsonFile());
    		if (StringUtils.isEmpty(json)) {
    			printDetails(sb, "预制证：" + billID + "对应的报文无json数据；");
    			continue;
    		}
    		if (!json.contains("97020155300004092")) {
//        	if (!json.contains(eleNumber)) {
    			printDetails(sb, "预制证：" + billID + "：匹配错误，需要手工处理；");
    		} else {
    			printDetails(sb, "预制证：" + billID + "：匹配正确，自动处理；");
    			//赋值
    			voucherInfo.setDescription("数据修复2025");
    			for (int j = 0; j < voucherInfo.getEntrys().size(); j++) {
    				ActProVoucherEntryInfo voucherEntryInfo = voucherInfo.getEntrys().get(j);
    				String remark = voucherEntryInfo.getRemark();
    				voucherEntryInfo.setRemark(remark.replaceAll("交通银行3606", "浦发银行4092"));
    			}
    			SelectorItemCollection sic = new SelectorItemCollection();
    			sic.add(new SelectorItemInfo("description"));
    			sic.add(new SelectorItemInfo("entrys.remark"));
				instance.updatePartial(voucherInfo, sic );
    		}
    	}
    	
	}
    private void checkContractFeeType() throws BOSException, SQLException {
    	txtresponseMsg.setMaxLength(100000000);
		String oql = "select jsonFile, reasonFile, eleasingCode where bizTypeEnum = 'contractBase' and createTime > '2024-12-12 00:00:00'";
		// TODO Auto-generated method stub
    	InterfaceLogCollection logCollection = InterfaceLogFactory.getRemoteInstance().getInterfaceLogCollection(oql );
    	StringBuffer sb = new StringBuffer();
    	printDetails(sb, "合同号清单");
    	int count = 0;
    	ITenantContract instance = TenantContractFactory.getRemoteInstance();
    	IMakeInvoiceReq instance2 = MakeInvoiceReqFactory.getRemoteInstance();
    	for (int i = 0; i < logCollection.size(); i++) {
    		InterfaceLogInfo logInfo = logCollection.get(i);
    		String json = file2String(logInfo.getJsonFile());
    		String reson = file2String(logInfo.getReasonFile());
    		if (json.contains("'feetype25'") || json.contains("'feetype26'")) {
    			String[] split = reson.split("ID:");
    			if (split.length > 1) {
    				String contractId = split[1].substring(0, split[1].length() - 2);
    				TenantContractInfo billInfo = instance.getTenantContractCollection("select number, refFeeType where id = '" + contractId + "'").get(0);
    				String refFeeType = billInfo.getRefFeeType();
    				if (StringUtils.isEmpty(refFeeType)) {
    					count++;
    					String contractNum = billInfo.getNumber();
    					String sql = "select fid from T_IM_MakeInvoiceReqEntry where CFCostType in ('咨询费', '返利收入') and CFContractNumber = '" + contractNum +"'";
    					IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql.toString()).executeSQL();
    					if (rs.next()) {
    						printDetails(sb, contractNum + "(已开票)");
    					} else {
    						printDetails(sb, contractNum + "(未开票)");
    					}
    					
    					
    				}
    			}
    	
    		}
    	}
    	printDetails(sb, "结束，一共" + count + "笔合同");
	}
    

    
    public static byte[] String2file(String json){
    	byte[] buffer=null;
    	try{
    		
    	buffer=	json.getBytes("GBK");
    	}catch(Exception e){}
    	
    	return buffer;
    }
    
    protected  String file2String(byte[] file){

    	
      	 String str =null;
      	 try{
      	 str=new String(file, "GBK");
      	 }catch(Exception e){}
      	 return str;
      }
    
    private void historyName() throws BOSException {
		// TODO Auto-generated method stub
    	int sureInitFlag = MsgBox.showConfirm2(null,"修复报文数据，确认继续？");
    	if (0 != sureInitFlag) {
    		return;
    	}
    	txtresponseMsg.setMaxLength(100000000);
    	Object pwdObj = txtDescription.getSelectedItemData();
    	if (pwdObj == null || StringUtils.isEmpty(pwdObj.toString()) || !"3cQScbrOnly1@.admin1".equals(pwdObj.toString())) {
    		throw new BOSException("该功能无法使用，请联系管理员！");
    	}
    	
    	String billIDs = txtrequestMsg.getText();
    	
    	if (StringUtils.isEmpty(billIDs)) {
    		throw new BOSException("报文的筛选范围");
    	}
    	StringBuffer sb = new StringBuffer();
    	
    	
    	JSONArray jsonArr = JSONArray.parseArray(billIDs);
    	JSONObject json = null;
    	IInterfaceLog localInstance = InterfaceLogFactory.getRemoteInstance();
    	for (int i = 0; i < jsonArr.size(); i++) {
    		json = jsonArr.getJSONObject(i);
    		String code = json.getString("code");
    		String cash = json.getString("cash");
    		String revBank = json.getString("revBank");
    		EntityViewInfo evi = new EntityViewInfo();
        	FilterInfo filter = new FilterInfo();
        	filter.getFilterItems().add(new FilterItemInfo("eleasingCode", code, CompareType.EQUALS));
        	filter.getFilterItems().add(new FilterItemInfo("isSuccess", "0", CompareType.EQUALS));
        	evi.setFilter(filter);
        	
        	InterfaceLogCollection col = localInstance
			.getInterfaceLogCollection(evi);
        	
        	int size = col.size();
        	if (size == 0) {
        		printDetails(sb, "过滤条件：" + code + "，未匹配到失败的报文");
        		continue;
        	}
        	InterfaceLogInfo info = col.get(0);
        	
        	printDetails(sb, "正在处理第" + (i + 1) +"条：" + code);
        	
        	Object[] valObj = new Object[5];
			valObj[2] = new Timestamp(new Date().getTime());
			try {
				info.setJsonFile(parseJson(info.getJsonFile(), cash, revBank));
			} catch (Exception e) {
				printDetails(sb, "解析报文异常" + e.getMessage());
				continue;
			}
			localInstance.redo(info);
			valObj[0] = "运维人员人工处理";
			valObj[1] = info.getId().toString();
			valObj[3] = "业财";
			valObj[4] = new Timestamp(new Date().getTime());
			insertIntoTable4Job(valObj);
    	}

		//
		printDetails(sb, "处理结束");
	}
    private byte[] parseJson(byte[] jsonFile, String cash, String revBank){
		String json = file2String(jsonFile);
		JSONObject parseObject = JSONObject.parseObject(json);
		JSONArray array = parseObject.getJSONArray("details");
		for (int i = 0; i < array.size(); i++) {
			JSONObject object = array.getJSONObject(i);
			Object bankCash = object.get("bankCash");
			if (bankCash != null && bankCash.toString().equals(cash)) {
				object.put("revBank", revBank);
			}
		}
		return String2file(parseObject.toJSONString());
    }
    public static void insertIntoTable4Job(Object[] paramsList) {
		String sql = "/*dialect*/insert into ct_bizupdate_mulsys_job (job_title, interfacelog_id, createtime, type, endtime) values (?, ?, ?, ?, ?)";
		try {
			FMIsqlFacadeFactory.getRemoteInstance().executeSql(sql, paramsList);
		} catch (BOSException e) {
			System.out.println("insertIntoTable4Invoice BOSException异常" + e.getMessage());
		} catch (EASBizException e) {
			System.out.println("insertIntoTable4Invoice EASBizException异常" + e.getMessage());
		}
	}
}