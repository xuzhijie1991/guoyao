package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeSummaryEntryFactory
{
    private IncomeSummaryEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeSummaryEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeSummaryEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("851F189C") ,com.kingdee.eas.custom.bills.IIncomeSummaryEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeSummaryEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeSummaryEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("851F189C") ,com.kingdee.eas.custom.bills.IIncomeSummaryEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeSummaryEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeSummaryEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("851F189C"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeSummaryEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeSummaryEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("851F189C"));
    }
}