package com.kingdee.eas.custom.budgetmanaement.basicdata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CostAddRateFactory
{
    private CostAddRateFactory()
    {
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F40D22A2") ,com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate.class);
    }
    
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F40D22A2") ,com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate.class, objectCtx);
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F40D22A2"));
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.ICostAddRate)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F40D22A2"));
    }
}