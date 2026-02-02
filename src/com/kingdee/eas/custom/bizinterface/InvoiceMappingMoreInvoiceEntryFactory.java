package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InvoiceMappingMoreInvoiceEntryFactory
{
    private InvoiceMappingMoreInvoiceEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("DB272838") ,com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry.class);
    }
    
    public static com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("DB272838") ,com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("DB272838"));
    }
    public static com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("DB272838"));
    }
}