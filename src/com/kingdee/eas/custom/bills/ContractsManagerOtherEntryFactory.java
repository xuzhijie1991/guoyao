package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractsManagerOtherEntryFactory
{
    private ContractsManagerOtherEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerOtherEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerOtherEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("52D53815") ,com.kingdee.eas.custom.bills.IContractsManagerOtherEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractsManagerOtherEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerOtherEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("52D53815") ,com.kingdee.eas.custom.bills.IContractsManagerOtherEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerOtherEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerOtherEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("52D53815"));
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerOtherEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerOtherEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("52D53815"));
    }
}