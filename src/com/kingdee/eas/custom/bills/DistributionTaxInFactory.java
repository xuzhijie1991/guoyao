package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DistributionTaxInFactory
{
    private DistributionTaxInFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IDistributionTaxIn getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IDistributionTaxIn)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("1D1A9545") ,com.kingdee.eas.custom.bills.IDistributionTaxIn.class);
    }
    
    public static com.kingdee.eas.custom.bills.IDistributionTaxIn getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IDistributionTaxIn)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("1D1A9545") ,com.kingdee.eas.custom.bills.IDistributionTaxIn.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IDistributionTaxIn getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IDistributionTaxIn)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("1D1A9545"));
    }
    public static com.kingdee.eas.custom.bills.IDistributionTaxIn getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IDistributionTaxIn)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("1D1A9545"));
    }
}