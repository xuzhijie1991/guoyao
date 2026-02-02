package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizTypeFactory
{
    private BizTypeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IBizType getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizType)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("C2244885") ,com.kingdee.eas.custom.basedata.IBizType.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IBizType getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizType)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("C2244885") ,com.kingdee.eas.custom.basedata.IBizType.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IBizType getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizType)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("C2244885"));
    }
    public static com.kingdee.eas.custom.basedata.IBizType getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizType)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("C2244885"));
    }
}