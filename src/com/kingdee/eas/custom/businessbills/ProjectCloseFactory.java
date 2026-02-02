package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ProjectCloseFactory
{
    private ProjectCloseFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IProjectClose getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProjectClose)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("8A4D6B46") ,com.kingdee.eas.custom.businessbills.IProjectClose.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IProjectClose getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProjectClose)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("8A4D6B46") ,com.kingdee.eas.custom.businessbills.IProjectClose.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IProjectClose getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProjectClose)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("8A4D6B46"));
    }
    public static com.kingdee.eas.custom.businessbills.IProjectClose getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProjectClose)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("8A4D6B46"));
    }
}