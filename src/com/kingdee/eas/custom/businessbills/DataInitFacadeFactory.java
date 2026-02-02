package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DataInitFacadeFactory
{
    private DataInitFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IDataInitFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IDataInitFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("9A4ABDCE") ,com.kingdee.eas.custom.businessbills.IDataInitFacade.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IDataInitFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IDataInitFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("9A4ABDCE") ,com.kingdee.eas.custom.businessbills.IDataInitFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IDataInitFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IDataInitFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("9A4ABDCE"));
    }
    public static com.kingdee.eas.custom.businessbills.IDataInitFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IDataInitFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("9A4ABDCE"));
    }
}