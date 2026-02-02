package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DetialLPREntryFactory
{
    private DetialLPREntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("66F286CC") ,com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("66F286CC") ,com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("66F286CC"));
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IDetialLPREntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("66F286CC"));
    }
}