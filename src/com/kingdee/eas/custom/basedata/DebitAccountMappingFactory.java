package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DebitAccountMappingFactory
{
    private DebitAccountMappingFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IDebitAccountMapping getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDebitAccountMapping)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("5F1D0385") ,com.kingdee.eas.custom.basedata.IDebitAccountMapping.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IDebitAccountMapping getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDebitAccountMapping)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("5F1D0385") ,com.kingdee.eas.custom.basedata.IDebitAccountMapping.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IDebitAccountMapping getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDebitAccountMapping)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("5F1D0385"));
    }
    public static com.kingdee.eas.custom.basedata.IDebitAccountMapping getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDebitAccountMapping)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("5F1D0385"));
    }
}