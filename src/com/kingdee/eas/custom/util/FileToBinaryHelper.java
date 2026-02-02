package com.kingdee.eas.custom.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfCopy;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfSmartCopy;
import com.qiyuesuo.sdk.v2.SdkClient;
import com.qiyuesuo.sdk.v2.bean.Contract;
import com.qiyuesuo.sdk.v2.response.SdkResponse;

public class FileToBinaryHelper {
    
	//文件转换成字节流
	public static byte[] FilebyBinary(String filePath)throws Exception {
			  File file = new File(filePath);
			  long fileSize = file.length();
			  if (fileSize > Integer.MAX_VALUE) {
			   return null;
			  }
			  FileInputStream in = new FileInputStream(file);
			  byte[] bytes = new byte[(int) fileSize];
			  int offset = 0;
			  int read = 0;
			  while (offset < bytes.length && (read = in.read(bytes, offset, bytes.length - offset)) >= 0) {
			   offset += read;
			  }
			  //确保所有数据均被读取
			  if (offset != bytes.length) {
			   throw new IOException("Could not completely read file " + file.getName());
			  }
			  in.close();
			  file=null;
			  in = null;
			  return bytes;
			
	}
	
	//字节流转换成文件
	public static String BinarybyFile(String path,byte[] by)throws Exception {
		String filepath="";
        Document document = new Document(); // 建立文档
		FileOutputStream  outputStream=new FileOutputStream(path);
		outputStream.write(by,0,by.length);
		PdfCopy p = new PdfSmartCopy(document,outputStream); // 生成的目标PDF文件
		outputStream.close();
		return path;
	}
	
	//删除文件
	public static void  FileDelete(String path)throws Exception {
		if(path!=null){
			File file = new File(path);
			if(file.exists()){
				file.delete();
			}
		}
		
	}
	
}
