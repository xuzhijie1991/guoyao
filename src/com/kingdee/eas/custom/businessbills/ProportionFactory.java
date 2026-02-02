package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ProportionFactory
{
    private ProportionFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IProportion getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProportion)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("4371D341") ,com.kingdee.eas.custom.businessbills.IProportion.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IProportion getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProportion)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("4371D341") ,com.kingdee.eas.custom.businessbills.IProportion.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IProportion getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProportion)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("4371D341"));
    }
    public static com.kingdee.eas.custom.businessbills.IProportion getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProportion)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("4371D341"));
    }
}