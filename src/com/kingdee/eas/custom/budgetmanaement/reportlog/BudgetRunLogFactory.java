package com.kingdee.eas.custom.budgetmanaement.reportlog;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BudgetRunLogFactory
{
    private BudgetRunLogFactory()
    {
    }
    public static com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("26AFFE58") ,com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog.class);
    }
    
    public static com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("26AFFE58") ,com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("26AFFE58"));
    }
    public static com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.reportlog.IBudgetRunLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("26AFFE58"));
    }
}