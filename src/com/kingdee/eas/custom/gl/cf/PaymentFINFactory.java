package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PaymentFINFactory
{
    private PaymentFINFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentFIN getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentFIN)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F7E0BE4C") ,com.kingdee.eas.custom.gl.cf.IPaymentFIN.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IPaymentFIN getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentFIN)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F7E0BE4C") ,com.kingdee.eas.custom.gl.cf.IPaymentFIN.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentFIN getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentFIN)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F7E0BE4C"));
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentFIN getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentFIN)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F7E0BE4C"));
    }
}