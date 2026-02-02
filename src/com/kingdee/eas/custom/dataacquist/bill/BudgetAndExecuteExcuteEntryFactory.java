package com.kingdee.eas.custom.dataacquist.bill;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BudgetAndExecuteExcuteEntryFactory
{
    private BudgetAndExecuteExcuteEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("930E14B1") ,com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry.class);
    }
    
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("930E14B1") ,com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("930E14B1"));
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteExcuteEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("930E14B1"));
    }
}