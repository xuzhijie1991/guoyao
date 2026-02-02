package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ReceptManageFactory
{
    private ReceptManageFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IReceptManage getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceptManage)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6A5D7A45") ,com.kingdee.eas.custom.businessbills.IReceptManage.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IReceptManage getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceptManage)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6A5D7A45") ,com.kingdee.eas.custom.businessbills.IReceptManage.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IReceptManage getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceptManage)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6A5D7A45"));
    }
    public static com.kingdee.eas.custom.businessbills.IReceptManage getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IReceptManage)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6A5D7A45"));
    }
}