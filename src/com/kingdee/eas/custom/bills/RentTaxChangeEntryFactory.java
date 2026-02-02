package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RentTaxChangeEntryFactory
{
    private RentTaxChangeEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IRentTaxChangeEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRentTaxChangeEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6FE77177") ,com.kingdee.eas.custom.bills.IRentTaxChangeEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IRentTaxChangeEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRentTaxChangeEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6FE77177") ,com.kingdee.eas.custom.bills.IRentTaxChangeEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IRentTaxChangeEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRentTaxChangeEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6FE77177"));
    }
    public static com.kingdee.eas.custom.bills.IRentTaxChangeEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRentTaxChangeEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6FE77177"));
    }
}