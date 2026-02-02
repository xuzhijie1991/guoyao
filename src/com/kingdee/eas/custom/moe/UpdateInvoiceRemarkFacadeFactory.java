package com.kingdee.eas.custom.moe;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class UpdateInvoiceRemarkFacadeFactory
{
    private UpdateInvoiceRemarkFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F27CE03B") ,com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade.class);
    }
    
    public static com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F27CE03B") ,com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F27CE03B"));
    }
    public static com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.moe.IUpdateInvoiceRemarkFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F27CE03B"));
    }
}