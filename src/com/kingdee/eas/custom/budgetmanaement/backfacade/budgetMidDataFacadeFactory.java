package com.kingdee.eas.custom.budgetmanaement.backfacade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class budgetMidDataFacadeFactory
{
    private budgetMidDataFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6E65EFE9") ,com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade.class);
    }
    
    public static com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6E65EFE9") ,com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6E65EFE9"));
    }
    public static com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.backfacade.IbudgetMidDataFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6E65EFE9"));
    }
}