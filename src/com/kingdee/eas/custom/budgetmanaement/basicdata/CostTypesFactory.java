package com.kingdee.eas.custom.budgetmanaement.basicdata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CostTypesFactory
{
    private CostTypesFactory()
    {
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("190BE63A") ,com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes.class);
    }
    
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("190BE63A") ,com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes.class, objectCtx);
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("190BE63A"));
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.ICostTypes)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("190BE63A"));
    }
}