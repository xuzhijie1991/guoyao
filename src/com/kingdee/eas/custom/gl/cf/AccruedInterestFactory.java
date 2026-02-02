package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AccruedInterestFactory
{
    private AccruedInterestFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IAccruedInterest getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IAccruedInterest)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6CA278A6") ,com.kingdee.eas.custom.gl.cf.IAccruedInterest.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IAccruedInterest getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IAccruedInterest)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6CA278A6") ,com.kingdee.eas.custom.gl.cf.IAccruedInterest.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IAccruedInterest getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IAccruedInterest)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6CA278A6"));
    }
    public static com.kingdee.eas.custom.gl.cf.IAccruedInterest getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IAccruedInterest)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6CA278A6"));
    }
}