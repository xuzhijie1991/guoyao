package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RevVerifyRedFactory
{
    private RevVerifyRedFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyRed getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyRed)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("027AF11C") ,com.kingdee.eas.custom.bills.IRevVerifyRed.class);
    }
    
    public static com.kingdee.eas.custom.bills.IRevVerifyRed getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyRed)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("027AF11C") ,com.kingdee.eas.custom.bills.IRevVerifyRed.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyRed getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyRed)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("027AF11C"));
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyRed getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyRed)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("027AF11C"));
    }
}