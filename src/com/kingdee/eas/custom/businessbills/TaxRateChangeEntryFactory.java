package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TaxRateChangeEntryFactory
{
    private TaxRateChangeEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("C883E61E") ,com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("C883E61E") ,com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("C883E61E"));
    }
    public static com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITaxRateChangeEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("C883E61E"));
    }
}