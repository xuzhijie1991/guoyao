package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PutPaymentEntryFactory
{
    private PutPaymentEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPutPaymentEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPutPaymentEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("35D97434") ,com.kingdee.eas.custom.bills.IPutPaymentEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPutPaymentEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPutPaymentEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("35D97434") ,com.kingdee.eas.custom.bills.IPutPaymentEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPutPaymentEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPutPaymentEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("35D97434"));
    }
    public static com.kingdee.eas.custom.bills.IPutPaymentEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPutPaymentEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("35D97434"));
    }
}