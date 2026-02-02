package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TenBizTypeFactory
{
    private TenBizTypeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.ITenBizType getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ITenBizType)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("A6E69B78") ,com.kingdee.eas.custom.basedata.ITenBizType.class);
    }
    
    public static com.kingdee.eas.custom.basedata.ITenBizType getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ITenBizType)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("A6E69B78") ,com.kingdee.eas.custom.basedata.ITenBizType.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.ITenBizType getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ITenBizType)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("A6E69B78"));
    }
    public static com.kingdee.eas.custom.basedata.ITenBizType getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ITenBizType)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("A6E69B78"));
    }
}