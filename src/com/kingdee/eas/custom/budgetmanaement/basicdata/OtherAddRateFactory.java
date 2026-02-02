package com.kingdee.eas.custom.budgetmanaement.basicdata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class OtherAddRateFactory
{
    private OtherAddRateFactory()
    {
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("4ACE1FA3") ,com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate.class);
    }
    
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("4ACE1FA3") ,com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate.class, objectCtx);
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("4ACE1FA3"));
    }
    public static com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.basicdata.IOtherAddRate)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("4ACE1FA3"));
    }
}