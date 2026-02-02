package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BasAssChangeTaxEntryFactory
{
    private BasAssChangeTaxEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F51224AB") ,com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F51224AB") ,com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F51224AB"));
    }
    public static com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IBasAssChangeTaxEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F51224AB"));
    }
}