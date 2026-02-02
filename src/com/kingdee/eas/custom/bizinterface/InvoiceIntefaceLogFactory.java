package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InvoiceIntefaceLogFactory
{
    private InvoiceIntefaceLogFactory()
    {
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("15A686A1") ,com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog.class);
    }
    
    public static com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("15A686A1") ,com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("15A686A1"));
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("15A686A1"));
    }
}