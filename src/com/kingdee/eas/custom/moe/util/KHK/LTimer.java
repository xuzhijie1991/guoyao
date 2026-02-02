package com.kingdee.eas.custom.moe.util.KHK;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class LTimer
{
	public static boolean bPrintTime=true;
	public Map <String,Integer> rec=new HashMap<String,Integer>();
	long lastTime=0;
	public String lastkey="开始";
	public void vPrint(String psPrintContent)
	{
		if (bPrintTime)
			System.out.println(psPrintContent);
	}
	public LTimer()
	{
		lastTime=System.currentTimeMillis();
		rec.clear();
		rec.put("0", 0);
	}
	public void rec(int pnPhrase)
	{
		rec(""+pnPhrase);
	}
	public void rec(String pnPhrase)
	{
		//if (bPrintTime==false)
		//	return;
		if (false)
			return;
		int pv=0;
		if (rec.containsKey(lastkey))
			pv=rec.get(lastkey);
		long nowtime=System.currentTimeMillis();
		int timeElapse=(int)(nowtime-lastTime);
		rec.put(lastkey, timeElapse+pv);
		lastkey=pnPhrase;
		lastTime=nowtime;
	}
	public String msPrintTimeUsage(int pnMilSecThreshold)
	{
		this.rec("fin");
		Map<String,Integer> toshow=new HashMap<String,Integer>();
		for (java.util.Map.Entry<String, Integer> entry:rec.entrySet())
			if (entry.getValue()>=pnMilSecThreshold)
				toshow.put(entry.getKey(), entry.getValue()/1000);
		String rs="耗时分布情况："+toshow.toString();
		System.out.println(rs);
		return rs;
	}
	
	
	//工具类
	public static List<List<String>> DivideStringIntoBatches(int pnBatchSize,List<String> pls_ids)
	{

		List<List<String>> rlss_batched=new ArrayList<List<String>>();
		int vn_batchIndex=-1,vnBatchCount=pnBatchSize,vnListLen=pls_ids.size();
		List<String> vls_eachBatch=null;
		for (int vnLoop=0;vnLoop<vnListLen;vnLoop++)
		{
			if (vnBatchCount>=pnBatchSize)
			{
				vn_batchIndex++;
				vls_eachBatch=new ArrayList<String>();
				vnBatchCount=0;
				rlss_batched.add(vls_eachBatch);
			}
			vnBatchCount++;
			vls_eachBatch.add(pls_ids.get(vnLoop));
		}
		return rlss_batched;
	}
	public static String castInListForSQL(List<String> pls_items){return castInListForSQL(pls_items,",'","'",1);}
	public static String castInListForSQL(List<String> pls_items,String psPrefix,String psPostFix,int pnSkipHead)
	{
		StringBuilder rsb_inlist=new StringBuilder();
		for (String loopstr:pls_items)
			rsb_inlist.append(psPrefix).append(loopstr).append(psPostFix);
		return rsb_inlist.toString().substring(pnSkipHead);
	}
}