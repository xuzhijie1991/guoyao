package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PaymentRFEntryFactory
{
    private PaymentRFEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentRFEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentRFEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F6E1E47F") ,com.kingdee.eas.custom.gl.cf.IPaymentRFEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IPaymentRFEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentRFEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F6E1E47F") ,com.kingdee.eas.custom.gl.cf.IPaymentRFEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentRFEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentRFEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F6E1E47F"));
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentRFEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentRFEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F6E1E47F"));
    }
}