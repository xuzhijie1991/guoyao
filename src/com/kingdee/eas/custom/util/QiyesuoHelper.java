package com.kingdee.eas.custom.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.util.UuidException;
import com.qiyuesuo.sdk.v2.SdkClient;
import com.qiyuesuo.sdk.v2.bean.Action;
import com.qiyuesuo.sdk.v2.bean.Category;
import com.qiyuesuo.sdk.v2.bean.Contract;
import com.qiyuesuo.sdk.v2.bean.Signatory;
import com.qiyuesuo.sdk.v2.bean.Stamper;
import com.qiyuesuo.sdk.v2.bean.TemplateParam;
import com.qiyuesuo.sdk.v2.bean.User;
import com.qiyuesuo.sdk.v2.http.StreamFile;
import com.qiyuesuo.sdk.v2.json.JSONUtils;
import com.qiyuesuo.sdk.v2.param.SignParam;
import com.qiyuesuo.sdk.v2.request.ContractDraftRequest;
import com.qiyuesuo.sdk.v2.request.ContractSendRequest;
import com.qiyuesuo.sdk.v2.request.ContractSignCompanyRequest;
import com.qiyuesuo.sdk.v2.request.DocumentAddByFileRequest;
import com.qiyuesuo.sdk.v2.request.DocumentDownloadRequest;
import com.qiyuesuo.sdk.v2.response.DocumentAddResult;
import com.qiyuesuo.sdk.v2.response.SdkResponse;
import com.qiyuesuo.sdk.v2.utils.IOUtils;

public class QiyesuoHelper {
	public static SdkClient client = null;

	//private static final String PLATFORM_NAME = "国药控股（上海）融资租赁有限公司";
	private static  String PLATFORM_NAME = "国药控股（中国）融资租赁有限公司";
	/**
	
	@param url 
	@param accessKey
	@param accessSecret
	@param fileName 本地电子收据文件路径及文件名 
	@return
	@throws Exception 
	 */
	public static Long signContract(String url, String accessKey,String accessSecret, String fileName, long category, long sealId,String company) throws Exception {
		if(client==null) {
			client = new SdkClient(url, accessKey, accessSecret);
			
		}
		//公司章赋值
         if(company!=null&&company.equals("")){
        	 PLATFORM_NAME=company;
         }
		
		SdkResponse<Contract> draft = draft(client, category, sealId);
		System.out.println("创建合同草稿成功，合同ID：{}"+ draft.getResult().getId());
		Long contractId = draft.getResult().getId();
		SdkResponse<DocumentAddResult> fileAddResult = addDocumentByFile(client, contractId, fileName);
		Long documentId1 = fileAddResult.getResult().getDocumentId();
		System.out.println("根据文件添加合同文档成功，文档ID：{"+documentId1+"}" );
		
		send(client, draft.getResult(), documentId1, null);
		System.out.println("合同发起成功");
		companySealSign(client, contractId, documentId1, sealId);
		System.out.println("公章签署成功");
		
		return documentId1;
		
		
	}
	
	/**
	
	@param contractId 契约锁返回的合同id
	
	@return 下载到EAS 的合同路径
	@throws FileNotFoundException 
	 */
	public static String downloadContract(Long contractId, String filePath, String fileName) throws FileNotFoundException {
		
		
		// 下载合同文档
		DocumentDownloadRequest request = new DocumentDownloadRequest(contractId);
		fileName = filePath+"\\"+fileName+".pdf";
		FileOutputStream fos = new FileOutputStream(fileName);
		client.download(request, fos);
		IOUtils.safeClose(fos);
		System.out.println("下载合同文档成功");
		
		return fileName;
		
	}
	
