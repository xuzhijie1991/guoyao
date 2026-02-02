package com.kingdee.eas.custom.budgetmanaement.basicdata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ShareProportionFactory
{
    private ShareProportionFactory()
    {
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("763298E7") ,com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion.class);
    }
    
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("763298E7") ,com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion.class, objectCtx);
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("763298E7"));
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.IShareProportion)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("763298E7"));
    }
}