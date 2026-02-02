package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizPeriodSigleWayFactory
{
    private BizPeriodSigleWayFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IBizPeriodSigleWay getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizPeriodSigleWay)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("386524F1") ,com.kingdee.eas.custom.basedata.IBizPeriodSigleWay.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IBizPeriodSigleWay getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizPeriodSigleWay)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("386524F1") ,com.kingdee.eas.custom.basedata.IBizPeriodSigleWay.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IBizPeriodSigleWay getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizPeriodSigleWay)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("386524F1"));
    }
    public static com.kingdee.eas.custom.basedata.IBizPeriodSigleWay getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizPeriodSigleWay)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("386524F1"));
    }
}