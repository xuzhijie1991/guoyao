package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ChangeManageFactory
{
    private ChangeManageFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManage getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManage)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("430FDA1C") ,com.kingdee.eas.custom.businessbills.IChangeManage.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IChangeManage getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManage)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("430FDA1C") ,com.kingdee.eas.custom.businessbills.IChangeManage.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManage getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManage)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("430FDA1C"));
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManage getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManage)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("430FDA1C"));
    }
}