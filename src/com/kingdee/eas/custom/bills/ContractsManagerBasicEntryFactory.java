package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractsManagerBasicEntryFactory
{
    private ContractsManagerBasicEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerBasicEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerBasicEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("1AB365B7") ,com.kingdee.eas.custom.bills.IContractsManagerBasicEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractsManagerBasicEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerBasicEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("1AB365B7") ,com.kingdee.eas.custom.bills.IContractsManagerBasicEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerBasicEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerBasicEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("1AB365B7"));
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerBasicEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerBasicEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("1AB365B7"));
    }
}