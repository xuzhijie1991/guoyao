package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RevVerifyRedEntryFactory
{
    private RevVerifyRedEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyRedEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyRedEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("ED7B78B6") ,com.kingdee.eas.custom.bills.IRevVerifyRedEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IRevVerifyRedEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyRedEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("ED7B78B6") ,com.kingdee.eas.custom.bills.IRevVerifyRedEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyRedEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyRedEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("ED7B78B6"));
    }
    public static com.kingdee.eas.custom.bills.IRevVerifyRedEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRevVerifyRedEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("ED7B78B6"));
    }
}