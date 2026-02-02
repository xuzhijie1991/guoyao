package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RebateShareFactory
{
    private RebateShareFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IRebateShare getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRebateShare)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B1F55FF5") ,com.kingdee.eas.custom.bills.IRebateShare.class);
    }
    
    public static com.kingdee.eas.custom.bills.IRebateShare getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRebateShare)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B1F55FF5") ,com.kingdee.eas.custom.bills.IRebateShare.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IRebateShare getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRebateShare)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B1F55FF5"));
    }
    public static com.kingdee.eas.custom.bills.IRebateShare getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRebateShare)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B1F55FF5"));
    }
}