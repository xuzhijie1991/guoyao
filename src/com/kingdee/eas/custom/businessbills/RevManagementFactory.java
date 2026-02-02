package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RevManagementFactory
{
    private RevManagementFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IRevManagement getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IRevManagement)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("13DF393F") ,com.kingdee.eas.custom.businessbills.IRevManagement.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IRevManagement getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IRevManagement)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("13DF393F") ,com.kingdee.eas.custom.businessbills.IRevManagement.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IRevManagement getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IRevManagement)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("13DF393F"));
    }
    public static com.kingdee.eas.custom.businessbills.IRevManagement getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IRevManagement)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("13DF393F"));
    }
}