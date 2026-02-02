package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ReceiptManagementEntryFactory
{
    private ReceiptManagementEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IReceiptManagementEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IReceiptManagementEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0B4DA4FE") ,com.kingdee.eas.custom.bills.IReceiptManagementEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IReceiptManagementEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IReceiptManagementEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0B4DA4FE") ,com.kingdee.eas.custom.bills.IReceiptManagementEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IReceiptManagementEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IReceiptManagementEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0B4DA4FE"));
    }
    public static com.kingdee.eas.custom.bills.IReceiptManagementEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IReceiptManagementEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0B4DA4FE"));
    }
}