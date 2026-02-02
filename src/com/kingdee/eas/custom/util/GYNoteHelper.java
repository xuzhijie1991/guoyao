package com.kingdee.eas.custom.util;

import java.lang.reflect.Method;
import com.kingdee.bos.ctrl.kdf.form2.ui.NotePrinter;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.NoteUserConfig;
import com.kingdee.bos.ctrl.reportone.kdrs.biz.BizRpcReducer;
import java.awt.Component;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.HashMap;
import com.kingdee.bos.ctrl.common.ui.WindowUtil;
import com.kingdee.bos.ctrl.common.util.PathUtil;
import com.kingdee.bos.ctrl.common.util.StringUtil;
import com.kingdee.bos.ctrl.kdf.form2.ui.INotePrintHelper;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.ui.NoteFileDialog;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.util.MultiLanguageUtil;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.util.NoteUseUtil;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.util.NoteUtil;
import com.kingdee.bos.ctrl.reportone.kdrs.biz.IBizContext;
import com.kingdee.bos.ctrl.reportone.kdrs.biz.IContextSupplier;
import com.kingdee.bos.ctrl.reportone.kdrs.biz.storage.IBizStorage;
import com.kingdee.bos.ctrl.reportone.kdrs.exception.KDRSException;
import com.kingdee.bos.ctrl.reportone.kdrs.exception.NotFoundException;

public class GYNoteHelper extends KDNoteHelper {
	
	private BizRpcReducer _bizRpcReducer;
	private boolean _isOrgFilterSelected;
	private boolean _isOrgFilterEnabled;
	private String chooseTemplatePath;

	public GYNoteHelper() {
		this._isOrgFilterSelected = false;
		this._isOrgFilterEnabled = true;
		this.chooseTemplatePath = null;
	}
	
	
	@Override
	public NotePrinter getNotePrinter() {
		// TODO Auto-generated method stub
		return super.getNotePrinter();
	}

/**
	 * 打印凭证pdf文件
	 * @param templateType 	模板所在文件夹
	 * @param dataProvider	凭证
	 * @param owner			当前窗口或其他
	 * @param isShowPrinterDialog	false取消选择弹框，true允许弹框，推荐false;经测试，修改后不论true、false都不弹框
	 * printModeNumber 套打模板编码
	 */
	public void print1(String templateType, Object dataProvider, Component owner, boolean isShowPrinterDialog,String printModeNumber)
	{
		log.debug("KDNote print templateType:" + templateType + ", dataProvider:" + dataProvider + ", owner:" + owner);
		try{
			Class kdNoteHelperClass = Class.forName("com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper");
			Method method  = kdNoteHelperClass.getDeclaredMethod("readDefaultTemplate", String.class,Component.class);
			method.setAccessible(true);
			Template template = getDefaultTemplate(templateType,printModeNumber);//readDefaultTemplate(templateType, owner); //(Template)( method.invoke(kdNoteHelperClass.newInstance(),templateType, owner)) ; 

			if (template != null)
			{
				Object templateModel = loadTemplateModel(template, dataProvider, createRefResLoader());

				INotePrintHelper helper = createPrintHelper(template.getCategory(), template.getTemplatePath(), getNotePrinter(), this._listener, dataProvider);

				if ((templateModel != null) && (helper != null))
				{
					Class templeClass = Class.forName("com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper$Template");
					Field  alias = templeClass.getDeclaredField("alias");
					templeClass=null;
					alias.setAccessible(true);
					helper.print(templateModel, false, isShowPrinterDialog, owner, MultiLanguageUtil.getMLS("client.KDNoteHelper.title") + (String)alias.get(template));
					alias=null;
					helper=null;
				}
				templateModel=null;
			}
			template=null;
		} catch (AssertionError err) {
			log.error("", err);
			WindowUtil.msgboxError(MultiLanguageUtil
					.getMLS("client.KDNoteHelper.error"), getPrintTitle(true),
					owner);
		} catch (Exception ex) {
			log.error("套打打印失败", ex);
			WindowUtil.msgboxError(MultiLanguageUtil
					.getMLS("client.KDNoteHelper.printErrorPrompt"),
					getPrintTitle(false), owner);
		}
	}

	private final String getPrintTitle(boolean isPreview) {
		return ((isPreview) ? MultiLanguageUtil
				.getMLS("client.KDNoteHelper.previewTitle") : MultiLanguageUtil
				.getMLS("client.KDNoteHelper.printTitle"));
	}


	private BizRpcReducer getBizRpcReducer() {
		if (this._bizRpcReducer == null) {
			this._bizRpcReducer = new BizRpcReducer(new IContextSupplier() {
				public IBizContext getContext() {
					return KDNoteHelper.getContext();
				}

			});
		}

		return this._bizRpcReducer;
	}

