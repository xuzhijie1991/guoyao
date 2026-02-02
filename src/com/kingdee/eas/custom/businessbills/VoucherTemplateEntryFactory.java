package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class VoucherTemplateEntryFactory
{
    private VoucherTemplateEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("BFBB5DF1") ,com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("BFBB5DF1") ,com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("BFBB5DF1"));
    }
    public static com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IVoucherTemplateEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("BFBB5DF1"));
    }
}