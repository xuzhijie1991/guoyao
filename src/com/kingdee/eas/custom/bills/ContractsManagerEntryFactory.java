package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractsManagerEntryFactory
{
    private ContractsManagerEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("63015BBF") ,com.kingdee.eas.custom.bills.IContractsManagerEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractsManagerEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("63015BBF") ,com.kingdee.eas.custom.bills.IContractsManagerEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("63015BBF"));
    }
    public static com.kingdee.eas.custom.bills.IContractsManagerEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManagerEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("63015BBF"));
    }
}