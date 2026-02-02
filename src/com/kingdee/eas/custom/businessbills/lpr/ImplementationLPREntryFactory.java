package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ImplementationLPREntryFactory
{
    private ImplementationLPREntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("A063851D") ,com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("A063851D") ,com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("A063851D"));
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IImplementationLPREntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("A063851D"));
    }
}