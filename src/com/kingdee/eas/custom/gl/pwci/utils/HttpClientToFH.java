package com.kingdee.eas.custom.gl.pwci.utils;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.httpclient.DefaultHttpMethodRetryHandler;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpException;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.apache.http.HttpEntity;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;

import com.kingdee.bos.event.util.XmlUtils;
import com.kingdee.bos.json.JSONObject;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.util.StringUtils;

public class HttpClientToFH {
	
	private static final Logger logger = CoreUIObject.getLogger(HttpClientToFH.class);
	
	public static String doPost(String url, JSONObject json, Map<String, String> headMap){
		System.out.println("→→Post请求调用外部接口--开始");
		System.out.println("url：" + url);
		System.out.println("JSON：" + json.toString());
		
        HttpClient httpClient = new HttpClient();
        PostMethod postMethod = new PostMethod(url);
        //请求头
        postMethod.addRequestHeader("accept", "*/*");
        postMethod.addRequestHeader("connection", "Keep-Alive");
        //设置json格式传送
        postMethod.addRequestHeader("Content-Type", "application/json;charset=UTF-8");
        //必须设置下面这个Header
        postMethod.addRequestHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/58.0.3029.81 Safari/537.36");

        postMethod.addRequestHeader("language", "zh-cn");
        if (headMap != null) {
        	System.out.println("→→Post请求调用外部接口--头部MAP：" + com.alibaba.fastjson.JSONObject.toJSONString(headMap));
        	Map<String, String> map = new HashMap<String, String>();
        	for(Map.Entry<String, String> entry : headMap.entrySet()){
        	    postMethod.addRequestHeader(entry.getKey(), entry.getValue());
        	}
        }
        //添加请求参数
        postMethod.setRequestBody(json.toString());
        //响应结果
        String res = "";
        try {
            int code = httpClient.executeMethod(postMethod);
            if (code == 200 || code == 302){
                res = postMethod.getResponseBodyAsString();
                System.out.println("→→Post请求调用外部接口--结束：响应结果："+res);
            }
        } catch (IOException e) {
            e.printStackTrace();
            res = e.toString();
        }
        return res;
    }
	
	public static String doPost2(String url, JSONObject bodyEntity, Map<String, String> headMap){
		System.out.println("doPost2开始-------->");
		System.out.println("url：" + url);
		System.out.println("bodyEntity：" + bodyEntity.toString());
		String resultString = "";
		CloseableHttpClient client = HttpClients.createDefault();
		HttpPost httpPost = new HttpPost(url);
		
		httpPost.setHeader("accept", "*/*");
		httpPost.setHeader("connection", "Keep-Alive");
        //设置json格式传送
		httpPost.setHeader("Content-Type", "application/json;charset=UTF-8");
        //必须设置下面这个Header
		httpPost.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/58.0.3029.81 Safari/537.36");

		httpPost.setHeader("language", "zh-cn");
		
		
		if (headMap != null) {
			System.out.println("→→Post请求调用外部接口--头部MAP：" + com.alibaba.fastjson.JSONObject.toJSONString(headMap));
        	Map<String, String> map = new HashMap<String, String>();
        	for(Map.Entry<String, String> entry : headMap.entrySet()){
        		httpPost.setHeader(entry.getKey(), entry.getValue());
        	}
        }
		try {
			httpPost.setEntity(new StringEntity(bodyEntity.toString(), "utf-8"));
			CloseableHttpResponse execute = client.execute(httpPost);
			if (execute.getStatusLine().getStatusCode() == 200) {
				HttpEntity he = execute.getEntity();
				String  respContent = EntityUtils.toString(he,"UTF-8");
				System.out.println("doPost2结束-------------->" + respContent);
				return respContent;
			}
			
		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			resultString = e.toString();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			resultString = e.toString();
		} finally {
			try {
				if (client != null) {
					client.close();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return resultString;
	}
	
	public static String doGet(String url, Map<String, String> param, String charset){
		logger.info("→→Get请求调用外部接口--开始");
		// 创建Httpclient对象
		CloseableHttpClient httpclient = HttpClients.createDefault();

		String resultString = "";
		CloseableHttpResponse response = null;
		try {
			// 创建uri
			URIBuilder builder = new URIBuilder(url);
			if (param != null) {
				for (String key : param.keySet()) {
					builder.addParameter(key, param.get(key));
				}
			}
			URI uri = builder.build();
			// 创建http GET请求
			HttpGet httpGet = new HttpGet(uri);

			// 执行请求
			response = httpclient.execute(httpGet);
			// 判断返回状态是否为200
			if (response.getStatusLine().getStatusCode() == 200) {
				resultString = EntityUtils.toString(response.getEntity(), charset);
				logger.info("→→Get请求调用外部接口--结束");
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultString = e.toString();
		} finally {
			try {
				if (response != null) {
					response.close();
				}
				httpclient.close();
			} catch (IOException e) {
				e.printStackTrace();
				resultString = e.toString();
			}
		}
		return resultString;
    }
}
