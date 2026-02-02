/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.basedata.client;

import java.awt.Frame;
import java.awt.Rectangle;
import java.awt.event.*;

import javax.swing.JLabel;
import javax.swing.JScrollPane;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ctrl.swing.KDLayout;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo;
import com.kingdee.eas.custom.gl.cf.ArcVoucherCFFacadeFactory;
import com.kingdee.eas.custom.gl.cf.CFModuleFacadeFactory;
import com.kingdee.eas.custom.gl.cf.utils.GenerateVoucherTempUtil;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class CheckTempleteUI extends AbstractCheckTempleteUI
{
    private static final Logger logger = CoreUIObject.getLogger(CheckTempleteUI.class);
    private JScrollPane scrollPane = new JScrollPane();
    /**
     * output class constructor
     */
    public CheckTempleteUI() throws Exception
    {
        super();
        
        btnConfirm.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				checkTemplete();
			}
		});
        prmptTempBill.setEditFormat("$number$");
        prmptTempBill.setCommitFormat("$number$");
        prmptTempBill.setDisplayFormat("$number$");
		
    }
    
    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	labelTips.setText("预制证模板明细中摘要信息涉及到借款品种的值集校验，保证当前值集必须已全部维护。点击确认之后日志将会自动打印在以下文本域中");
        kdCheckResult.setAutoscrolls(true);
        kdCheckResult.setAutoAdjustCaret(true);
        kdCheckResult.setSelectAllOnFocus(true);
        
        scrollPane.setBounds(new Rectangle(9, 74, 782, 273));
		scrollPane.setViewportView(kdCheckResult);
		this.add(scrollPane, new KDLayout.Constraints(9, 74, 782, 273, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
		
    }
    private void checkTemplete() {
		// TODO Auto-generated method stub
		final String templeteNum = prmptTempBill.getText();
		if (StringUtils.isEmpty(templeteNum)) {
			MsgBox.showInfo("请选择预制证模板");
			SysUtil.abort();
		}
		final String[] split = templeteNum.split(";");
		if (split == null || split.length == 0) {
			MsgBox.showInfo("选择的预制证模板数据解析异常，请确认是否显示编码");
			SysUtil.abort();
		}
		kdCheckResult.setText("");
		new Thread(){
			@Override
			public void run() {
				final StringBuffer changeLog = new StringBuffer();
				for (int index = 0; index < split.length; index++) {
					if (StringUtils.isEmpty(split[index])) {
						continue;
					}
					String tempNum = split[index].trim();
					changeLog.append("正在核查第" + (index + 1) + "个预制证模板[" + tempNum + "]的借款品种值集:");
					kdCheckResult.setText(changeLog.toString());
					StringBuffer sb = null;
					 try {
						 sb = CFModuleFacadeFactory.getRemoteInstance().checkActPro4LoanKind(tempNum);
					} catch (EASBizException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
						changeLog.append(e.getMessage());
					} catch (BOSException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
						changeLog.append(e.getMessage());
					}
					if (sb != null) {
						changeLog.append(sb);
					}
					
//				    p.setLocation(0 , txtResult.getLineCount()*height);   
//				    scrollPane.getViewport().setViewPosition(p); 
					kdCheckResult.setCaretPosition(kdCheckResult.getDocument().getLength());
					changeLog.append("\r\n");
					kdCheckResult.setText(changeLog.toString());
//					kdCheckResult.setCaretPosition(0);
				}
				
				MsgBox.showInfo("校验完成，请查看日志");
			}
		}.start();
//		LongTimeDialog dialog = new LongTimeDialog(new Frame());
//		dialog.setTitle("核查预制证模板");
//		((JLabel) dialog.getContentPane().getComponent(1))
//				.setText("正在核查......");
//		dialog.setLongTimeTask(new ILongTimeTask() {
//			public Object exec() throws Exception {
//				return CFModuleFacadeFactory.getRemoteInstance().checkActPro4LoanKind(templeteNum);
//			}
//
//			public void afterExec(Object obj) throws Exception {
//				// 反馈信息
//				StringBuffer sbResult = (StringBuffer) obj;
//				MsgBox.showDetailAndOK(null,
//						"核查已结束，请查看详细信息！", sbResult
//								.toString(), 1);
//			}
//		});
//		dialog.show();
	}
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

}