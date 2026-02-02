package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PaymentManagementEntryFactory
{
    private PaymentManagementEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPaymentManagementEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPaymentManagementEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6D7E8F70") ,com.kingdee.eas.custom.bills.IPaymentManagementEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPaymentManagementEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPaymentManagementEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6D7E8F70") ,com.kingdee.eas.custom.bills.IPaymentManagementEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPaymentManagementEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPaymentManagementEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6D7E8F70"));
    }
    public static com.kingdee.eas.custom.bills.IPaymentManagementEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPaymentManagementEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6D7E8F70"));
    }
}