package com.kingdee.eas.custom.businessbills;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;
import jxl.write.WritableWorkbook;

import com.kingdee.bos.Context;
import com.kingdee.eas.base.attachment.BoAttchAssoCollection;
import com.kingdee.eas.base.attachment.BoAttchAssoFactory;

public class VoucherUtil {

	
	public static void genContractVoucherByTemplate(Context ctx) throws Exception {
		
		
		VoucherTemplateInfo template=null;
	
	    template=VoucherTemplateFactory.getLocalInstance(ctx).getVoucherTemplateInfo("where name=3333");
		
		
	    
		byte[] excel=null;
		BoAttchAssoCollection bc=BoAttchAssoFactory.getLocalInstance(ctx).getBoAttchAssoCollection("select *,attachment.* where boID='"+template.getId()+"'");
	    if(bc.size()>0){
	    	excel=bc.get(0).getAttachment().getFile();
         }
		String fileName=new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
	    
        File dir = new File(fileName);
        if (!dir.exists() && dir.isDirectory())
        {
            dir.mkdirs();
        }
        
        BufferedOutputStream bos = null;
        FileOutputStream fos = null;
        File file = null;
        file = new File(fileName);
        fos = new FileOutputStream(file);
        bos = new BufferedOutputStream(fos);
        bos.write(excel);
	    
	    Workbook book = Workbook.getWorkbook(file);
	    WritableWorkbook wbe= Workbook.createWorkbook(file, book);
	    
	    if(book.getSheets().length>0){
	    	
	    	Sheet st=book.getSheet(0);
	    	
	    	Cell[] cs=st.getRow(0);
	    	
	    	Cell c=cs[0];
	    	//c.getContents().s;
	    }
		
	}
	
	
	
	
	
	
	
	
}
