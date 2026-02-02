package org.apache.axis.providers.java;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.wsdl.OperationType;
import javax.xml.namespace.QName;
import javax.xml.rpc.holders.Holder;

import org.apache.axis.AxisFault;
import org.apache.axis.Constants;
import org.apache.axis.MessageContext;
import org.apache.axis.components.logger.LogFactory;
import org.apache.axis.constants.Style;
import org.apache.axis.description.OperationDesc;
import org.apache.axis.description.ParameterDesc;
import org.apache.axis.description.ServiceDesc;
import org.apache.axis.handlers.soap.SOAPService;
import org.apache.axis.message.RPCElement;
import org.apache.axis.message.RPCHeaderParam;
import org.apache.axis.message.RPCParam;
import org.apache.axis.message.SOAPBodyElement;
import org.apache.axis.message.SOAPEnvelope;
import org.apache.axis.providers.java.util.PropertiesUtil;
import org.apache.axis.soap.SOAPConstants;
import org.apache.axis.transport.http.HTTPConstants;
import org.apache.axis.utils.JavaUtils;
import org.apache.axis.utils.Messages;
import org.apache.commons.logging.Log;
import org.xml.sax.SAXException;

import com.kingdee.eas.fm.be.jcraft.jsch.Logger;

/**
 * RPC远程-请求拦截处理
 * @author kingdee
 * @date 2019.10.24
 * @description 拦截请求处理一些访问相关的内容
 */
public class RPCProvider extends JavaProvider {

	/**
	 * 序列化标记
	 */
	private static final long serialVersionUID = -3963668362431553569L;
	//日志对象
	protected static Log log = LogFactory.getLog(RPCProvider.class.getName());
	/**
	 * 处理
	 */
	public void processMessage(MessageContext msgContext, SOAPEnvelope reqEnv, SOAPEnvelope resEnv, Object obj) throws Exception {
		if (log.isDebugEnabled()) {
			log.debug("Enter: RPCProvider.processMessage()");
		}
		//SOAP服务
		SOAPService service = msgContext.getService();
		ServiceDesc serviceDesc = service.getServiceDescription();
		//RPC元素
		RPCElement body = getBody(reqEnv, msgContext);
		/*接口内容日志记录*/
		Vector args = null;
		try {
			args = body.getParams();
		} catch (SAXException e) {
			if (e.getException() != null)
				throw e.getException();
			throw e;
		}
		int numArgs = args.size();
		OperationDesc operation = getOperationDesc(msgContext, body);
		Object[] argValues = new Object[operation.getNumParams()];
		ArrayList outs = new ArrayList();
		for (int i = 0; i < numArgs; ++i) {
			RPCParam rpcParam = (RPCParam)args.get(i);
			Object value = rpcParam.getObjectValue();
			ParameterDesc paramDesc = rpcParam.getParamDesc();
			if ((paramDesc != null) && (paramDesc.getJavaType() != null)){
				Class sigType = paramDesc.getJavaType();
				value = JavaUtils.convert(value, sigType);
				rpcParam.setObjectValue(value);
				if (paramDesc.getMode() == 3) {
					outs.add(rpcParam);
				}
			}
			if ((paramDesc == null) || (paramDesc.getOrder() == -1))
				argValues[i] = value;
			else {
				argValues[paramDesc.getOrder()] = value;
			}
			if (log.isDebugEnabled()) {
				log.debug("  " + Messages.getMessage("value00", new StringBuffer().append("").append(argValues[i]).toString()));
			}
		}
		String allowedMethods = (String)service.getOption("allowedMethods");
		checkMethodName(msgContext, allowedMethods, operation.getName());
		int count = numArgs;
		for (int i = 0; i < argValues.length; ++i){
			ParameterDesc param = operation.getParameter(i);
			if (param.getMode() == 1) {
				continue;
			}
			Class holderClass = param.getJavaType();
			if ((holderClass != null) && (Holder.class.isAssignableFrom(holderClass))){
				int index = count;
				if (param.getOrder() != -1)
					index = param.getOrder();
				else {
					++count;
				}
				if (argValues[index] != null) {
					continue;
				}
				argValues[index] = holderClass.newInstance();
				RPCParam p = new RPCParam(param.getQName(), argValues[index]);
				p.setParamDesc(param);
				outs.add(p);
			} else {
				throw new AxisFault(Messages.getMessage("badOutParameter00", "" + param.getQName(), operation.getName()));
			}
		}
		Object objRes = null;
		try {
			/*--------------------weishengli-----------------------*/
			HttpServletRequest request = (HttpServletRequest) msgContext.getCurrentContext().getProperty(HTTPConstants.MC_HTTP_SERVLETREQUEST);
			String ip = request.getRemoteAddr();//请求方IP
			String interfaceName = msgContext.getTargetService(); //接口名称
			String interfaceFacade = body.getLocalName(); //接口方法
			System.out.println(ip+"  请求    "+interfaceName+"  接口的   "+interfaceFacade+"   方法");
			System.out.println(msgContext.getCurrentContext().getMessage());
			/*
			 * Eleasing访问接口
			 */
			if("EASLogin".equals(interfaceName)){
				argValues[0]=argValues[0].toString().replace("<name>", "<ip>"+ip+"</ip><name>");
				if(!argValues[0].toString().contains("<projManager>")&&!argValues[0].toString().contains("<costCenter>")){
					//读取IP白名单配置文件
					Map<String, String> readProperties = PropertiesUtil.readProperties("D:/InterfaceWhiteIPName/", "WhiteIP.properties");
					//获取到的IP
					String IPString = readProperties.values().toString();
					if(!IPString.contains(ip)){
						//不在IP白名单中则抛出异常
						log.error("当前IP为："+ip+",无权访问");
//						throw new AxisFault(Messages.getMessage("toAxisFault00", "You do not have permission to access this interface！"), new Exception("No right to visit, please check you ip first!"));
					}
				}
			}
			/*--------------------weishengli-----------------------*/
			objRes = invokeMethod(msgContext, operation.getMethod(), obj, argValues);
		}
		catch (IllegalArgumentException e)
		{
			String methodSig = operation.getMethod().toString();
			String argClasses = "";
			for (int i = 0; i < argValues.length; ++i) {
				if (argValues[i] == null)
					argClasses = argClasses + "null";
				else {
					argClasses = argClasses + argValues[i].getClass().getName();
				}
				if (i + 1 < argValues.length) {
					argClasses = argClasses + ",";
				}
			}
			log.info(Messages.getMessage("dispatchIAE00", new String[] { methodSig, argClasses }), e);

			throw new AxisFault(Messages.getMessage("A ", new String[] { methodSig, argClasses }), e);
		}

		if (OperationType.ONE_WAY.equals(operation.getMep())) {
			return;
		}
		RPCElement resBody = createResponseBody(body, msgContext, operation, serviceDesc, objRes, resEnv, outs);
		resEnv.addBodyElement(resBody);
	}

