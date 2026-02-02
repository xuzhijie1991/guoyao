package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractsManagerRevCalEntryFactory
{
    private ContractsManagerRevCalEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("8306F894") ,com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("8306F894") ,com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("8306F894"));
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerRevCalEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("8306F894"));
    }
}