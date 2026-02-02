package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SummaryLPRFactory
{
    private SummaryLPRFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("AA7EF20F") ,com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("AA7EF20F") ,com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("AA7EF20F"));
    }
    public static com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("AA7EF20F"));
    }
}