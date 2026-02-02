package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ConfirmIncomeEntryFactory
{
    private ConfirmIncomeEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IConfirmIncomeEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IConfirmIncomeEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("36253150") ,com.kingdee.eas.custom.bills.IConfirmIncomeEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IConfirmIncomeEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IConfirmIncomeEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("36253150") ,com.kingdee.eas.custom.bills.IConfirmIncomeEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IConfirmIncomeEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IConfirmIncomeEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("36253150"));
    }
    public static com.kingdee.eas.custom.bills.IConfirmIncomeEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IConfirmIncomeEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("36253150"));
    }
}