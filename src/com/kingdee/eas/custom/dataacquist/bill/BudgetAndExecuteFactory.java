package com.kingdee.eas.custom.dataacquist.bill;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BudgetAndExecuteFactory
{
    private BudgetAndExecuteFactory()
    {
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("BC21DACB") ,com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute.class);
    }
    
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("BC21DACB") ,com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute.class, objectCtx);
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("BC21DACB"));
    }
    public static com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.dataacquist.bill.IBudgetAndExecute)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("BC21DACB"));
    }
}