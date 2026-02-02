package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PutPaymentFactory
{
    private PutPaymentFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPutPayment getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPutPayment)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("78113EDE") ,com.kingdee.eas.custom.bills.IPutPayment.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPutPayment getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPutPayment)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("78113EDE") ,com.kingdee.eas.custom.bills.IPutPayment.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPutPayment getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPutPayment)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("78113EDE"));
    }
    public static com.kingdee.eas.custom.bills.IPutPayment getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPutPayment)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("78113EDE"));
    }
}