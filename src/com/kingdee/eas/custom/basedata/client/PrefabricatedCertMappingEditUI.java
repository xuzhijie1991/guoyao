/**
 * @Description 预制证关联映射
 */
package com.kingdee.eas.custom.basedata.client;

import java.awt.event.ActionEvent;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemCollection;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.core.util.VerifyUtil;
import com.kingdee.eas.basedata.master.account.client.AccountPromptBox;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

/**
 * 预制证关联映射编辑界面EditUI
 * @Author wsl
 * @Date 2019-07-29
 */
public class PrefabricatedCertMappingEditUI extends AbstractPrefabricatedCertMappingEditUI
{
    //序列化串行标记号
	private static final long serialVersionUID = -3643599061652871563L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(PrefabricatedCertMappingEditUI.class);
    
    /**
     * @see UI构造
     */
    public PrefabricatedCertMappingEditUI() throws Exception
    {
        super();
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	kdtRoleDetials_detailPanel.setTitle("映射明细");
    	//设置表格列宽度
    	kdtRoleDetials.getColumn("filedName").setWidth(300);
    	kdtRoleDetials.getColumn("debitEntry").setWidth(300);
    	kdtRoleDetials.getColumn("lendingEntry").setWidth(300);
    	kdtRoleDetials.getColumn("debitPro1GetDataSql").setWidth(300);
    	//模板名称
    	txttemplateName.setRequired(true);
    	//模板名称
    	txtnumber.setRequired(true);
    	//对应视图必选属性
    	txttemplateView.setRequired(true);
    	//会计科目树状显示
		makeAccountF7(kdtRoleDetials.getColumn("debitEntry"),this,false);
		makeAccountF7(kdtRoleDetials.getColumn("lendingEntry"),this,false);
    }
    
    
    /**
     * @see 加载字段
     */
    public void loadFields()
    {
        super.loadFields();
    }
        
    /**
     * @see 存储字段
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * 必录校验
     */
    protected void verifyInput(ActionEvent e) throws Exception {
    	//模板名称
    	if(StringUtils.isEmpty(txttemplateName.getText())){
			MsgBox.showInfo("模板名称不能为空！");
			txttemplateName.requestFocus();
			abort();
		}
    	//模板编码
    	if (StringUtils.isEmpty(txtnumber.getText())) {
			MsgBox.showInfo("模板编码不能为空！");
			txtnumber.requestFocus();
			abort();
		}
    	//对应视图
    	if (StringUtils.isEmpty(txttemplateView.getText())) {
			MsgBox.showInfo("对应视图不能为空！");
			txttemplateView.requestFocus();
			abort();
		}
    }
    
    /**
     * @see 获取业务接口
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.basedata.PrefabricatedCertMappingFactory.getRemoteInstance();
    }

    /**
     * @see 创建新数据
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo objectValue = new com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

    /*会计科目F7过滤*/
	public static void makeAccountF7(IColumn column,CoreUIObject coreui, boolean isProfitCenter) {
				//兼容分录
				KDBizPromptBox bizPrompt = new KDBizPromptBox();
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
	            bizPrompt.setDisplayFormat("$number$");
	            bizPrompt.setCommitFormat("$number$");
	            bizPrompt.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
	            SelectorItemCollection sc = new SelectorItemCollection();
	            sc.add(new SelectorItemInfo("*"));
	            sc.add(new SelectorItemInfo("CAA.*"));
	            bizPrompt.setSelectorCollection(sc);
	            //默认F7控件
	            KDTDefaultCellEditor CEFyType = new KDTDefaultCellEditor(bizPrompt);
	            column.setEditor(CEFyType);
	      }
}