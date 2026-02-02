package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeCertificationEntryFactory
{
    private IncomeCertificationEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("39DBEBC8") ,com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("39DBEBC8") ,com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("39DBEBC8"));
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeCertificationEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("39DBEBC8"));
    }
}