package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AdjustInterestMatterEntryFactory
{
    private AdjustInterestMatterEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("65BB6B11") ,com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("65BB6B11") ,com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("65BB6B11"));
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatterEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("65BB6B11"));
    }
}