	protected RPCElement getBody(SOAPEnvelope reqEnv, MessageContext msgContext) throws Exception {
		SOAPService service = msgContext.getService();
		ServiceDesc serviceDesc = service.getServiceDescription();
		OperationDesc operation = msgContext.getOperation();
		Vector bodies = reqEnv.getBodyElements();
		if (log.isDebugEnabled()) {
			log.debug(Messages.getMessage("bodyElems00", "" + bodies.size()));
			if (bodies.size() > 0) {
				log.debug(Messages.getMessage("bodyIs00", "" + bodies.get(0)));
			}
		}
		RPCElement body = null;
		for (int bNum = 0; (body == null) && (bNum < bodies.size()); ++bNum)
		{
			if (!(bodies.get(bNum) instanceof RPCElement)) {
				SOAPBodyElement bodyEl = (SOAPBodyElement)bodies.get(bNum);

				if ((bodyEl.isRoot()) && (operation != null) && (bodyEl.getID() == null)) {
					ParameterDesc param = operation.getParameter(bNum);

					if (param != null) {
						Object val = bodyEl.getValueAsType(param.getTypeQName());
						body = new RPCElement("", operation.getName(), new Object[] { val });
					}
				}
			}
			else
			{
				body = (RPCElement)bodies.get(bNum);
			}
		}

		if (body == null)
		{
			if (!(serviceDesc.getStyle().equals(Style.DOCUMENT))) {
				throw new Exception(Messages.getMessage("noBody00"));
			}

			ArrayList ops = serviceDesc.getOperations();
			for (Iterator iterator = ops.iterator(); iterator.hasNext(); ) {
				OperationDesc desc = (OperationDesc)iterator.next();
				if (desc.getNumInParams() == 0)
				{
					msgContext.setOperation(desc);

					body = new RPCElement(desc.getName());

					break;
				}

			}

			if (body == null) {
				throw new Exception(Messages.getMessage("noBody00"));
			}
		}
		return body;
	}

