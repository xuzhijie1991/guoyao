package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PaymentManagementFactory
{
    private PaymentManagementFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPaymentManagement getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPaymentManagement)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("33BF0E22") ,com.kingdee.eas.custom.bills.IPaymentManagement.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPaymentManagement getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPaymentManagement)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("33BF0E22") ,com.kingdee.eas.custom.bills.IPaymentManagement.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPaymentManagement getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPaymentManagement)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("33BF0E22"));
    }
    public static com.kingdee.eas.custom.bills.IPaymentManagement getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPaymentManagement)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("33BF0E22"));
    }
}