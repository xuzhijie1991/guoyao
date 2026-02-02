package com.kingdee.eas.custom.app;

import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.ejb.*;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
import com.kingdee.bos.olap.util.ByteArrayOutputStream;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;
import com.kingdee.bos.service.message.mail.MailMessage;
import com.kingdee.eas.base.reportmeta.ctrlreport.email.ByteArrayDataSource;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.CusParamCollection;
import com.kingdee.eas.custom.CusParamFactory;
import com.kingdee.eas.custom.CusParamInfo;
import com.kingdee.eas.custom.DateUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.sun.xml.internal.messaging.saaj.packaging.mime.internet.MimeUtility;


public class DisCheckFacadeControllerBean extends AbstractDisCheckFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.app.DisCheckFacadeControllerBean");
    
    private final String discheck_email = "discheck_email";
    private final String discheck_path = "discheck_path";
    private final String discheck_emailfrom = "discheck_emailfrom";
    private final String discheck_emailhostadress = "discheck_emailhostadress";
    private final String discheck_sendpassword = "discheck_sendpassword";
    private final String discheck_port = "discheck_port";
    private final String discheck_testfile = "discheck_testfile";

    
    private final String[] columnNames = new String[]{
    		"公司编码","业务合同编号", "承租人", "业务类型", "起租日", "利息", 
    		"咨询费", "手续费", "返利收入", "税后利息", "税后咨询费", 
    		"税后手续费", "税后返利收入", "合同信息利息收入", "合同信息咨询费收入", "合同信息手续费收入", 
    		"收入分布利息收入", "收入分布咨询费收入", "收入分布手续费收入", "合同信息利息收入差异", "合同信息咨询费收入差异",
    		"合同信息手续费收入差异","收入分布利息收入差异","收入分布咨询费收入差异","收入分布手续费收入差异","是否差异"
    };


    private String getParamValueByKey(Context ctx, String key) throws BOSException, EASBizException {
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
        viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("number", key, CompareType.EQUALS));
        viewInfo.getSelector().add(new SelectorItemInfo("id"));
        viewInfo.getSelector().add(new SelectorItemInfo("simpleName"));
        CusParamCollection coll;
        if(ctx != null) {
        	coll = CusParamFactory.getLocalInstance(ctx).getCusParamCollection(viewInfo);
		} else {
			coll = CusParamFactory.getRemoteInstance().getCusParamCollection(viewInfo);
		}
        if(coll.size() == 0) return null;
        return coll.get(0).getSimpleName();
	}
    
    @Override
    protected void _process(Context ctx) throws BOSException, EASBizException {
    
		//发件人邮箱
	    String from = this.getParamValueByKey(ctx, discheck_emailfrom);
	    if(from == null || "".equals(from)) {
	    	throw new EASBizException(new NumericExceptionSubItem("800","discheck_emailfrom参数未配置，请联系管理员"));
	    }
		//指定发送邮件的主机
		String hostName = this.getParamValueByKey(ctx, discheck_emailhostadress);
		if(hostName == null || "".equals(hostName)) {
			throw new EASBizException(new NumericExceptionSubItem("800","discheck_emailhostadress参数未配置，请联系管理员"));
		}
		//邮箱密码
	    String password = this.getParamValueByKey(ctx, discheck_sendpassword);
	    if(password == null || "".equals(password)) {
	    	throw new EASBizException(new NumericExceptionSubItem("800","discheck_sendpassword参数未配置，请联系管理员"));
	    }
		//端口号
		String port = this.getParamValueByKey(ctx,discheck_port);
	    if(port == null || "".equals(port)) {
	    	throw new EASBizException(new NumericExceptionSubItem("800","discheck_port参数未配置，请联系管理员"));
	    }
		// 参数
    	String emails = this.getParamValueByKey(ctx, discheck_email);
    	if(emails == null || "".equals(emails)) {
    		throw new EASBizException(new NumericExceptionSubItem("800", "discheck_email参数未配置，请联系管理员"));
    	}
    	String[] emailArr = emails.split(";");
    	String path = this.getParamValueByKey(ctx, discheck_path);
    	if(path == null) {
    		throw new EASBizException(new NumericExceptionSubItem("800", "discheck_path参数未配置，请联系管理员"));
    	}
    	// testfile
    	String testfile = this.getParamValueByKey(ctx,discheck_testfile);
    	// 查询数据
    	StringBuilder sql = new StringBuilder();
    	sql.append(" /*dialect*/ ");
    	sql.append(" select * from CV_A_DISCHECK ");
  	try {
    		IRowSet rs = DbUtil.executeQuery(ctx, sql.toString(), new Object[]{});
    		Object[] result = this.createWorkSheet(rs);
    		Workbook newWorkBook2007 = (Workbook)result[0];
    		boolean hasError = (Boolean)result[1];
    		String fullPath = this.writeToFile(path, newWorkBook2007);
    		if(hasError) {
    			this.sendEmail(fullPath, emailArr,from,hostName,password,port,testfile);
    		}
    	} catch (Exception ex) {
    		throw new BOSException(ex);
    	}
    }
    //发送邮件
    private void sendEmail(String fullPath, 
    		String[] emailArr, 
    		final String from, 
    		String hostName, 
    		final String password, 
    		String port,
    		String testfile) throws Exception {
    	if(testfile != null && !"".equals(testfile)) {
    		fullPath = testfile;
    	}
        File file =new File(fullPath);
    	InternetAddress[] address = null;
    	List list = new ArrayList();
    	for(int i =0;i<emailArr.length;i++){
    		list.add(new InternetAddress(emailArr[i]));
    	}
    	address =(InternetAddress[]) list.toArray(new InternetAddress[list.size()]);
    	
    	Properties properties = System.getProperties();
    	//设置邮件服务器
    	properties.setProperty("mail.smtp.host",hostName);
    	//设置端口号
    	properties.put("mail.smtp.port", port);
    	//用户认证
    	properties.put("mail.smtp.auth", "true");
    	Session session = Session.getDefaultInstance(properties,new Authenticator(){
    		//密码验证
    		public PasswordAuthentication getPasswordAuthentication(){
    			return new PasswordAuthentication(from,password);
    		}
    	});
    	MimeMessage message = new MimeMessage(session);
    	message.setFrom(new InternetAddress(from));
    	//message.addRecipient(Message.RecipientType.TO, new InternetAddress("1870211102@qq.com"));
    	message.setSubject("收入分布自检");
    	Multipart multipart = new MimeMultipart();
    	MimeBodyPart fileBody = new MimeBodyPart();
    	DataSource source = new FileDataSource(fullPath);
    	//设置数据源
    	fileBody.setDataHandler(new DataHandler(source));
    	fileBody.setFileName(MimeUtility.encodeText(file.getName()));
    	multipart.addBodyPart(fileBody);
    	message.setContent(multipart);
    	//发送多人
    	Transport.send(message,address);
    }
    
    private String writeToFile(String path, Workbook newWorkBook2007) throws Exception {		
    	FileOutputStream os =null;
		try {
			String year = DateUtil.convert2String(new Date(), "yyyy");
			String fileName = DateUtil.convert2String(new Date(), "yyyyMMddHHmmss") + ".xlsx";
			if(path.endsWith("/") || path.endsWith("\\")) {
				path = path + year;
			} else {
				path = path + "/" + year;
			}
			File parent = new File(path);
	        if (!parent.exists()) {
	            parent.mkdirs();
	        }
	        File file = new File(path,fileName);
	        os = new FileOutputStream(file);
	        String fullPath = file.getAbsolutePath();
	        newWorkBook2007.write(os);
	        os.flush();
	        os.close();
	        return fullPath;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        	try {
        		if(os != null) {
        			os.flush();
        	        os.close();
        		}
        	} catch (Exception e) {
        		e.printStackTrace();
        	}
        }
        return null;
    }
    
    private Object[] createWorkSheet(IRowSet rs) throws Exception {
    	Workbook newWorkBook2007 = new XSSFWorkbook();
		Sheet sheet = newWorkBook2007.createSheet("收入分布自检");
		//
		Row headerRow = sheet.createRow(0);
		Font font = sheet.getWorkbook().createFont();
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		CellStyle style = sheet.getWorkbook().createCellStyle();
		style.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setFont(font);
		for (int i = 0; i < columnNames.length; i++) {
			Cell headerCell = headerRow.createCell(i);
			headerCell.setCellStyle(style);
			headerCell.setCellValue(columnNames[i]);
		}
		for (int i = 0; i < columnNames.length; i++) {
			int columnWidth = (columnNames[i].getBytes().length + 2) * 256;
			sheet.setColumnWidth(i, columnWidth);
		}
		//
		int index = 0;
		Boolean hasError = false;
		while (rs.next()) {
			index ++;
			Row row = sheet.createRow(index);
			for (int i = 0; i < columnNames.length; i++) {
				Cell cell = row.createCell(i);
				if(columnNames[i].equals("公司编码")
						|| columnNames[i].equals("业务合同编号")
						|| columnNames[i].equals("承租人")
						|| columnNames[i].equals("业务类型")
						|| columnNames[i].equals("是否差异")) {
					cell.setCellValue(rs.getString(columnNames[i]));
				} else if(columnNames[i].equals("起租日")) {
					try {
						Date date = rs.getDate(columnNames[i]);
						if(date != null) {
							String dateStr = DateUtil.convert2String(date, "yyyy-MM-dd");
							cell.setCellValue(dateStr);
						} else {
							cell.setCellValue("");
						}
					} catch (Exception ex) {
						cell.setCellValue("");
						ex.printStackTrace();
					}
				} else {
					cell.setCellValue(rs.getBigDecimal(columnNames[i]).doubleValue());
				}
				// 是否差异
				if(columnNames[i].equals("是否差异")) {
					if("是".equals(rs.getString(columnNames[i]))) {
						hasError = true;
					}
				}
			}
    	}
		//
		return new Object[]{newWorkBook2007,hasError};
    }
}