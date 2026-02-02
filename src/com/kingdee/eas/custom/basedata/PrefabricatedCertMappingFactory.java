package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PrefabricatedCertMappingFactory
{
    private PrefabricatedCertMappingFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("8B8FE5F8") ,com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("8B8FE5F8") ,com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("8B8FE5F8"));
    }
    public static com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPrefabricatedCertMapping)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("8B8FE5F8"));
    }
}