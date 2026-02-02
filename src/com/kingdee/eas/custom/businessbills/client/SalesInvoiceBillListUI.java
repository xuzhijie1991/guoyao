/**
 * 销项开票单
 * @author weishengli
 * @date 2019.09.09
 * @description 税务·销项开票中间单据ListUI
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.foot.KDTFootManager;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * 销项开票单
 * @see com.kingdee.eas.custom.businessbills.client.SalesInvoiceBillListUI
 */
public class SalesInvoiceBillListUI extends AbstractSalesInvoiceBillListUI
{
    /**
	 * 序列化串行号
	 */
	private static final long serialVersionUID = 8197478243287406188L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(SalesInvoiceBillListUI.class);
	 //生成预制证按钮
    KDWorkButton btnGenerateProVoucher = new KDWorkButton();
    
    /**
     * UI构造
     */
    public SalesInvoiceBillListUI() throws Exception
    {
        super();
        //基础属性设置
        btnGenerateProVoucher.setVisible(true);
		btnGenerateProVoucher.setEnabled(true);
		btnGenerateProVoucher.setName("btnGenerateProVoucher");
		btnGenerateProVoucher.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnGenerateProVoucher.setText("生成预制证");
		//按钮监听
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
							String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(selectedIdValues.get(i).toString(),"XXKP",null);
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
    }

    /**
     * 初始化工具菜单栏
     */
    @Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnGenerateProVoucher);
	}
    
    /**
     * 界面重载
     */
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	logger.info("界面重载...");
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
        return com.kingdee.eas.custom.businessbills.SalesInvoiceBillFactory.getRemoteInstance();
    }

    /**
     * 创建新数据
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.SalesInvoiceBillInfo objectValue = new com.kingdee.eas.custom.businessbills.SalesInvoiceBillInfo();
        return objectValue;
    }

}