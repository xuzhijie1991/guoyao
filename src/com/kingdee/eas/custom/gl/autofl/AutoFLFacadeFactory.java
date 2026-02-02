package com.kingdee.eas.custom.gl.autofl;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AutoFLFacadeFactory
{
    private AutoFLFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.autofl.IAutoFLFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autofl.IAutoFLFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("A6A86084") ,com.kingdee.eas.custom.gl.autofl.IAutoFLFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.autofl.IAutoFLFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autofl.IAutoFLFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("A6A86084") ,com.kingdee.eas.custom.gl.autofl.IAutoFLFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.autofl.IAutoFLFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autofl.IAutoFLFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("A6A86084"));
    }
    public static com.kingdee.eas.custom.gl.autofl.IAutoFLFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autofl.IAutoFLFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("A6A86084"));
    }
}