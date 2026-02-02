package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CostShareFactory
{
    private CostShareFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.ICostShare getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICostShare)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("C293410B") ,com.kingdee.eas.custom.gl.cf.ICostShare.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.ICostShare getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICostShare)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("C293410B") ,com.kingdee.eas.custom.gl.cf.ICostShare.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.ICostShare getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICostShare)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("C293410B"));
    }
    public static com.kingdee.eas.custom.gl.cf.ICostShare getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICostShare)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("C293410B"));
    }
}