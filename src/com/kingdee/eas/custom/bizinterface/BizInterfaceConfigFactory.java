package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizInterfaceConfigFactory
{
    private BizInterfaceConfigFactory()
    {
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("902A87C5") ,com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig.class);
    }
    
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("902A87C5") ,com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("902A87C5"));
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("902A87C5"));
    }
}