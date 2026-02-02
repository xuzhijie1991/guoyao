package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BankAccountFactory
{
    private BankAccountFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IBankAccount getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBankAccount)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2558DDE9") ,com.kingdee.eas.custom.basedata.IBankAccount.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IBankAccount getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBankAccount)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2558DDE9") ,com.kingdee.eas.custom.basedata.IBankAccount.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IBankAccount getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBankAccount)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2558DDE9"));
    }
    public static com.kingdee.eas.custom.basedata.IBankAccount getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBankAccount)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2558DDE9"));
    }
}