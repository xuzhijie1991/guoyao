/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JLabel;

import com.alibaba.fastjson.JSON;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.custom.businessbills.voucherutils.ActProVoucherUtils;
import com.kingdee.eas.fi.gl.WSVoucherFactory;
import com.kingdee.eas.fi.gl.ZipUtils;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

//import org.apache.log4j.Logger;

/**
 * output class name
 */
public class ActProVoucherListUICTEx extends ActProVoucherListUI
{
	
	/**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = 51952606407699377L;
	private KDWorkButton btnToVoucher = new KDWorkButton();
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	
    
    /**
     * output class constructor
     */
    public ActProVoucherListUICTEx() throws Exception{
        super();
      
		
        btnToVoucher.setVisible(true);
        btnToVoucher.setEnabled(true);
        btnToVoucher.setName("btnToVoucher");
        btnToVoucher.setIcon(EASResource.getIcon("imgTbtn_downbill"));
        btnToVoucher.setText("新生成凭证");
        btnToVoucher.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e) {
					final Date startDate = new Date();
					System.out.println("生成凭证");
					checkSelected();
					final LongTimeDialog  dialog = new LongTimeDialog(new Frame());
					dialog.setTitle("生成凭证");
					((JLabel)dialog.getContentPane().getComponent(1)).setText("正在批量推送凭证......");
					dialog.setLongTimeTask(new ILongTimeTask() {
						public Object exec() throws Exception {
							StringBuffer resultMsg = new StringBuffer();
							StringBuffer dateSB = new StringBuffer();
							Map<String, Object> params = new HashMap<String, Object>();
							params.put("isImpCashflow", "true");
							params.put("extend", "true");
							params.put("isSubmit", "true");
							boolean isCompress = true;
							params.put("isCompress", String.valueOf(isCompress));
							String jsonParams = JSON.toJSONString(params);
							System.out.println("jsonRows:" + jsonParams);
							ArrayList<String> selectedIdValues = getSelectedIdValues();
							if (selectedIdValues == null || selectedIdValues.size() == 0) {
								return null;
							}
							((JLabel)dialog.getContentPane().getComponent(1)).setText("正在构造凭证信息");
							System.out.println("正在构造凭证信息");
//							List<List<String>> rows = ActProVoucherUtils.buildDatas(selectedIdValues);
							List<List<String>> rows = ActProVoucherUtils.buildDatasBySQL(selectedIdValues);
							System.out.println("jsonRows:" + JSON.toJSONString(rows));
							Date gzDate = new Date();
							String jsonRows = ZipUtils.gzip(JSON.toJSONString(rows));
							System.out.println("构造完毕，正在调用接口推送凭证信息");
							((JLabel)dialog.getContentPane().getComponent(1)).setText("构造完毕，正在调用接口推送凭证信息");
							String msg = WSVoucherFactory.getRemoteInstance().nImportVoucher(jsonRows, jsonParams);
							Date tsDate = new Date();
							System.out.println("推送完毕，正在解析接口反馈信息");
							((JLabel)dialog.getContentPane().getComponent(1)).setText("推送完毕，正在解析接口反馈信息");
							 resultMsg = ActProVoucherUtils.parseVoucherResultMsg(msg);
							 System.out.println("解析接口反馈信息完毕");
								
							 Date jxDate = new Date();
							 dateSB.append("构造凭证：").append(sdf.format(gzDate)).append("\n")
							 	.append("推送凭证：").append(sdf.format(tsDate)).append("\n")
							 	.append("解析报文：").append(sdf.format(jxDate)).append("\n");
							 Map<String, StringBuffer> resultMap = new HashMap<String, StringBuffer>();
							 resultMap.put("tips", dateSB);
							 resultMap.put("result", resultMsg);
							 return resultMap;
						}
						public void afterExec(Object obj) throws Exception {
							//反馈信息
							 Map<String, StringBuffer> resultMap = (Map<String, StringBuffer>)obj;
							 StringBuffer msg = resultMap.get("result");
							 StringBuffer tips = resultMap.get("tips");
								if (msg == null || StringUtils.isEmpty(msg.toString())) {
								MsgBox.showInfo("生成成功！");
								refreshList();
							}else{
								MsgBox.showDetailAndOK(null, "部分单据生成凭证失败，请查看详细信息！", msg.toString(), 5);
							}
							Date endDate = new Date();
							StringBuffer sb = new StringBuffer();
							sb.append("开始时间：").append(sdf.format(startDate)).append("；结束时间：").append(sdf.format(endDate)).append("\n");
							sb.append("其中阶段性时间如下：\n").append(tips);
							System.out.println(sb.toString());
//							MsgBox.showDetailAndOK(null, "分析报告", sb.toString(), 5);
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
		this.toolBar.add(btnToVoucher);
	}
    
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }
    

}