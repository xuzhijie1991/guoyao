package com.kingdee.eas.custom;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CusParamFactory
{
    private CusParamFactory()
    {
    }
    public static com.kingdee.eas.custom.ICusParam getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.ICusParam)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("984B6C11") ,com.kingdee.eas.custom.ICusParam.class);
    }
    
    public static com.kingdee.eas.custom.ICusParam getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.ICusParam)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("984B6C11") ,com.kingdee.eas.custom.ICusParam.class, objectCtx);
    }
    public static com.kingdee.eas.custom.ICusParam getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.ICusParam)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("984B6C11"));
    }
    public static com.kingdee.eas.custom.ICusParam getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.ICusParam)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("984B6C11"));
    }
}