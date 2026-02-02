package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class MarginDeductionFactory
{
    private MarginDeductionFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IMarginDeduction getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IMarginDeduction)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B24B0FD0") ,com.kingdee.eas.custom.bills.IMarginDeduction.class);
    }
    
    public static com.kingdee.eas.custom.bills.IMarginDeduction getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IMarginDeduction)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B24B0FD0") ,com.kingdee.eas.custom.bills.IMarginDeduction.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IMarginDeduction getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IMarginDeduction)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B24B0FD0"));
    }
    public static com.kingdee.eas.custom.bills.IMarginDeduction getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IMarginDeduction)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B24B0FD0"));
    }
}