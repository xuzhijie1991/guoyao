package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SingleBankChangeFactory
{
    private SingleBankChangeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.ISingleBankChange getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ISingleBankChange)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("ACB7FC5B") ,com.kingdee.eas.custom.gl.cf.ISingleBankChange.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.ISingleBankChange getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ISingleBankChange)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("ACB7FC5B") ,com.kingdee.eas.custom.gl.cf.ISingleBankChange.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.ISingleBankChange getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ISingleBankChange)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("ACB7FC5B"));
    }
    public static com.kingdee.eas.custom.gl.cf.ISingleBankChange getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ISingleBankChange)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("ACB7FC5B"));
    }
}