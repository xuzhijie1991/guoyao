package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BasAssChangeTaxFactory
{
    private BasAssChangeTaxFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IBasAssChangeTax getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IBasAssChangeTax)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2F4BE007") ,com.kingdee.eas.custom.bills.IBasAssChangeTax.class);
    }
    
    public static com.kingdee.eas.custom.bills.IBasAssChangeTax getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IBasAssChangeTax)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2F4BE007") ,com.kingdee.eas.custom.bills.IBasAssChangeTax.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IBasAssChangeTax getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IBasAssChangeTax)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2F4BE007"));
    }
    public static com.kingdee.eas.custom.bills.IBasAssChangeTax getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IBasAssChangeTax)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2F4BE007"));
    }
}