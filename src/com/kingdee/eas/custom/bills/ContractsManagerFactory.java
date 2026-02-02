package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractsManagerFactory
{
    private ContractsManagerFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractsManager getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManager)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0F938C73") ,com.kingdee.eas.custom.bills.IContractsManager.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractsManager getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManager)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0F938C73") ,com.kingdee.eas.custom.bills.IContractsManager.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractsManager getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManager)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0F938C73"));
    }
    public static com.kingdee.eas.custom.bills.IContractsManager getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractsManager)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0F938C73"));
    }
}