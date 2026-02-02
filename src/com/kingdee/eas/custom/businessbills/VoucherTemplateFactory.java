package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class VoucherTemplateFactory
{
    private VoucherTemplateFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IVoucherTemplate getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IVoucherTemplate)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2CE97301") ,com.kingdee.eas.custom.businessbills.IVoucherTemplate.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IVoucherTemplate getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IVoucherTemplate)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2CE97301") ,com.kingdee.eas.custom.businessbills.IVoucherTemplate.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IVoucherTemplate getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IVoucherTemplate)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2CE97301"));
    }
    public static com.kingdee.eas.custom.businessbills.IVoucherTemplate getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IVoucherTemplate)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2CE97301"));
    }
}