	// 获取默认模版源码
	private Template readDefaultTemplate(String templateType, Component owner)
	throws KDRSException {
		boolean isOrgFilter = false;
		String templateName = null;
		String absDir = PathUtil.makeChildPath("/EAS_Note.kdrs", templateType);

		NoteUserConfig config = null;
		String user = NoteUtil.getUser();
		String company = NoteUtil.getCurrentOrgUnitId();
		String cau = NoteUtil.bindCompanyAndUser(company, user);
		if (getLocalStorage() != null) {
			config = NoteUserConfig.load(getLocalStorage(), absDir);
			templateName = NoteUtil.getDefaultTemplate(config, company, user);
			isOrgFilter = NoteUtil.isOrgFilter(config, company, user);
		}

		String templatePath = null;
		String relaTemplatePath = null;
		if (StringUtil.isEmptyString(templateName)) {
			log.debug("没有缺省模板信息。");
		} else {
			log.debug("公司：" + company + "，用户：" + user + "，缺省模板: "
					+ templateName);
			templatePath = PathUtil.makeChildPath(absDir, templateName);
			relaTemplatePath = PathUtil.makeChildPath(templateType,
					templateName);
			try {
				if (!(NoteUseUtil.isCanPrint(owner, getBizContent(),
						relaTemplatePath))) {
					config.removeDefaultTemplateName(cau);
					if ((config != null) && (config.isDirty())) {
						NoteUserConfig.save(getLocalStorage(), absDir, config);
					}
					templatePath = null;
				}
			} catch (KDRSException ex) {
				log.debug(relaTemplatePath + "获取属性：" + "NoteUseUtil."
						+ "user_enabled_users" + "失败");
			}
		}

		InputStream kdfStream = null;
		String category = null;
		String alias = null;
		boolean choose = true;
		while (choose) {
			if (templatePath == null) {
				NoteFileDialog nfDlg = NoteFileDialog.create(owner,
						getBizRpcReducer());
				nfDlg.setShowSaveAsDefault(true);
				nfDlg.setNoteType(templateType);
				nfDlg
				.setUseTemplateOrgFilter((this._isOrgFilterSelected) ? true
						: isOrgFilter);
				nfDlg.setUseTemplateOrgFilterEnabled(this._isOrgFilterEnabled);
				if (!(nfDlg.showDialog())) {
					return null;
				}
				templatePath = nfDlg.getNotePathText();
				relaTemplatePath = nfDlg.getRelativeNotePathText();

				if (config != null) {
					if (nfDlg.isSaveAsDefault()) {
						int subPathStart = ((templateType == null) ? ""
								: templateType).length();
						String subPath = relaTemplatePath
						.substring(subPathStart);
						config.putDefaultTemplateName(cau, subPath);
					}
					config.putOrgFilter(cau, nfDlg.isUseTemplateOrgFilter());
				}

			}

			choose = false;
			try {
				kdfStream = makeInputStream(getBizRpcReducer().readTemplate(
						getLocalStorage(), templatePath));

				HashMap attrs = (HashMap) getBizRpcReducer().getBatchResult(
						"IBizContent.getAttributes",
						new Object[] { templatePath,new String[]{ "category", "alias", "name" } });

				category = (String) attrs.get("category");
				alias = (String) attrs.get("alias");
				if (StringUtil.isEmptyString(alias)) {
					alias = (String) attrs.get("name");
				}
			} catch (NotFoundException ex) {
				promptGetTemplateError(MultiLanguageUtil
						.getMLS("client.KDNoteHelper.templateNotFoundPrompt")
						+ StringUtil.RETURN + templatePath, owner);
			} catch (KDRSException ex) {
				promptGetTemplateError(MultiLanguageUtil
						.getMLS("client.KDNoteHelper.stoIOErr")
						+ templatePath, owner);
			}

			if (kdfStream != null) {
				continue;
			}
			choose = true;
			templatePath = null;

			if (config == null)
				continue;
			config.removeDefaultTemplateName(cau);
		}

		if ((config != null) && (config.isDirty())) {
			NoteUserConfig.save(getLocalStorage(), absDir, config);
		}

		Template template = new Template();
		template.setInputStream(kdfStream);
		template.setCategory(category);
		template.setTemplatePath(relaTemplatePath);
		template.setAlias(alias);
		this.chooseTemplatePath = relaTemplatePath;
		return template;
	}

	private void promptGetTemplateError(String content, Component owner) {
		WindowUtil.msgboxError(content, MultiLanguageUtil
				.getMLS("client.KDNoteHelper.getNoteTemplate"), owner);
	}

	// 获取模版信息
	private Template getDefaultTemplate(String templateType,String printModeNumber){
		Template template = new Template();
		try {
			// 模版路径；包含名称
			String templatePath = "/EAS_Note.kdrs/bim/custom/businessbills/ReceiptPrintingBill/"+printModeNumber;///bim/custom/businessbills/ReceiptPrintingBill/ReceiptBillPrintCustA5(TJ).r1-print
			InputStream kdfStream = makeInputStream(getBizRpcReducer().readTemplate(
					getLocalStorage(), templatePath));
			template.setInputStream(kdfStream);
			HashMap attrs = (HashMap) getBizRpcReducer().getBatchResult(
					"IBizContent.getAttributes",
					new Object[] { templatePath,new String[]{ "category", "alias", "name" } });

			String category = (String) attrs.get("category");
			String alias = (String) attrs.get("alias");
			if (StringUtil.isEmptyString(alias)) {
				alias = (String) attrs.get("name");
			}
			template.setCategory(category);
			String templateName = null;
			String absDir = PathUtil.makeChildPath("/EAS_Note.kdrs", templateType);

			NoteUserConfig config = null;
			String user = NoteUtil.getUser();
			String company = NoteUtil.getCurrentOrgUnitId();
			String cau = NoteUtil.bindCompanyAndUser(company, user);
			if (getLocalStorage() != null) {
				config = NoteUserConfig.load(getLocalStorage(), absDir);
				templateName = NoteUtil.getDefaultTemplate(config, company, user);
			}
			String relaTemplatePath =  PathUtil.makeChildPath(templateType,
					templateName);
			template.setTemplatePath(relaTemplatePath);
			template.setAlias(alias);
			this.chooseTemplatePath = relaTemplatePath;
		} catch (KDRSException e) {
			System.out.println(e.getMessage());
		};
		return template;
	}
	
	protected IBizStorage getLocalStorage() {
		return NoteUtil.getLocalBizStorage();
	}
	
	

	
}
