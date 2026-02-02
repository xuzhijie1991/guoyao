package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PaymentFINEntryFactory
{
    private PaymentFINEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentFINEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentFINEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B2966986") ,com.kingdee.eas.custom.gl.cf.IPaymentFINEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IPaymentFINEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentFINEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B2966986") ,com.kingdee.eas.custom.gl.cf.IPaymentFINEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentFINEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentFINEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B2966986"));
    }
    public static com.kingdee.eas.custom.gl.cf.IPaymentFINEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IPaymentFINEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B2966986"));
    }
}