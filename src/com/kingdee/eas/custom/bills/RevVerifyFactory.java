package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RevVerifyFactory
{
    private RevVerifyFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IRevVerify getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerify)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("85AD0735") ,com.kingdee.eas.custom.bills.IRevVerify.class);
    }
    
    public static com.kingdee.eas.custom.bills.IRevVerify getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerify)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("85AD0735") ,com.kingdee.eas.custom.bills.IRevVerify.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IRevVerify getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerify)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("85AD0735"));
    }
    public static com.kingdee.eas.custom.bills.IRevVerify getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerify)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("85AD0735"));
    }
}