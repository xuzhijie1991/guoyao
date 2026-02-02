package com.kingdee.eas.custom.businessbills;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfCopy;
import com.itextpdf.text.pdf.PdfSmartCopy;
import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;
import com.kingdee.eas.custom.util.FileToBinaryHelper;
import com.kingdee.eas.custom.util.QiyesuoHelper;
import com.qiyuesuo.sdk.v2.utils.MD5;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.String;

public class QiyesuoFacadeControllerBean extends AbstractQiyesuoFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.businessbills.QiyesuoFacadeControllerBean");

	@Override
	public Map foundDownUrl(Context ctx, String url, String appkey,
			String appsecret, long category, long sealId, byte[] by,String easpath)
			throws BOSException {
		// TODO Auto-generated method stub
		Map map=new HashMap();
		//String easpath="D:/KingdeeServer/EAS82/ServerFile/pdf/";//服务上，固定地址
		byte[] pdfby=null;//返回前端的二进制流
		try {
			// TODO Auto-generated method stub
			//二进制流转换成文件保存
			String newpdfpath=easpath+System.currentTimeMillis()+".pdf";//新建的pdf文件
			String fileNameNew =FileToBinaryHelper.BinarybyFile(newpdfpath, by);
			System.out.println("服务端保存pdf：" +fileNameNew);
			
			String company=null;
			//调用契约锁接口
			Long documentId = QiyesuoHelper.signContract(url, appkey, appsecret, fileNameNew, category, sealId,company);
			System.out.println("Sign Success:" + documentId);
			System.out.println("下载加密前：" + fileNameNew);
			fileNameNew = MD5.toMD5(fileNameNew);
			System.out.println("下载地址加密后：" + fileNameNew);
			//download sealedPDF files
			String pdfFileName = QiyesuoHelper.downloadContract(documentId, easpath , fileNameNew);
			System.out.println("下载成功：" + pdfFileName);

			//将生成的电子文档转换成二进制流
			pdfby=FileToBinaryHelper.FilebyBinary(pdfFileName);
			//pdfby=FileToBinaryHelper.FilebyBinary(fileNameNew);
			map.put("pdfby", pdfby);//二进流
			map.put("pdfname", fileNameNew);//加密后的名称
			//map.put("pdfname", "3432f");//加密后的名称
			System.out.println("返回前端map：" + map.toString());
			List hh=new ArrayList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
		return map;
	}

}