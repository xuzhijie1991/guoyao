package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PayFundFactory
{
    private PayFundFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IPayFund getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPayFund)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("99003D25") ,com.kingdee.eas.custom.basedata.IPayFund.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IPayFund getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPayFund)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("99003D25") ,com.kingdee.eas.custom.basedata.IPayFund.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IPayFund getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPayFund)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("99003D25"));
    }
    public static com.kingdee.eas.custom.basedata.IPayFund getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPayFund)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("99003D25"));
    }
}