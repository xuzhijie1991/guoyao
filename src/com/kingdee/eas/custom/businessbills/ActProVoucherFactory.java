package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ActProVoucherFactory
{
    private ActProVoucherFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IActProVoucher getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IActProVoucher)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E9E7296C") ,com.kingdee.eas.custom.businessbills.IActProVoucher.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IActProVoucher getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IActProVoucher)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E9E7296C") ,com.kingdee.eas.custom.businessbills.IActProVoucher.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IActProVoucher getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IActProVoucher)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E9E7296C"));
    }
    public static com.kingdee.eas.custom.businessbills.IActProVoucher getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IActProVoucher)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E9E7296C"));
    }
}