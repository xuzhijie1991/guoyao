package com.kingdee.eas.custom.gl.dei.tool;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DegitalElecInvoiceFacadeFactory
{
    private DegitalElecInvoiceFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F6EB9F92") ,com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F6EB9F92") ,com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F6EB9F92"));
    }
    public static com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.tool.IDegitalElecInvoiceFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F6EB9F92"));
    }
}