package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeVerifyFactory
{
    private IncomeVerifyFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeVerify getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeVerify)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("EA4A3469") ,com.kingdee.eas.custom.businessbills.IIncomeVerify.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IIncomeVerify getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeVerify)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("EA4A3469") ,com.kingdee.eas.custom.businessbills.IIncomeVerify.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeVerify getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeVerify)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("EA4A3469"));
    }
    public static com.kingdee.eas.custom.businessbills.IIncomeVerify getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IIncomeVerify)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("EA4A3469"));
    }
}