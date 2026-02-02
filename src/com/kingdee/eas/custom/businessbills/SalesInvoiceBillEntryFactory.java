package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SalesInvoiceBillEntryFactory
{
    private SalesInvoiceBillEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("54E7C823") ,com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("54E7C823") ,com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("54E7C823"));
    }
    public static com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ISalesInvoiceBillEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("54E7C823"));
    }
}