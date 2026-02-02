package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeCertificationFactory
{
    private IncomeCertificationFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeCertification getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeCertification)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("5A5F5ACA") ,com.kingdee.eas.custom.businessbills.IIncomeCertification.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IIncomeCertification getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeCertification)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("5A5F5ACA") ,com.kingdee.eas.custom.businessbills.IIncomeCertification.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeCertification getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeCertification)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("5A5F5ACA"));
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeCertification getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeCertification)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("5A5F5ACA"));
    }
}