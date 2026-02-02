package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AdjustInterestMatterFactory
{
    private AdjustInterestMatterFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatter getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatter)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F21DB1E1") ,com.kingdee.eas.custom.businessbills.IAdjustInterestMatter.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatter getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatter)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F21DB1E1") ,com.kingdee.eas.custom.businessbills.IAdjustInterestMatter.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatter getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatter)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F21DB1E1"));
    }
    public static com.kingdee.eas.custom.businessbills.IAdjustInterestMatter getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAdjustInterestMatter)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F21DB1E1"));
    }
}