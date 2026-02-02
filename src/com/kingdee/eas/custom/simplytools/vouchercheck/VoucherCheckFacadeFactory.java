package com.kingdee.eas.custom.simplytools.vouchercheck;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class VoucherCheckFacadeFactory
{
    private VoucherCheckFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("EBE33204") ,com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade.class);
    }
    
    public static com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("EBE33204") ,com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("EBE33204"));
    }
    public static com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.simplytools.vouchercheck.IVoucherCheckFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("EBE33204"));
    }
}