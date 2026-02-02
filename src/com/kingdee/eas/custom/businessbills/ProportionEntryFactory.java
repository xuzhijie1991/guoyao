package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ProportionEntryFactory
{
    private ProportionEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IProportionEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProportionEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("BCA525B1") ,com.kingdee.eas.custom.businessbills.IProportionEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IProportionEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProportionEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("BCA525B1") ,com.kingdee.eas.custom.businessbills.IProportionEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IProportionEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProportionEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("BCA525B1"));
    }
    public static com.kingdee.eas.custom.businessbills.IProportionEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IProportionEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("BCA525B1"));
    }
}