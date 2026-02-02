package com.kingdee.eas.custom;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DisCheckFacadeFactory
{
    private DisCheckFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.IDisCheckFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.IDisCheckFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("C5E7B7D9") ,com.kingdee.eas.custom.IDisCheckFacade.class);
    }
    
    public static com.kingdee.eas.custom.IDisCheckFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.IDisCheckFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("C5E7B7D9") ,com.kingdee.eas.custom.IDisCheckFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.IDisCheckFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.IDisCheckFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("C5E7B7D9"));
    }
    public static com.kingdee.eas.custom.IDisCheckFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.IDisCheckFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("C5E7B7D9"));
    }
}