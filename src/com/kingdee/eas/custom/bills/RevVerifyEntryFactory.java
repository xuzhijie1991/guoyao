package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RevVerifyEntryFactory
{
    private RevVerifyEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("4ED04A3D") ,com.kingdee.eas.custom.bills.IRevVerifyEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IRevVerifyEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("4ED04A3D") ,com.kingdee.eas.custom.bills.IRevVerifyEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("4ED04A3D"));
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("4ED04A3D"));
    }
}