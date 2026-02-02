package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DistributionTaxInEntryFactory
{
    private DistributionTaxInEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IDistributionTaxInEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IDistributionTaxInEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("BEF9062D") ,com.kingdee.eas.custom.bills.IDistributionTaxInEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IDistributionTaxInEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IDistributionTaxInEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("BEF9062D") ,com.kingdee.eas.custom.bills.IDistributionTaxInEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IDistributionTaxInEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IDistributionTaxInEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("BEF9062D"));
    }
    public static com.kingdee.eas.custom.bills.IDistributionTaxInEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IDistributionTaxInEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("BEF9062D"));
    }
}