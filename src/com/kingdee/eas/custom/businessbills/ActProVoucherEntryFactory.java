package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ActProVoucherEntryFactory
{
    private ActProVoucherEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IActProVoucherEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IActProVoucherEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E175F266") ,com.kingdee.eas.custom.businessbills.IActProVoucherEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IActProVoucherEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IActProVoucherEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E175F266") ,com.kingdee.eas.custom.businessbills.IActProVoucherEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IActProVoucherEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IActProVoucherEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E175F266"));
    }
    public static com.kingdee.eas.custom.businessbills.IActProVoucherEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IActProVoucherEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E175F266"));
    }
}