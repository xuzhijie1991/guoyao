package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizInterfaceConfigEntry4UserFilterFactory
{
    private BizInterfaceConfigEntry4UserFilterFactory()
    {
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("3ABBC8AA") ,com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter.class);
    }
    
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("3ABBC8AA") ,com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("3ABBC8AA"));
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4UserFilter)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("3ABBC8AA"));
    }
}