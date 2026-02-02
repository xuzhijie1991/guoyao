package com.kingdee.eas.custom.commonutil.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class WSIPVisitScheduleFactory
{
    private WSIPVisitScheduleFactory()
    {
    }
    public static com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("5E49DF28") ,com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule.class);
    }
    
    public static com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("5E49DF28") ,com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule.class, objectCtx);
    }
    public static com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("5E49DF28"));
    }
    public static com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.basedata.IWSIPVisitSchedule)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("5E49DF28"));
    }
}