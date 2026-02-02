package com.kingdee.eas.custom.commonutil.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CommonUtilFacadeFactory
{
    private CommonUtilFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("530BBC9F") ,com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade.class);
    }
    
    public static com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("530BBC9F") ,com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("530BBC9F"));
    }
    public static com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.facade.ICommonUtilFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("530BBC9F"));
    }
}