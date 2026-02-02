package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InvoiceMappingFactory
{
    private InvoiceMappingFactory()
    {
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceMapping getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceMapping)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F0AB5EDE") ,com.kingdee.eas.custom.bizinterface.IInvoiceMapping.class);
    }
    
    public static com.kingdee.eas.custom.bizinterface.IInvoiceMapping getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceMapping)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F0AB5EDE") ,com.kingdee.eas.custom.bizinterface.IInvoiceMapping.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceMapping getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceMapping)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F0AB5EDE"));
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceMapping getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceMapping)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F0AB5EDE"));
    }
}