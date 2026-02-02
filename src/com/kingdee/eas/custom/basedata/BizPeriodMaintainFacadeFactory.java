package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizPeriodMaintainFacadeFactory
{
    private BizPeriodMaintainFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("D0B11D71") ,com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("D0B11D71") ,com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("D0B11D71"));
    }
    public static com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IBizPeriodMaintainFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("D0B11D71"));
    }
}