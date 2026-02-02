package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ReceptInvoiceCancelFactory
{
    private ReceptInvoiceCancelFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("4EB46F27") ,com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("4EB46F27") ,com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("4EB46F27"));
    }
    public static com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceptInvoiceCancel)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("4EB46F27"));
    }
}