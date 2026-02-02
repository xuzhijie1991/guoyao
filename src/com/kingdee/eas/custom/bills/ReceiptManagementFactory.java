package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ReceiptManagementFactory
{
    private ReceiptManagementFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IReceiptManagement getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IReceiptManagement)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("5D0037D4") ,com.kingdee.eas.custom.bills.IReceiptManagement.class);
    }
    
    public static com.kingdee.eas.custom.bills.IReceiptManagement getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IReceiptManagement)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("5D0037D4") ,com.kingdee.eas.custom.bills.IReceiptManagement.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IReceiptManagement getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IReceiptManagement)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("5D0037D4"));
    }
    public static com.kingdee.eas.custom.bills.IReceiptManagement getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IReceiptManagement)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("5D0037D4"));
    }
}