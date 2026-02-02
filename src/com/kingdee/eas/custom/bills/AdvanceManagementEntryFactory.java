package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AdvanceManagementEntryFactory
{
    private AdvanceManagementEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IAdvanceManagementEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IAdvanceManagementEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("90D9D174") ,com.kingdee.eas.custom.bills.IAdvanceManagementEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IAdvanceManagementEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IAdvanceManagementEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("90D9D174") ,com.kingdee.eas.custom.bills.IAdvanceManagementEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IAdvanceManagementEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IAdvanceManagementEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("90D9D174"));
    }
    public static com.kingdee.eas.custom.bills.IAdvanceManagementEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IAdvanceManagementEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("90D9D174"));
    }
}