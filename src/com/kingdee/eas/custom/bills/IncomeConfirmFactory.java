package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeConfirmFactory
{
    private IncomeConfirmFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirm getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirm)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("8E0AB890") ,com.kingdee.eas.custom.bills.IIncomeConfirm.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeConfirm getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirm)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("8E0AB890") ,com.kingdee.eas.custom.bills.IIncomeConfirm.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirm getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirm)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("8E0AB890"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirm getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirm)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("8E0AB890"));
    }
}