package com.kingdee.eas.custom.commonutil.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DBUtilsFacadeFactory
{
    private DBUtilsFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6AC85EE2") ,com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade.class);
    }
    
    public static com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6AC85EE2") ,com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6AC85EE2"));
    }
    public static com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.facade.IDBUtilsFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6AC85EE2"));
    }
}