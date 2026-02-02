package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TenantBizTypeFactory
{
    private TenantBizTypeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.ITenantBizType getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ITenantBizType)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("A603327B") ,com.kingdee.eas.custom.basedata.ITenantBizType.class);
    }
    
    public static com.kingdee.eas.custom.basedata.ITenantBizType getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ITenantBizType)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("A603327B") ,com.kingdee.eas.custom.basedata.ITenantBizType.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.ITenantBizType getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ITenantBizType)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("A603327B"));
    }
    public static com.kingdee.eas.custom.basedata.ITenantBizType getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ITenantBizType)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("A603327B"));
    }
}