	protected OperationDesc getOperationDesc(MessageContext msgContext, RPCElement body) throws SAXException, AxisFault {
		SOAPService service = msgContext.getService();
		ServiceDesc serviceDesc = service.getServiceDescription();
		String methodName = body.getMethodName();

		OperationDesc operation = msgContext.getOperation();
		if (operation == null) {
			QName qname = new QName(body.getNamespaceURI(), body.getName());

			operation = serviceDesc.getOperationByElementQName(qname);

			if (operation == null) {
				SOAPConstants soapConstants = (msgContext == null) ? SOAPConstants.SOAP11_CONSTANTS : msgContext.getSOAPConstants();

				if (soapConstants == SOAPConstants.SOAP12_CONSTANTS) {
					AxisFault fault = new AxisFault(Constants.FAULT_SOAP12_SENDER, Messages.getMessage("noSuchOperation", methodName), null, null);

					fault.addFaultSubCode(Constants.FAULT_SUBCODE_PROC_NOT_PRESENT);
					throw new SAXException(fault);
				}
				throw new AxisFault("Client", Messages.getMessage("noSuchOperation", methodName), null, null);
			}

			msgContext.setOperation(operation);
		}

		return operation;
	}

	protected RPCElement createResponseBody(RPCElement body, MessageContext msgContext, OperationDesc operation, ServiceDesc serviceDesc, Object objRes, SOAPEnvelope resEnv, ArrayList outs) throws Exception
	{
		String methodName = body.getMethodName();

		RPCElement resBody = new RPCElement(methodName + "Response");
		resBody.setPrefix(body.getPrefix());
		resBody.setNamespaceURI(body.getNamespaceURI());
		resBody.setEncodingStyle(msgContext.getEncodingStyle());
		Iterator i;
		try {
			if (operation.getMethod().getReturnType() != Void.TYPE) {
				QName returnQName = operation.getReturnQName();
				if (returnQName == null) {
					String nsp = body.getNamespaceURI();
					if ((nsp == null) || (nsp.length() == 0)) {
						nsp = serviceDesc.getDefaultNamespace();
					}
					returnQName = new QName((msgContext.isEncoded()) ? "" : nsp, methodName + "Return");
				}

				RPCParam param = new RPCParam(returnQName, objRes);
				param.setParamDesc(operation.getReturnParamDesc());

				if (!(operation.isReturnHeader()))
				{
					if ((msgContext.getSOAPConstants() == SOAPConstants.SOAP12_CONSTANTS) && (serviceDesc.getStyle().equals(Style.RPC)))
					{
						RPCParam resultParam = new RPCParam(Constants.QNAME_RPC_RESULT, returnQName);
						resultParam.setXSITypeGeneration(Boolean.FALSE);
						resBody.addParam(resultParam);
					}
					resBody.addParam(param);
				} else {
					resEnv.addHeader(new RPCHeaderParam(param));
				}

			}

			if (!(outs.isEmpty()))
				for (i = outs.iterator(); i.hasNext(); )
				{
					RPCParam param = (RPCParam)i.next();
					Holder holder = (Holder)param.getObjectValue();
					Object value = JavaUtils.getHolderValue(holder);
					ParameterDesc paramDesc = param.getParamDesc();

					param.setObjectValue(value);
					if ((paramDesc != null) && (paramDesc.isOutHeader()))
						resEnv.addHeader(new RPCHeaderParam(param));
					else
						resBody.addParam(param);
				}
		}
		catch (Exception e)
		{
			throw e;
		}
		return resBody;
	}

	protected Object invokeMethod(MessageContext msgContext, Method method, Object obj, Object[] argValues) throws Exception {
		return method.invoke(obj, argValues);
	}

	protected void checkMethodName(MessageContext msgContext, String allowedMethods, String methodName) throws Exception{
	}

}
