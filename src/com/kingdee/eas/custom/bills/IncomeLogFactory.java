package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeLogFactory
{
    private IncomeLogFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("342CDD14") ,com.kingdee.eas.custom.bills.IIncomeLog.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("342CDD14") ,com.kingdee.eas.custom.bills.IIncomeLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("342CDD14"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("342CDD14"));
    }
}