package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CFModuleFacadeFactory
{
    private CFModuleFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.ICFModuleFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICFModuleFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F735D0B0") ,com.kingdee.eas.custom.gl.cf.ICFModuleFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.ICFModuleFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICFModuleFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F735D0B0") ,com.kingdee.eas.custom.gl.cf.ICFModuleFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.ICFModuleFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICFModuleFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F735D0B0"));
    }
    public static com.kingdee.eas.custom.gl.cf.ICFModuleFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICFModuleFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F735D0B0"));
    }
}