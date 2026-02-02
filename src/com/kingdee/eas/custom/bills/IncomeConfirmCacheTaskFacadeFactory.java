package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeConfirmCacheTaskFacadeFactory
{
    private IncomeConfirmCacheTaskFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E42438F1") ,com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade.class);
    }
    
    public static com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E42438F1") ,com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E42438F1"));
    }
    public static com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E42438F1"));
    }
}