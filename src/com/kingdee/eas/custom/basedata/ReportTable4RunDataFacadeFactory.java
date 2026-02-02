package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ReportTable4RunDataFacadeFactory
{
    private ReportTable4RunDataFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6BE89B0D") ,com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6BE89B0D") ,com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6BE89B0D"));
    }
    public static com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IReportTable4RunDataFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6BE89B0D"));
    }
}