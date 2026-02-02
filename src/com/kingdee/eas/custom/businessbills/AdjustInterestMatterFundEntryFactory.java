package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AdjustInterestMatterFundEntryFactory
{
    private AdjustInterestMatterFundEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0877E3CC") ,com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0877E3CC") ,com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0877E3CC"));
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatterFundEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0877E3CC"));
    }
}