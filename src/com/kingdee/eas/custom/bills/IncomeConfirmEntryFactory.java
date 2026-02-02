package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeConfirmEntryFactory
{
    private IncomeConfirmEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirmEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirmEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("9DA239C2") ,com.kingdee.eas.custom.bills.IIncomeConfirmEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeConfirmEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirmEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("9DA239C2") ,com.kingdee.eas.custom.bills.IIncomeConfirmEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirmEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirmEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("9DA239C2"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirmEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirmEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("9DA239C2"));
    }
}