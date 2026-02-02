package com.kingdee.eas.custom.util.moe.KHK;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.framework.IDynamicObject;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.framework.IObjectBase;
import com.kingdee.eas.framework.ITreeBase;

public class KHKEASQueryTool {

	
	private static BOSObjectType oGetBosTypeByEASFactory(Context ctx,String psClassName)
	{
		//thanks to https://www.jb51.net/article/89944.htm
        Class<?> testClass;
        Object oResult=null;
		try {
			testClass = Class.forName(psClassName+"Factory");
			java.lang.reflect.Method saddMethod2 = testClass.getMethod("getLocalInstance", new Class[]{Context.class});
	        //String result=saddMethod2.invoke(null,new Object[]{ctx}).toString();
			oResult=saddMethod2.invoke(null,ctx);
			if (oResult instanceof com.kingdee.eas.framework.IObjectBase)
			{
				IObjectBase iob=(IObjectBase) oResult;
				BOSObjectType bot=iob.getType();
				return bot;
			}
		} catch (Exception e)
		{
		
		} 
		return null;
	}
	public static CoreBaseInfo queryOneBillInfo(IObjectBase pInstance,String psOqlCriteria)
	{
		String vsoqlstr=psOqlCriteria;
		IObjectCollection objectValueCollection=null;
		try {
			objectValueCollection = pInstance.getCollection(vsoqlstr);
		} catch (BOSException e) {
			String csErrMsg="error at query bill "+pInstance.getClass().getName().toString()+" with oql:"+psOqlCriteria+"\r\n"+e.getMessage();
			System.out.println(csErrMsg);
			return null;
		}
		if (objectValueCollection.size()==0)
			return null;		
		IObjectValue robj = objectValueCollection.getObject(0);
		if (robj instanceof CoreBaseInfo)
			return (CoreBaseInfo)robj;
		return null;
	}
	
	
	
	
	
}


//https://www.jianshu.com/p/b75e038e1d0d

//IObjectPK pk = new ObjectUuidPK(id);//获取id
//在ControllerBean 中使用-LocalInstance 
//receInfo = ReceiptsInvoiceFactory.getLocalInstance(ctx).getReceiptsInvoiceInfo(pk);//获取值对象