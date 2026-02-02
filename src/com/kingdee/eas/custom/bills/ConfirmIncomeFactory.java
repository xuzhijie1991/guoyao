package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ConfirmIncomeFactory
{
    private ConfirmIncomeFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IConfirmIncome getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IConfirmIncome)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("3032C042") ,com.kingdee.eas.custom.bills.IConfirmIncome.class);
    }
    
    public static com.kingdee.eas.custom.bills.IConfirmIncome getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IConfirmIncome)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("3032C042") ,com.kingdee.eas.custom.bills.IConfirmIncome.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IConfirmIncome getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IConfirmIncome)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("3032C042"));
    }
    public static com.kingdee.eas.custom.bills.IConfirmIncome getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IConfirmIncome)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("3032C042"));
    }
}