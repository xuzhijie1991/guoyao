package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ReceiptPrintingBillFactory
{
    private ReceiptPrintingBillFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IReceiptPrintingBill getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceiptPrintingBill)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("56A6BF4D") ,com.kingdee.eas.custom.businessbills.IReceiptPrintingBill.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IReceiptPrintingBill getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceiptPrintingBill)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("56A6BF4D") ,com.kingdee.eas.custom.businessbills.IReceiptPrintingBill.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IReceiptPrintingBill getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceiptPrintingBill)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("56A6BF4D"));
    }
    public static com.kingdee.eas.custom.businessbills.IReceiptPrintingBill getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceiptPrintingBill)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("56A6BF4D"));
    }
}