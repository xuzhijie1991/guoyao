package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TaxRateChangeFactory
{
    private TaxRateChangeFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ITaxRateChange getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITaxRateChange)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("C6EDC2B4") ,com.kingdee.eas.custom.businessbills.ITaxRateChange.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ITaxRateChange getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITaxRateChange)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("C6EDC2B4") ,com.kingdee.eas.custom.businessbills.ITaxRateChange.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ITaxRateChange getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITaxRateChange)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("C6EDC2B4"));
    }
    public static com.kingdee.eas.custom.businessbills.ITaxRateChange getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITaxRateChange)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("C6EDC2B4"));
    }
}