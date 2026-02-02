package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DetialLPRFactory
{
    private DetialLPRFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IDetialLPR getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IDetialLPR)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F88CED46") ,com.kingdee.eas.custom.businessbills.lpr.IDetialLPR.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.lpr.IDetialLPR getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IDetialLPR)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F88CED46") ,com.kingdee.eas.custom.businessbills.lpr.IDetialLPR.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IDetialLPR getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IDetialLPR)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F88CED46"));
    }
    public static com.kingdee.eas.custom.businessbills.lpr.IDetialLPR getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.IDetialLPR)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F88CED46"));
    }
}