package com.kingdee.eas.custom.gl.skhx;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SKHXFacadeFactory
{
    private SKHXFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.skhx.ISKHXFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.skhx.ISKHXFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("9E608F57") ,com.kingdee.eas.custom.gl.skhx.ISKHXFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.skhx.ISKHXFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.skhx.ISKHXFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("9E608F57") ,com.kingdee.eas.custom.gl.skhx.ISKHXFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.skhx.ISKHXFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.skhx.ISKHXFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("9E608F57"));
    }
    public static com.kingdee.eas.custom.gl.skhx.ISKHXFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.skhx.ISKHXFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("9E608F57"));
    }
}