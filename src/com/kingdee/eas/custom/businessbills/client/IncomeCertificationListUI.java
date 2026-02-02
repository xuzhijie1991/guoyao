/**
 * 进项认证单
 * @author weishengli
 * @date 2019.09.11
 * @description 税务·进项认证中间单据ListUI
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.Frame;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JLabel;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * 进项认证单
 * @see com.kingdee.eas.custom.businessbills.client.SalesInvoiceBillListUI
 */
public class IncomeCertificationListUI extends AbstractIncomeCertificationListUI
{
    /**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = 8081405993673146088L;
	//日志对象
	//private static final Logger logger = CoreUIObject.getLogger(IncomeCertificationListUI.class);
	//生成预制证按钮
    KDWorkButton btnGenerateProVoucher = new KDWorkButton();
    /**
     * UI构造
     */
    public IncomeCertificationListUI() throws Exception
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
							String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(selectedIdValues.get(i).toString(),"JXRZ",null);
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
        return com.kingdee.eas.custom.businessbills.IncomeCertificationFactory.getRemoteInstance();
    }

    /**
     * 创建数据
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.IncomeCertificationInfo objectValue = new com.kingdee.eas.custom.businessbills.IncomeCertificationInfo();
		
        return objectValue;
    }    
}