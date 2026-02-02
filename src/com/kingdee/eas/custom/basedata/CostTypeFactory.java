package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CostTypeFactory
{
    private CostTypeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.ICostType getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostType)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("1D6BAE0F") ,com.kingdee.eas.custom.basedata.ICostType.class);
    }
    
    public static com.kingdee.eas.custom.basedata.ICostType getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostType)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("1D6BAE0F") ,com.kingdee.eas.custom.basedata.ICostType.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.ICostType getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostType)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("1D6BAE0F"));
    }
    public static com.kingdee.eas.custom.basedata.ICostType getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostType)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("1D6BAE0F"));
    }
}