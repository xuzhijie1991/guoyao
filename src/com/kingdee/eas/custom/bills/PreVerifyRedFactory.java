package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PreVerifyRedFactory
{
    private PreVerifyRedFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyRed getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyRed)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("49D4371C") ,com.kingdee.eas.custom.bills.IPreVerifyRed.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPreVerifyRed getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyRed)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("49D4371C") ,com.kingdee.eas.custom.bills.IPreVerifyRed.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyRed getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyRed)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("49D4371C"));
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyRed getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyRed)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("49D4371C"));
    }
}