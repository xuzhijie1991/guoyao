package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class MoneyTypeFactory
{
    private MoneyTypeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IMoneyType getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IMoneyType)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("3A9747B2") ,com.kingdee.eas.custom.basedata.IMoneyType.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IMoneyType getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IMoneyType)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("3A9747B2") ,com.kingdee.eas.custom.basedata.IMoneyType.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IMoneyType getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IMoneyType)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("3A9747B2"));
    }
    public static com.kingdee.eas.custom.basedata.IMoneyType getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IMoneyType)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("3A9747B2"));
    }
}