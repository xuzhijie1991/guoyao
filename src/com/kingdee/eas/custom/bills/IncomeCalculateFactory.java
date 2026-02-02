package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeCalculateFactory
{
    private IncomeCalculateFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeCalculate getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeCalculate)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("19A9A136") ,com.kingdee.eas.custom.bills.IIncomeCalculate.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeCalculate getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeCalculate)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("19A9A136") ,com.kingdee.eas.custom.bills.IIncomeCalculate.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeCalculate getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeCalculate)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("19A9A136"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeCalculate getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeCalculate)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("19A9A136"));
    }
}