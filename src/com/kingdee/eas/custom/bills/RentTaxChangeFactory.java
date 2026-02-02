package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RentTaxChangeFactory
{
    private RentTaxChangeFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IRentTaxChange getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRentTaxChange)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("64B4C3BB") ,com.kingdee.eas.custom.bills.IRentTaxChange.class);
    }
    
    public static com.kingdee.eas.custom.bills.IRentTaxChange getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRentTaxChange)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("64B4C3BB") ,com.kingdee.eas.custom.bills.IRentTaxChange.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IRentTaxChange getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRentTaxChange)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("64B4C3BB"));
    }
    public static com.kingdee.eas.custom.bills.IRentTaxChange getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IRentTaxChange)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("64B4C3BB"));
    }
}