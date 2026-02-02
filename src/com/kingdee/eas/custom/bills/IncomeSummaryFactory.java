package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeSummaryFactory
{
    private IncomeSummaryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeSummary getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeSummary)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E6A07976") ,com.kingdee.eas.custom.bills.IIncomeSummary.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeSummary getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeSummary)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E6A07976") ,com.kingdee.eas.custom.bills.IIncomeSummary.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeSummary getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeSummary)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E6A07976"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeSummary getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeSummary)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E6A07976"));
    }
}