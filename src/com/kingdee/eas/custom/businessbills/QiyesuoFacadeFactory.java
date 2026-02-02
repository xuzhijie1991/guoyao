package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class QiyesuoFacadeFactory
{
    private QiyesuoFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IQiyesuoFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IQiyesuoFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("D8BB76A9") ,com.kingdee.eas.custom.businessbills.IQiyesuoFacade.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IQiyesuoFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IQiyesuoFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("D8BB76A9") ,com.kingdee.eas.custom.businessbills.IQiyesuoFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IQiyesuoFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IQiyesuoFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("D8BB76A9"));
    }
    public static com.kingdee.eas.custom.businessbills.IQiyesuoFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IQiyesuoFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("D8BB76A9"));
    }
}