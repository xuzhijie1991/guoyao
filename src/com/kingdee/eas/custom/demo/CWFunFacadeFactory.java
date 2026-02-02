package com.kingdee.eas.custom.demo;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CWFunFacadeFactory
{
    private CWFunFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.demo.ICWFunFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.demo.ICWFunFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("39794285") ,com.kingdee.eas.custom.demo.ICWFunFacade.class);
    }
    
    public static com.kingdee.eas.custom.demo.ICWFunFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.demo.ICWFunFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("39794285") ,com.kingdee.eas.custom.demo.ICWFunFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.demo.ICWFunFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.demo.ICWFunFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("39794285"));
    }
    public static com.kingdee.eas.custom.demo.ICWFunFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.demo.ICWFunFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("39794285"));
    }
}