	/**
	根据业务分类配置创建合同草稿并发起合同
	
	@param client
	@param sealId 
	@param category 
	@return
	@throws Exception
	 */
	private static SdkResponse<Contract> draft(SdkClient client, long category, long sealId) throws Exception {
		Contract draftContract = new Contract();
		draftContract.setSubject("EAS电子收据"+System.currentTimeMillis());
		draftContract.setCategory(new Category(category));
		
		// 设置合同接收方
		// 公司接收方，设置签署流程：（1）合同审批，并指定审批人（2）公章签署（3）法人章签署
		Signatory platformSignatory = new Signatory();
		platformSignatory.setTenantType("COMPANY");
		platformSignatory.setTenantName(PLATFORM_NAME);
		platformSignatory.setSerialNo(1);
		//platformSignatory.setReceiver(new User("17621699044", "MOBILE"));
		// 合同公章签署流程
		Action sealAction = new Action("COMPANY", 1);
		sealAction.setSealId(sealId);
		//sealAction.set
		platformSignatory.addAction(sealAction);
		draftContract.addSignatory(platformSignatory);

		// 设置合同过期时间
		draftContract.setExpireTime("2030-12-31 23:59:59");
		draftContract.setSend(false); // 不发起合同

		String response = null;
		try {
			response = client.service(new ContractDraftRequest(draftContract));
		} catch (Exception e) {
			throw new Exception("创建合同草稿请求服务器失败，失败原因：" + e.getMessage());
		}
		SdkResponse<Contract> sdkResponse = JSONUtils.toQysResponse(response, Contract.class);
		if (!sdkResponse.getCode().equals(0)) {
			throw new Exception("创建合同草稿失败，失败原因：" + sdkResponse.getMessage());
		}
		return sdkResponse;
	}
	
	/**
	根据本地文件添加合同文档
	
	@param client
	@param contractId
	@param fileName 
	@return
	@throws Exception
	 */
	private static SdkResponse<DocumentAddResult> addDocumentByFile(SdkClient client, Long contractId, String fileName)
			throws Exception {
		// 进入本地文件
		StreamFile file = new StreamFile(
				new FileInputStream(new File(fileName))); //"E:\\eclipse-workspace\\国药电子收据.pdf"

		String response = null;
		try {
			// PDF为本地文件的类型，请修改为对应的本地文件类型
			response = client.service(new DocumentAddByFileRequest(contractId, file, "pdf", "由文件创建文档"));
		} catch (Exception e) {
			throw new Exception("根据文件添加文档请求服务器失败，失败原因：" + e.getMessage());
		}
		SdkResponse<DocumentAddResult> sdkResponse = JSONUtils.toQysResponse(response, DocumentAddResult.class);
		if (!sdkResponse.getCode().equals(0)) {
			throw new Exception("根据文件添加文档失败，失败原因：" + sdkResponse.getMessage());
		}
		return sdkResponse;
	}
	
