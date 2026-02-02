package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PreVerifyFactory
{
    private PreVerifyFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPreVerify getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerify)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("20498135") ,com.kingdee.eas.custom.bills.IPreVerify.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPreVerify getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerify)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("20498135") ,com.kingdee.eas.custom.bills.IPreVerify.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPreVerify getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerify)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("20498135"));
    }
    public static com.kingdee.eas.custom.bills.IPreVerify getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerify)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("20498135"));
    }
}