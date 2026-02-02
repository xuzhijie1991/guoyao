package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractsManagerCashEntryFactory
{
    private ContractsManagerCashEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerCashEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerCashEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("4FC789CC") ,com.kingdee.eas.custom.bills.IContractsManagerCashEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractsManagerCashEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerCashEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("4FC789CC") ,com.kingdee.eas.custom.bills.IContractsManagerCashEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerCashEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerCashEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("4FC789CC"));
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerCashEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerCashEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("4FC789CC"));
    }
}