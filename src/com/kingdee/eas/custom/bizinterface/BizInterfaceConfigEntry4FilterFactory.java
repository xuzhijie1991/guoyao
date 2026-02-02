package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizInterfaceConfigEntry4FilterFactory
{
    private BizInterfaceConfigEntry4FilterFactory()
    {
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("5EF3107F") ,com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter.class);
    }
    
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("5EF3107F") ,com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("5EF3107F"));
    }
    public static com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bizinterface.IBizInterfaceConfigEntry4Filter)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("5EF3107F"));
    }
}