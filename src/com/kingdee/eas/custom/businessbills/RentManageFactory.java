package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RentManageFactory
{
    private RentManageFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IRentManage getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IRentManage)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("D54BA4A5") ,com.kingdee.eas.custom.businessbills.IRentManage.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IRentManage getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IRentManage)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("D54BA4A5") ,com.kingdee.eas.custom.businessbills.IRentManage.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IRentManage getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IRentManage)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("D54BA4A5"));
    }
    public static com.kingdee.eas.custom.businessbills.IRentManage getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IRentManage)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("D54BA4A5"));
    }
}