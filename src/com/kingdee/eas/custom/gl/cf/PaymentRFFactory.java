package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PaymentRFFactory
{
    private PaymentRFFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentRF getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentRF)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("CE308BB3") ,com.kingdee.eas.custom.gl.cf.IPaymentRF.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IPaymentRF getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentRF)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("CE308BB3") ,com.kingdee.eas.custom.gl.cf.IPaymentRF.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentRF getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentRF)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("CE308BB3"));
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentRF getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentRF)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("CE308BB3"));
    }
}