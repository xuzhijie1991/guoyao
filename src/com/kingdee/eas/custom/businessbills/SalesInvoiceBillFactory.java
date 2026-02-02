package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SalesInvoiceBillFactory
{
    private SalesInvoiceBillFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ISalesInvoiceBill getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ISalesInvoiceBill)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("DDEBF18F") ,com.kingdee.eas.custom.businessbills.ISalesInvoiceBill.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ISalesInvoiceBill getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ISalesInvoiceBill)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("DDEBF18F") ,com.kingdee.eas.custom.businessbills.ISalesInvoiceBill.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ISalesInvoiceBill getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ISalesInvoiceBill)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("DDEBF18F"));
    }
    public static com.kingdee.eas.custom.businessbills.ISalesInvoiceBill getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ISalesInvoiceBill)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("DDEBF18F"));
    }
}