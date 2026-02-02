package com.kingdee.eas.custom.gl.bizupdate.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizMethodFactory
{
    private BizMethodFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B321E4F7") ,com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod.class);
    }
    
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B321E4F7") ,com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B321E4F7"));
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B321E4F7"));
    }
}