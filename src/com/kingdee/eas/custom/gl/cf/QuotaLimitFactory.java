package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class QuotaLimitFactory
{
    private QuotaLimitFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IQuotaLimit getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IQuotaLimit)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("DC4BCE4A") ,com.kingdee.eas.custom.gl.cf.IQuotaLimit.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IQuotaLimit getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IQuotaLimit)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("DC4BCE4A") ,com.kingdee.eas.custom.gl.cf.IQuotaLimit.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IQuotaLimit getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IQuotaLimit)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("DC4BCE4A"));
    }
    public static com.kingdee.eas.custom.gl.cf.IQuotaLimit getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IQuotaLimit)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("DC4BCE4A"));
    }
}