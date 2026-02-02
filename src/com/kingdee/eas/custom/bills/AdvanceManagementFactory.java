package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AdvanceManagementFactory
{
    private AdvanceManagementFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IAdvanceManagement getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IAdvanceManagement)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("CF1B999E") ,com.kingdee.eas.custom.bills.IAdvanceManagement.class);
    }
    
    public static com.kingdee.eas.custom.bills.IAdvanceManagement getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IAdvanceManagement)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("CF1B999E") ,com.kingdee.eas.custom.bills.IAdvanceManagement.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IAdvanceManagement getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IAdvanceManagement)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("CF1B999E"));
    }
    public static com.kingdee.eas.custom.bills.IAdvanceManagement getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IAdvanceManagement)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("CF1B999E"));
    }
}