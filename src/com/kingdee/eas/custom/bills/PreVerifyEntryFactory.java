package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PreVerifyEntryFactory
{
    private PreVerifyEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("24F0103D") ,com.kingdee.eas.custom.bills.IPreVerifyEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPreVerifyEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("24F0103D") ,com.kingdee.eas.custom.bills.IPreVerifyEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("24F0103D"));
    }
    public static com.kingdee.eas.custom.bills.IPreVerifyEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPreVerifyEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("24F0103D"));
    }
}