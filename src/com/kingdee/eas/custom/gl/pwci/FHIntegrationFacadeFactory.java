package com.kingdee.eas.custom.gl.pwci;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class FHIntegrationFacadeFactory
{
    private FHIntegrationFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("434D7A1C") ,com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("434D7A1C") ,com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("434D7A1C"));
    }
    public static com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("434D7A1C"));
    }
}