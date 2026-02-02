package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PrefabricatedCertMappingRoleDetialFactory
{
    private PrefabricatedCertMappingRoleDetialFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2B189D8F") ,com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2B189D8F") ,com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2B189D8F"));
    }
    public static com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2B189D8F"));
    }
}