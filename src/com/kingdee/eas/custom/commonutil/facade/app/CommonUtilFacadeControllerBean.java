package com.kingdee.eas.custom.commonutil.facade.app;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.axis.AxisEngine;
import org.apache.axis.MessageContext;
import org.apache.axis.transport.http.HTTPConstants;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.framework.IBizCtrl;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.webservice.WSConfig;
import com.kingdee.eas.base.param.ParamInfo;
import com.kingdee.eas.base.param.util.ParamManager;
import com.kingdee.eas.base.permission.IPermission;
import com.kingdee.eas.base.permission.PermissionFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogCollection;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo;
import com.kingdee.eas.custom.commonutil.basedata.ICommonLog;
import com.kingdee.eas.custom.commonutil.basedata.StatusEnum;
import com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleFactory;
import com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleInfo;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.cf.CapitalBizPostFacadeFactory;
import com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class CommonUtilFacadeControllerBean extends
		AbstractCommonUtilFacadeControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.commonutil.facade.app.CommonUtilFacadeControllerBean");
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
	private int index = 0;

	private String logFilePath = "D:/commonlog/";

	protected void _checkMulCalls(Context ctx, int limit) throws BOSException,
			EASBizException {
		registerIP(ctx, limit);
	}

	private void registerIP(Context ctx, int limit) throws EASBizException,
			BOSException {
		// TODO Auto-generated method stub
		MessageContext msgContext = AxisEngine.getCurrentMessageContext();
		if (msgContext == null) {
			return;
		}
		HttpServletRequest request = (HttpServletRequest) msgContext
				.getProperty(HTTPConstants.MC_HTTP_SERVLETREQUEST);
		String ip = request.getRemoteAddr();// 请求方IP
		String interfaceName = msgContext.getTargetService(); // 接口名称
		System.out.println(ip + "  请求    " + interfaceName + "  接口 ");
		// 校验是否频繁调用
		checkMulCalls(ctx, ip, interfaceName, limit);
		WSIPVisitScheduleInfo scheduleInfo = new WSIPVisitScheduleInfo();
		scheduleInfo.setNumber("WSIP" + getCurrentTimeStamp(ctx));
		scheduleInfo.setClientIP(ip);
		scheduleInfo.setBizDate(new Date());
		scheduleInfo.setInterfaceName(interfaceName);
		try {
			WSIPVisitScheduleFactory.getLocalInstance(ctx).addnew(scheduleInfo);
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void checkMulCalls(Context ctx, String clientHostIP,
			String interfaceName, int limit) throws EASBizException {
		// TODO Auto-generated method stub
		long currentTime = new Date().getTime();
		WSIPVisitScheduleInfo scheduleInfo = null;
		String oql = "select bizDate where clientIP = '" + clientHostIP + "'";
		if (!StringUtils.isEmpty(interfaceName)) {
			oql = oql + " and interfaceName = '" + interfaceName + "'";
		}
		oql = oql + " order by bizDate desc";
		try {
			scheduleInfo = WSIPVisitScheduleFactory.getLocalInstance(ctx)
					.getWSIPVisitScheduleCollection(oql).get(0);
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (scheduleInfo != null) {
			long bizDateTime = scheduleInfo.getBizDate().getTime();
			long diffSecond = Math.abs(currentTime - bizDateTime);
			if (diffSecond < limit) {
				throw new EASBizException(new NumericExceptionSubItem("",
						"请勿频繁调用接口，至少间隔" + (limit - diffSecond) + "毫秒之后再尝试调用"));
			}
		}
	}

	protected void _checkRomoteLocate(Context ctx) throws BOSException,
			EASBizException {
		String romoteLocate = WSConfig.getRomoteLocate();
		if (StringUtils.isEmpty(romoteLocate) || Boolean.valueOf(romoteLocate)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"当前端口未启用安全模式，请更换端口或者配置服务器！"));
		}
	}

	protected String _getCurrentTimeStamp(Context ctx) throws BOSException {
		return String.valueOf(System.currentTimeMillis());
	}

	protected void _addLog(Context ctx, String interfaceType,
			String eleasingCode, String requestStr, String responseStr,
			boolean isSuccess, String remark) throws BOSException {
		// TODO Auto-generated method stub
		System.out.println("request:" + requestStr);
		System.out.println("responseStr:" + responseStr);
		String exceptionMsg = null;
		try {
			MessageContext msgContext = AxisEngine.getCurrentMessageContext();
			String clientIP = null;
			if (msgContext != null) {
				HttpServletRequest request = (HttpServletRequest) msgContext
						.getProperty(HTTPConstants.MC_HTTP_SERVLETREQUEST);
				clientIP = request.getRemoteAddr();// 请求方IP
				System.out.println("msgContext：" + clientIP);
			}
			if (StringUtils.isEmpty(clientIP)) {
				clientIP = ctx.getClientHostIP();
				System.out.println("ctx：" + clientIP);
			}
			System.out.println("当前客户端IP是：" + clientIP);
			ICommonLog commonLog = CommonLogFactory.getLocalInstance(ctx);
			CommonLogInfo logInfo = new CommonLogInfo();
			logInfo.setEleasingCode(eleasingCode);

			logInfo.put("prefix", "JKRZ");
			String num = CommonUtilFacadeFactory.getLocalInstance(ctx)
					.getCustomNum(logInfo, 6);
			ParamInfo paramInfo = ParamManager
					.getParamByNumber(ctx, "LOG_PATH");
			if (paramInfo != null) {
				logFilePath = paramInfo.getDefaultValue();
				// if (!logFilePath.endsWith(File.separator)) {
				// logFilePath = logFilePath + File.separator;
				// }
			}
			String filePath = logFilePath + interfaceType + File.separator
					+ num + File.separator;
			if (!StringUtils.isEmpty(requestStr) && requestStr.length() > 1000) {
				new File(filePath).mkdirs();
				File file = new File(filePath + "requestMsg.txt");
				PrintStream ps = new PrintStream(new FileOutputStream(file));
				ps.print(requestStr);
				requestStr = "请求报文内容过长，已生成对应的txt文件，请联系管理员进行查看__"
						+ file.getAbsolutePath();
			}
			if (!StringUtils.isEmpty(responseStr)
					&& responseStr.length() > 1000) {
				new File(filePath).mkdirs();
				File file = new File(filePath + "responseStr.txt");
				PrintStream ps = new PrintStream(new FileOutputStream(file));
				ps.print(responseStr);
				responseStr = "响应结果内容过长，已生成对应的txt文件，请联系管理员进行查看__"
						+ file.getAbsolutePath();
			}
			logInfo.setRequestMsg(requestStr);
			logInfo.setResponseMsg(responseStr);
			logInfo.setNumber(num);
			logInfo.setName(interfaceType);
			logInfo.setDescription(remark);
			logInfo.setClientIP(clientIP);
			if (isSuccess) {
				logInfo.setStatus(StatusEnum.SUCCESS);
			} else {
				logInfo.setStatus(StatusEnum.FAIL);
			}
			logInfo.setBizDate(new Date());
			System.out.println("保存日志（" + eleasingCode + "）：" + System.currentTimeMillis());
			IObjectPK objectPK = commonLog.addnew(logInfo);
			ctx.put("logID", objectPK.toString());
		} catch (EASBizException e) {
			exceptionMsg = e.getMessage();
			e.printStackTrace();
		} catch (BOSException e) {
			exceptionMsg = e.getMessage();
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			exceptionMsg = e.getMessage();
			e.printStackTrace();
		}
		if (exceptionMsg != null && index == 0) {
			index = 1;
			_addLog(ctx, interfaceType, eleasingCode, requestStr, exceptionMsg,
					false, remark);
		} else {
			System.out.println("避免进入死循环，已取消日志记录，错误原因是：" + exceptionMsg);
		}

	}
	private CommonLogInfo getLog(Context ctx, String eleasingCode) throws BOSException{
		
		ICommonLog instance = CommonLogFactory.getLocalInstance(ctx);
		CommonLogCollection logCollection = instance.getCommonLogCollection(
				"where eleasingCode = '" + eleasingCode + "'");
		System.out.println("根据eleasingCode查询到" + logCollection.size() + "条");
		CommonLogInfo logInfo = logCollection.get(0);
//		if (logInfo == null) {
//			System.out.println("日志未找到，等待报文日志落库");
//			try {
//				Thread.sleep(1000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			index++;
//			logInfo = getLog(ctx, eleasingCode, index, total);
//		}
		return logInfo;
	}
	@Override
	protected void _callbackLogOfFail(Context ctx, String eleasingCode,
			String msg) throws BOSException {
		// TODO Auto-generated method stub
		// Object object = ctx.get("logID");
		System.out.println("正在反写日志信息（" + eleasingCode + "）：" + System.currentTimeMillis());
		if (StringUtils.isEmpty(eleasingCode)) {
			System.out.println("eleasingCode为空");
			return;
		}
		// logger.info("日志ID为：" + object.toString());
		int count = 10;
		try {
			ParamInfo paramInfo = ParamManager.getParamByNumber(ctx, "DIFF_SECONDS_FOR_LOG");
			if (paramInfo != null) {
				count = Integer.valueOf(paramInfo.getDefaultValue());
			}
		} catch (EASBizException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (NumberFormatException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		CommonLogInfo logInfo = null;
		int index = 1;
		while (index < count) {
			logInfo = getLog(ctx, eleasingCode);
			if (logInfo != null) {
				break;
			}
			index++;
		}
		if (logInfo == null) {
			System.out.println("至始至终未找到对应的报文日志");
			_addLog(ctx, "资财一体化接口_临时", eleasingCode + "_FAIL", null, null, false, "等待了" + count + "秒后，至始至终未找到对应的报文日志");
			return;
		}
		// CommonLogInfo logInfo =
		// instance.getCommonLogCollection("where id = '" + object.toString() +
		// "'").get(0);
		System.out.println("正在更新字段");
		logInfo.setStatus(StatusEnum.FAIL);
		logInfo.setResponseMsg("{\"result\":\"-1\",\"msg\":\"" + msg + "\"}");
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("status"));
		sic.add(new SelectorItemInfo("responseMsg"));
		try {
			ICommonLog instance = CommonLogFactory.getLocalInstance(ctx);
			instance.updatePartial(logInfo, sic);
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	protected void _sendMsg(Context ctx, String title, String body,
			String sender, String receiveID) throws BOSException {
		com.kingdee.bos.service.message.agent.Sender senderAgent = com.kingdee.bos.service.message.agent.MessageSender
				.getInstance();
		com.kingdee.bos.service.message.Message message;
		java.util.Locale locale = ctx.getLocale();
		// com.kingdee.bos.service.message.agent
		message = com.kingdee.bos.service.message.agent.MessageFactory
				.newMessage("kingdee.workflow");
		message.setLocaleStringHeader("title", title, locale);
		message.setLocaleStringHeader("sender", sender, locale);
		message.setLocaleStringHeader("body", body, locale);
		message.setIntHeader("type",
				com.kingdee.eas.base.message.MsgType.NOTICE_VALUE);
		message.setIntHeader("bizType",
				com.kingdee.eas.base.message.MsgBizType.OFFICE_VALUE);
		message.setIntHeader("sourceStatus",
				com.kingdee.eas.base.message.MsgSourceStatus.EMPTY_VALUE);
		message.setIntHeader("priority",
				com.kingdee.eas.base.message.MsgPriority.MIDDLE_VALUE);
		message.setStringHeader("databaseCenter", ctx.getAIS());
		message.setStringHeader("solution", ctx.getSolution());
		message.setStringHeader("receiver", receiveID);
		senderAgent.sendMessage(message);
	}

	@Override
	protected String _getCustomNum(Context ctx, IObjectValue model, int ws)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		if (model == null) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"当前值对象为空，无法生成对应的编码！"));
		}
		String prefix = model.getString("prefix");
		if (StringUtils.isEmpty(prefix)) {
			prefix = "BILL";
		}
		StringBuffer numberSB = new StringBuffer(prefix);
		String format = sdf.format(new Date());
		numberSB.append("-").append(format).append("-");
		BOSObjectType bosType = model.getBOSType();
		IObjectCollection col = DynamicObjectFactory.getLocalInstance(ctx)
				.getCollection(
						bosType,
						"where number like '" + numberSB.toString()
								+ "%' order by number desc");
		int len = 0;
		IObjectValue obj = null;
		if (col != null) {
			len = col.size();
			obj = col.getObject(0);
		}
		if (obj != null) {
			// 取当前编码的最大值
			String maxNum = obj.getString("number");
			if (!StringUtils.isEmpty(maxNum)) {
				String[] numArr = maxNum.split("-");
				String numHZ = numArr[numArr.length - 1];
				len = Integer.valueOf(numHZ);
			}
		}
		len++;
		String temp = "00000000" + len;
		numberSB.append(temp.substring(temp.length() - ws));
		return numberSB.toString();
	}

	@Override
	protected String _getTxtContents(Context ctx, String filePath)
			throws BOSException, EASBizException {
		System.out.println("正在获取文本，服务器文本路径：" + filePath);
		if (StringUtils.isEmpty(filePath)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"获取文本失败，目录为空"));
		}
		StringBuffer sb = new StringBuffer();
		BufferedReader br = null;
		InputStreamReader isr = null;
		try {
			isr = new InputStreamReader(new FileInputStream(filePath), "UTF-8");
			br = new BufferedReader(isr);
			String line = null;
			while ((line = br.readLine()) != null) {
				System.out.println("逐条获取文本内容：" + line);
				sb.append(line);
			}
		} catch (FileNotFoundException e) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"未找到对应的文件，目录：" + filePath));
		} catch (IOException e) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"读写内容异常，目录：" + filePath));
		} finally {
			if (isr != null) {
				try {
					isr.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (br != null) {
				try {
					br.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		System.out.println("已获取文本内容：" + sb.toString());
		return sb.toString();
	}

	@Override
	protected void _downloadTxt(Context ctx, File file, String filepath)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		// try {
		// Runtime.getRuntime().exec("cmd /c start \"\" \""+filepath.replaceAll(
		// "\\\\", "\\\\\\\\")+"\"");
		// } catch (IOException e) {
		// // TODO Auto-generated catch block
		// throw new EASBizException(new NumericExceptionSubItem("",
		// "打开文件失败，目录：" + filepath));
		// }
		System.out.println("正在下载文本，服务器文本路径：" + filepath);
		OutputStreamWriter osw = null;
		BufferedWriter bw = null;
		FileOutputStream fileOutputStream = null;
		try {
			fileOutputStream = new FileOutputStream(file);
			osw = new OutputStreamWriter(fileOutputStream);
			bw = new BufferedWriter(osw);
			bw.append(_getTxtContents(ctx, filepath));
			bw.flush();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (fileOutputStream != null) {
				try {
					fileOutputStream.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (osw != null) {
				try {
					osw.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (bw != null) {
				try {
					bw.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}

	private void formatDetailsMsg(StringBuffer sb, String pk, String msg) {
		sb.append(pk).append(":").append(msg).append("\n");
	}

	@Override
	protected JSONObject _batchCall(Context ctx, String className, ArrayList logIds)
			throws BOSException {
		JSONObject jsonObj = new JSONObject();
		if (StringUtils.isEmpty(className)) {
			jsonObj.put("title", "执行失败");
			jsonObj.put("detail", "未指定对应的功能类名");
			return jsonObj;
		}
		if (logIds == null || logIds.size() == 0) {
			jsonObj.put("title", "执行失败");
			jsonObj.put("detail", "选择日志ID为空，无需执行");
			return jsonObj;
		}
		CommonLogInfo logInfo = null;
		EntityViewInfo entity = new EntityViewInfo();
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("status"));
		sic.add(new SelectorItemInfo("eleasingCode"));
		sic.add(new SelectorItemInfo("requestMsg"));
		sic.add(new SelectorItemInfo("description"));

		entity.setSelector(sic);
		FilterInfo filter = new FilterInfo();
		Set<String> set = new HashSet<String>();
		set.addAll(logIds);
		filter.getFilterItems().add(
				new FilterItemInfo("id", set, CompareType.INCLUDE));
		entity.setFilter(filter);
		String pk = null, requestMsg = null, methodName = null;
		StringBuffer sbTitle = new StringBuffer();
		StringBuffer sbDetail = new StringBuffer();
		CommonLogCollection logCollection = CommonLogFactory.getLocalInstance(
				ctx).getCommonLogCollection(entity);
		int successTotal = 0, errorTotal = 0;
//		ICapitalBizPostFacade localInstance = CapitalBizPostFacadeFactory
//				.getLocalInstance(ctx);
		
		for (int i = 0; i < logCollection.size(); i++) {
			logInfo = logCollection.get(i);
			pk = StringUtils.isEmpty(logInfo.getEleasingCode()) ? logInfo
					.getNumber() : logInfo.getEleasingCode();
			if (StatusEnum.SUCCESS.equals(logInfo.getStatus())) {
				formatDetailsMsg(sbDetail, pk, "成功数据不支持回调");
				errorTotal++;
				continue;
			}
			requestMsg = logInfo.getRequestMsg();
			if (StringUtils.isEmpty(requestMsg)) {
				formatDetailsMsg(sbDetail, pk, "请求报文数据为空");
				errorTotal++;
				continue;
			}
			String[] requestMsgArr = requestMsg.split("__");
			if (requestMsgArr.length == 2) {
				// 文件存储的requestMsg
				String filePath = requestMsgArr[1];
				try {
					requestMsg = CommonUtilFacadeFactory.getLocalInstance(ctx)
							.getTxtContents(filePath);
				} catch (EASBizException e) {
					formatDetailsMsg(sbDetail, pk, "报文文件解析失败，原因：" + e.getMessage());
					errorTotal++;
					continue;
				}
				if (requestMsg == null) {
					formatDetailsMsg(sbDetail, pk, "报文文件解析为空，目录：" + filePath);
					errorTotal++;
					continue;
				}
			}
			methodName = logInfo.getDescription();
			if (StringUtils.isEmpty(methodName)) {
				formatDetailsMsg(sbDetail, pk, "描述中的方法不存在");
				errorTotal++;
				continue;
			}
			try {
				IBizCtrl localInstance = (IBizCtrl)Class.forName(className).getConstructor(new Class[] {
		                com.kingdee.bos.Context.class
		            }).newInstance(new Object[] {
		                ctx
		            });
				Class class1 = localInstance.getClass();
				Method method = class1
				.getMethod(methodName, String.class, String.class);
				method.invoke(localInstance, logInfo.getEleasingCode(),
						requestMsg);
			} catch (IllegalArgumentException e) {
				formatDetailsMsg(sbDetail, pk, "IllegalArgumentException："
						+ e.getMessage());
				errorTotal++;
				continue;
			} catch (IllegalAccessException e) {
				formatDetailsMsg(sbDetail, pk, "IllegalAccessException："
						+ e.getMessage());
				errorTotal++;
				continue;
			} catch (InvocationTargetException e) {
				formatDetailsMsg(sbDetail, pk, "InvocationTargetException："
						+ e.getTargetException().getMessage());
				errorTotal++;
				continue;
			} catch (SecurityException e) {
				formatDetailsMsg(sbDetail, pk, "SecurityException："
						+ e.getMessage());
				errorTotal++;
				continue;
			} catch (NoSuchMethodException e) {
				formatDetailsMsg(sbDetail, pk, "NoSuchMethodException："
						+ e.getMessage());
				errorTotal++;
				continue;
			} catch (InstantiationException e) {
				formatDetailsMsg(sbDetail, pk, "InstantiationException："
						+ e.getMessage());
				errorTotal++;
				continue;
			} catch (ClassNotFoundException e) {
				formatDetailsMsg(sbDetail, pk, "ClassNotFoundException："
						+ e.getMessage());
				errorTotal++;
				continue;
			}
			formatDetailsMsg(sbDetail, pk, "推送结束");
			successTotal++;
		}
		sbTitle.append("推送结束，成功").append(successTotal).append("条，失败").append(errorTotal).append("条，请查看详情，实际推送情况请刷新页面查看");
		jsonObj.put("title", sbTitle.toString());
		jsonObj.put("detail", sbDetail.toString());
		return jsonObj;
	}

}