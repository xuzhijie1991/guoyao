package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PaymentCAPEntryFactory
{
    private PaymentCAPEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("D72ABA1F") ,com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("D72ABA1F") ,com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("D72ABA1F"));
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentCAPEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("D72ABA1F"));
    }
}