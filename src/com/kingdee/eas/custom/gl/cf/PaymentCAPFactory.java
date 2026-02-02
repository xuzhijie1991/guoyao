package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PaymentCAPFactory
{
    private PaymentCAPFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentCAP getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentCAP)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F7E0B213") ,com.kingdee.eas.custom.gl.cf.IPaymentCAP.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IPaymentCAP getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentCAP)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F7E0B213") ,com.kingdee.eas.custom.gl.cf.IPaymentCAP.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentCAP getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentCAP)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F7E0B213"));
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentCAP getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentCAP)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F7E0B213"));
    }
}