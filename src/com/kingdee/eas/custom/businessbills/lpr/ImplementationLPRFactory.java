package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ImplementationLPRFactory
{
    private ImplementationLPRFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("1BF88055") ,com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("1BF88055") ,com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("1BF88055"));
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("1BF88055"));
    }
}