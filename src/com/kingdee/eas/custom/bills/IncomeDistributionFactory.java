package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeDistributionFactory
{
    private IncomeDistributionFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeDistribution getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeDistribution)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("C3D91EB4") ,com.kingdee.eas.custom.bills.IIncomeDistribution.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeDistribution getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeDistribution)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("C3D91EB4") ,com.kingdee.eas.custom.bills.IIncomeDistribution.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeDistribution getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeDistribution)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("C3D91EB4"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeDistribution getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeDistribution)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("C3D91EB4"));
    }
}