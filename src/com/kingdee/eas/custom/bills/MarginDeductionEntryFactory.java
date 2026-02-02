package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class MarginDeductionEntryFactory
{
    private MarginDeductionEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IMarginDeductionEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IMarginDeductionEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("04366A82") ,com.kingdee.eas.custom.bills.IMarginDeductionEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IMarginDeductionEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IMarginDeductionEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("04366A82") ,com.kingdee.eas.custom.bills.IMarginDeductionEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IMarginDeductionEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IMarginDeductionEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("04366A82"));
    }
    public static com.kingdee.eas.custom.bills.IMarginDeductionEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IMarginDeductionEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("04366A82"));
    }
}