package com.kingdee.eas.custom.dataacquist.bill;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BudgetAndExecuteEntryFactory
{
    private BudgetAndExecuteEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0F5E4467") ,com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry.class);
    }
    
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0F5E4467") ,com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0F5E4467"));
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecuteEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0F5E4467"));
    }
}