package com.kingdee.eas.fi.gl.client;

import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.ctrl.swing.KDCheckBox;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.fi.gl.VoucherEntryInfo;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;



/**
 * 凭证界面扩展
 * @author hanhao
 *
 */
public class VoucherEditUICTEx extends VoucherEditUI{

	public VoucherEditUICTEx() throws Exception {
		super();
	}

	private String descBak;
	private int currentIndex = -1;
	/**
	 * 
	 */
	private static final long serialVersionUID = 2072035534560854789L;

	private void localEntry() {
		// TODO Auto-generated method stub
		String conditions = this.txtDescription.getText();
		if (StringUtils.isEmpty(conditions)) {
			return;
		}
		boolean isAmt = false;
		try {
			BigDecimal decimal = new BigDecimal(conditions);
			isAmt = true;
		} catch (Exception e) {
			
		}
		int index = currentIndex;
		for (int i = index + 1; i < this.tblDetail.getRowCount(); ++i) {
			VoucherEditBaseUI.VoucherEntryData lineData = (VoucherEditBaseUI.VoucherEntryData) this.tblDetail
					.getRow(i).getUserObject();

			if (lineData == null) {
				continue;
			}
			
			VoucherEntryInfo entry = lineData.getEntry();
			
			AccountViewInfo accountViewInfo = entry.getAccount();
			
			String description = entry.getDescription();
			BigDecimal originalAmount = entry.getOriginalAmount();
			if (
					(!StringUtils.isEmpty(description) && description.contains(conditions))
					||
					(accountViewInfo != null && (accountViewInfo.getNumber().equals(conditions) || accountViewInfo.getName().contains(conditions)))
					||
					(isAmt && originalAmount != null && originalAmount.compareTo(new BigDecimal(conditions)) == 0)
				) {
				//如果此行数据包含
				currentIndex = i;
				this.tblDetail.getEditManager().editCellAt(i, 0);
				return;
			}
			
		}
		if (currentIndex == -1) {
			MsgBox.showInfo("根据" + conditions + "查询分录摘要，科目编码，科目名称，金额，未匹配到相关明细");
			return;
		} else {
			currentIndex = -1;
			MsgBox.showInfo("最后一条数据");
			return;
		}
		
		
//		this.txtDescription.setText(this.descBak);
	}
	@Override
	public void actionPrintPreview_actionPerformed(ActionEvent evt)
			throws Exception {
		localEntry();
	}
	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		descBak = this.txtDescription.getText();
		
//		int counts = tblDetail.getColumnCount();
//
//		for(int i=0;i<counts;i++){
//
//			IColumn column = tblDetail.getColumn(i);
//			//isTrading
//			//isCounteract
//			System.out.println(column.getKey());
//		}
//
//
//		IColumn addColumn = tblDetail.addColumn();
//		addColumn.setKey("isTrading");
//
//		IColumn addColumn1 = tblDetail.addColumn();
//		addColumn1.setKey("isCounteract");
//
//		tblDetail.getHeadRow(0).getCell("isTrading").setValue("预提冲销");
//		tblDetail.getHeadRow(0).getCell("isCounteract").setValue("合并抵消");
//
//		KDCheckBox tblDetail_isTrading_CheckBox = new KDCheckBox();
//		tblDetail_isTrading_CheckBox.setName("tblDetail_isTrading_CheckBox");
//		KDTDefaultCellEditor tblDetail_isTrading_CellEditor = new KDTDefaultCellEditor(tblDetail_isTrading_CheckBox);
//		tblDetail.getColumn("isTrading").setEditor(tblDetail_isTrading_CellEditor);
//		
//		
//		KDCheckBox tblDetail_isCounteract_CheckBox = new KDCheckBox();
//		tblDetail_isCounteract_CheckBox.setName("tblDetail_isCounteract_CheckBox");
//		KDTDefaultCellEditor tblDetail_isCounteract_CellEditor = new KDTDefaultCellEditor(tblDetail_isCounteract_CheckBox);
//		tblDetail.getColumn("isCounteract").setEditor(tblDetail_isCounteract_CellEditor);
	}
	
	@Override
	public void actionCopy_actionPerformed(ActionEvent arg0) throws Exception {
		// TODO Auto-generated method stub
//		Calendar cal1 = Calendar.getInstance();
//        cal1.setTime(new Date());
//        int total = 1;
//		for (int i = 0; i < total; i++) {
//			System.out.println("第" + (i + 1) + "条_________");
//			super.actionCopy_actionPerformed(arg0);
//			super.actionSave_actionPerformed(arg0);
//		}
//		Calendar cal2 = Calendar.getInstance();
//        cal2.setTime(new Date());
// 
//        long diff = (cal2.getTimeInMillis() - cal1.getTimeInMillis()) / 60000;
//        System.out.println(total + "条凭证数据完成，总共消耗" + diff + "分钟");
//		Calendar instance = Calendar.getInstance();
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//		Date date = sdf.parse("2023-08-28");
//		 System.out.println(new TestDemo().toString(instance, 5475));
//		
//		
//	       
		
		
	}

}
