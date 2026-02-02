package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ProportionFactory
{
    private ProportionFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IProportion getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IProportion)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("5054F402") ,com.kingdee.eas.custom.basedata.IProportion.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IProportion getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IProportion)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("5054F402") ,com.kingdee.eas.custom.basedata.IProportion.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IProportion getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IProportion)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("5054F402"));
    }
    public static com.kingdee.eas.custom.basedata.IProportion getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IProportion)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("5054F402"));
    }
}