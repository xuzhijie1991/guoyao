package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InterfaceFieldMappingFactory
{
    private InterfaceFieldMappingFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E3005005") ,com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E3005005") ,com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E3005005"));
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IInterfaceFieldMapping)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E3005005"));
    }
}