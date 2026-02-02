/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JLabel;

import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.businessbills.PrintingBillFacadeFactory;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;


/**
 * output class name
 */
public class ReceiptPrintingBillListUICTEx extends ReceiptPrintingBillListUI{
   
	KDWorkButton btnNewPrintBill = new KDWorkButton();
    
    /**
     * output class constructor
     */
    public ReceiptPrintingBillListUICTEx() throws Exception{
        super();
      
		
		 btnNewPrintBill.setVisible(true);
		 btnNewPrintBill.setEnabled(true);
		 btnNewPrintBill.setName("btnNewPrintBill");
		 btnNewPrintBill.setIcon(EASResource.getIcon("imgTbtn_print"));
		 btnNewPrintBill.setText("新打印");
		 btnNewPrintBill.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e) {
					checkSelected();
					
					LongTimeDialog  dialog = new LongTimeDialog(new Frame());
					dialog.setTitle("新打印");
					((JLabel)dialog.getContentPane().getComponent(1)).setText("正在打印......");
					dialog.setLongTimeTask(new ILongTimeTask() {
						public Object exec() throws Exception {
							ArrayList<?> selectedIdValues = getSelectedIdValues();
							StringBuffer errorMsg = new StringBuffer();
							String[] split = new String[selectedIdValues.size()];
							for (int i = 0; i < selectedIdValues.size(); i++) {
								split[i] = selectedIdValues.get(i).toString();
							}
							try {
								PrintingBillFacadeFactory.getRemoteInstance().printByIdArray(split);
							} catch (Exception e) {
								errorMsg.append(e.getMessage());
							}
							
							return errorMsg;
						}
						public void afterExec(Object obj) throws Exception {
							//反馈信息
							StringBuffer isSuccess = (StringBuffer) obj;
							if (isSuccess.length() > 0) {
								MsgBox.showDetailAndOK(null, "部分单据打印失败，请查看详细信息！", isSuccess.toString(), 5);
							}else{
								MsgBox.showInfo("打印成功！");
								refreshList();
							}
						}
					});
					dialog.show();
				}
			});
    }

    /**
     * 初始化工具菜单栏（添加重新触发动作按钮）
     */
    @Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		UserInfo userInfo = SysContext.getSysContext().getCurrentUserInfo();
		if (userInfo != null && "administrator".equals(userInfo.getNumber().toLowerCase())) {
			this.toolBar.add(btnNewPrintBill);
		}
	}
    
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }
    
}