package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeCalculateEntryFactory
{
    private IncomeCalculateEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeCalculateEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeCalculateEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("A458C8DC") ,com.kingdee.eas.custom.bills.IIncomeCalculateEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeCalculateEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeCalculateEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("A458C8DC") ,com.kingdee.eas.custom.bills.IIncomeCalculateEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeCalculateEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeCalculateEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("A458C8DC"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeCalculateEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeCalculateEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("A458C8DC"));
    }
}