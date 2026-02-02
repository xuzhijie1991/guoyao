package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PreVerifyRedEntryFactory
{
    private PreVerifyRedEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyRedEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyRedEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("C8FDF2B6") ,com.kingdee.eas.custom.bills.IPreVerifyRedEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPreVerifyRedEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyRedEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("C8FDF2B6") ,com.kingdee.eas.custom.bills.IPreVerifyRedEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyRedEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyRedEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("C8FDF2B6"));
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyRedEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyRedEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("C8FDF2B6"));
    }
}