package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeDistributionEntryFactory
{
    private IncomeDistributionEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeDistributionEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeDistributionEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("24520A1E") ,com.kingdee.eas.custom.bills.IIncomeDistributionEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeDistributionEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeDistributionEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("24520A1E") ,com.kingdee.eas.custom.bills.IIncomeDistributionEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeDistributionEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeDistributionEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("24520A1E"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeDistributionEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeDistributionEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("24520A1E"));
    }
}