	/**
	发起合同，并指定签署位置
	
	@param client
	@param draft
	@param documentId1
	@param documentId2
	@return
	@throws Exception
	 */
	private static SdkResponse send(SdkClient client, Contract draft, Long documentId1, Long documentId2)
			throws Exception {
		// 获取SignatoryId与ActionId，用于指定签署位置，公司签署位置需要指定ActionId,个人签署位置需要指定SignatoryId
		Long platformSignatoryId = null;
		Long personalSignatoryId = null;
		Long companySealActionId = null;
		for (Signatory signatory : draft.getSignatories()) {
			// 获取平台方SignatoryId，以及对应的公章签署ActionId和法人章签署ActionId
			if (signatory.getTenantName().equals(PLATFORM_NAME) && signatory.getTenantType().equals("COMPANY")) {
				platformSignatoryId = signatory.getId();
				for (Action action : signatory.getActions()) {
					if (action.getType().equals("COMPANY")) {
						companySealActionId = action.getId();
					}
				}
			}
			// 获取个人签署方（本例只有一个个人签署方）
			if (signatory.getTenantType().equals("PERSONAL")) {
				personalSignatoryId = signatory.getId();
			}
		}
		// 指定平台方签署位置
		// 公章签署位置
		Stamper sealStamper = new Stamper();
		sealStamper.setType("COMPANY");
		sealStamper.setActionId(companySealActionId);
		sealStamper.setDocumentId(documentId1);
		sealStamper.setOffsetX(0.2);
		sealStamper.setOffsetY(0.3);
		sealStamper.setPage(1);

		// 公章时间戳签署位置
//		Stamper timeStamper = new Stamper();
//		timeStamper.setType("TIMESTAMP");
//		timeStamper.setActionId(companySealActionId);
//		timeStamper.setDocumentId(documentId1);
//		timeStamper.setOffsetX(0.4);
//		timeStamper.setOffsetY(0.7);
//		timeStamper.setPage(1);


		String response = null;
		try {
			response = client.service(new ContractSendRequest(draft.getId(),
					Arrays.asList(sealStamper))); //timeStamper
		} catch (Exception e) {
			throw new Exception("发起合同请求服务器失败，失败原因：" + e.getMessage());
		}
		SdkResponse sdkResponse = JSONUtils.toQysResponse(response);
		if (!sdkResponse.getCode().equals(0)) {
			throw new Exception("发起合同失败，失败原因：" + sdkResponse.getMessage());
		}
		return sdkResponse;
	}
	
	/**
	公司公章签署
	若指定了公章签署位置，则使用指定的配置
	若未指定签署位置，需要在签署时指定签署位置
	
	@param client
	@param contractId
	@param documentId1
	@param documentId2
	@return
	@throws Exception
	 */
	private static SdkResponse companySealSign(SdkClient client, Long contractId, Long documentId1, Long SealId)
			throws Exception {
		SignParam param = new SignParam();
		param.setContractId(contractId);
		Stamper sealStamper=new Stamper();
		sealStamper.setType("COMPANY");
		sealStamper.setDocumentId(documentId1);
		sealStamper.setSealId(SealId);
		sealStamper.setOffsetX(0.2);
		sealStamper.setOffsetY(0.1);
		sealStamper.setPage(1);
		param.setStampers(Arrays.asList(sealStamper));
		/*
		//公章签署位置
		Stamper sealStamper=new Stamper();
		sealStamper.setType("COMPANY");
		sealStamper.setDocumentId(documentId1);
		sealStamper.setSealId(2490828768980361630L);
		sealStamper.setOffsetX(0.2);
		sealStamper.setOffsetY(0.4);
		sealStamper.setPage(1);
		//时间戳签署位置
		Stamper timeStamper=new Stamper();
		timeStamper.setType("TIMESTAMP");
		timeStamper.setDocumentId(documentId1);
		timeStamper.setOffsetX(0.3);
		timeStamper.setOffsetY(0.2);
		timeStamper.setPage(1);
		//骑缝章签署位置
		Stamper acrossStamper=new Stamper();
		acrossStamper.setType("ACROSS_PAGE");
		acrossStamper.setDocumentId(documentId1);
		acrossStamper.setSealId(2490828768980361630L);
		acrossStamper.setOffsetY(0.4);
		param.setStampers(Arrays.asList(sealStamper,timeStamper,acrossStamper));
		 */
		String response = null;
		try {
			response = client.service(new ContractSignCompanyRequest(param));
		} catch (Exception e) {
			throw new Exception("公章签署请求服务器失败，失败原因：" + e.getMessage());
		}
		SdkResponse sdkResponse = JSONUtils.toQysResponse(response);
		if (!sdkResponse.getCode().equals(0)) {
			throw new Exception("公章签署失败，失败原因：" + sdkResponse.getMessage());
		}
		return sdkResponse;
	}
	
	/**
	 根据文件路径读取字节流
	 @param filePath 文件路径
	 @return byte[]
	 @throws IOException 
	 
	  */
	 public static byte[] getBytes(String filePath) throws IOException   {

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

	 
}
