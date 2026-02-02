/**
 * output package name
 */
package com.kingdee.eas.custom.simplytools.vouchercheck.client;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JFileChooser;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.client.f7.NewCompanyF7;
import com.kingdee.eas.custom.simplytools.vouchercheck.VoucherCheckFacadeFactory;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

/**
 * output class name
 */
public class Configs extends AbstractConfigs
{
    private static final Logger logger = CoreUIObject.getLogger(Configs.class);
    
    /**
     * output class constructor
     */
    public Configs() throws Exception
    {
        super();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	initCompanyF7();
    	initCompent();
    	bindEvent();
    }
    private void bindEvent() {
		// TODO Auto-generated method stub
		this.btnOK.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					btnOK();
				} catch (BOSException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
					MsgBox.showError(e1.getMessage());
				} catch (UnsupportedEncodingException e2) {
					// TODO Auto-generated catch block
					e2.printStackTrace();
					MsgBox.showError(e2.getMessage());
				}
			}

			

		});
		
	}
    
    private Connection contectDB(String jsonStr) throws SQLException, ClassNotFoundException{
    	System.out.println("JSON字符串为：" + jsonStr);
    	String className = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    	Class.forName(className);
		JSONObject json = JSONObject.parseObject(jsonStr);
		String username = json.getString("username");
		String password = json.getString("password");
		String host = json.getString("host");
		String port = json.getString("port");
		String ex = json.getString("ex");
//		jdbc:sqlserver://localhost:1433;databaseName=mydatabase;user=sa;password=123456
		String dbURL = "jdbc:sqlserver://" + host + ":" + port + ";databaseName=" + ex;
		System.out.println(dbURL);
		return DriverManager.getConnection(dbURL, username, password);
    }
    
    private void btnOK() throws BOSException, UnsupportedEncodingException {
		// TODO Auto-generated method stub
		Object companyObj = this.company.getValue();
		String period = this.period.getText();
		if (companyObj == null && StringUtils.isEmpty(period)) {
			MsgBox.showWarning("请选择公司和期间");
			return;
		}
		String dbSrc = this.dbSrc.getText(), dbDest = this.dbDest.getText();
		if (StringUtils.isEmpty(dbSrc) || StringUtils.isEmpty(dbDest)) {
			MsgBox.showWarning("请输入源数据库和目标数据的连接配置");
			return;
		}
		CompanyOrgUnitInfo company = (CompanyOrgUnitInfo)companyObj;
//		String filePath = chooser(this, "xlsx");
		StringBuffer changeLog = new StringBuffer();
		changeLog.append("正在连接源数据库...").append("\r\n");
		result.setText(changeLog.toString());
		Connection dbContectionSrc = null;
		try {
			dbContectionSrc = contectDB(dbSrc);
			if (dbContectionSrc == null) {
				changeLog.append("未连接到对应的数据库，请检查配置：").append("\r\n").append(dbSrc);
				result.setText(changeLog.toString());
			}
		} catch (SQLException e) {
			changeLog.append("连接数据库失败：").append("\r\n").append(e.getMessage());
			result.setText(changeLog.toString());
			return;
		} catch (ClassNotFoundException e) {
			changeLog.append("连接数据库失败：").append("\r\n").append(e.getMessage());
			result.setText(changeLog.toString());
			return;
		}
		
//		if (StringUtils.isEmpty(dbSrcResponse)) {
//			changeLog.append("连接成功").append("\r\n");
//			result.setText(changeLog.toString());
//		} else {
//			changeLog.append(dbSrcResponse).append("\r\n");
//			result.setText(changeLog.toString());
//			return;
//		}
		
		Connection dbContectionDest = null;
		try {
			dbContectionDest = contectDB(dbDest);
			if (dbContectionDest == null) {
				changeLog.append("未连接到对应的数据库，请检查配置：").append("\r\n").append(dbSrc);
				result.setText(changeLog.toString());
			}
		} catch (SQLException e) {
			changeLog.append("连接数据库失败：").append("\r\n").append(e.getMessage());
			result.setText(changeLog.toString());
			return;
		} catch (ClassNotFoundException e) {
			changeLog.append("连接数据库失败：").append("\r\n").append(e.getMessage());
			result.setText(changeLog.toString());
			return;
		}
		
		JSONObject json = new JSONObject();
		String companyNumber = company.getNumber();
		json.put("company", companyNumber);
		json.put("period", period);
		Map<String, Boolean> statusMap = new HashMap<String, Boolean>();
		statusMap.put("save", save.isSelected());
		statusMap.put("submit", submit.isSelected());
		statusMap.put("audit", audit.isSelected());
		statusMap.put("post", post.isSelected());
		json.put("status", JSONObject.toJSONString(statusMap));
		
		changeLog.append("正在对比凭证总数据...").append("\r\n");
		result.setText(changeLog.toString());
		
		changeLog.append("正在初始化VOUCHER_CHECK_HEAD表数据...").append("\r\n");
		result.setText(changeLog.toString());
		
		String response = VoucherCheckFacadeFactory.getRemoteInstance().checkHead(dbContectionSrc, dbContectionDest, JSONObject.toJSONString(json));
		JSONObject responseJson = JSONObject.parseObject(response);
		changeLog.append(responseJson.getString("msg")).append("\r\n");
		result.setText(changeLog.toString());
		if (!responseJson.getBoolean("isSuccess")) {
			return;
		}
		
		
		changeLog.append("正在初始化VOUCHER_CHECK_ENTRY表数据...").append("\r\n");
		result.setText(changeLog.toString());
		
		changeLog.append("正在初始化VOUCHER_CHECK_ASSIST表数据...").append("\r\n");
		result.setText(changeLog.toString());
		
		
	}
    
    private void initCompent() {
		// TODO Auto-generated method stub
		this.btnOK.setText("开始对比");
	}
    private void initCompanyF7() {
		// TODO Auto-generated method stub
		NewCompanyF7 comF7 = new NewCompanyF7(this);
		comF7.setNeedConsiderFaultTree(false);
		comF7.setMultiSelect(false);
		this.company.setEditable(true);
        this.company.setEditFormat("$number$");
        this.company.setCommitFormat("$number$");
        this.company.setDisplayFormat("$name$");
		this.company.setSelector(comF7);
		this.company.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyQuery");
	}
    /**
     * 文件选择器，返回文件路径，用于前端
     * @param comp 父窗口
     * @return 文件路径
     * 
     */
    public String chooser(Component comp){
        
        String filePath = null; //文件路径
        JFileChooser chooser = new JFileChooser();
        chooser.showOpenDialog(comp); //文件选择窗口
        if(chooser.getSelectedFile() == null){
            SysUtil.abort();
        }
        filePath = chooser.getSelectedFile().getPath(); //文件路径
        
        return filePath;
        
    }
     
    /**
     * 文件选择器，校验文件格式并返回文件路径，用于前端
     * @param comp 父窗口
     * @param format 文件格式（e.g .xls）
     * @return 文件路径
     * 
     */
    public String chooser(Component comp, String format){
        
        String filePath = null; //文件路径
        JFileChooser chooser = new JFileChooser();
        chooser.showOpenDialog(comp); //文件选择窗口
        if(chooser.getSelectedFile() == null){
            SysUtil.abort();
        }
        String fileName = chooser.getSelectedFile().getName(); //获取文件名
        if(!fileName.endsWith(format)){
            MsgBox.showWarning(comp, "文件格式错误！应为" + format + "格式。");
            SysUtil.abort();
        }
        filePath = chooser.getSelectedFile().getPath(); //文件路径
        return filePath;
        
    }
    
}