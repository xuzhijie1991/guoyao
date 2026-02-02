package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CostMapFactory
{
    private CostMapFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.ICostMap getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ICostMap)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F72E964A") ,com.kingdee.eas.custom.gl.ebd.ICostMap.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.ICostMap getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ICostMap)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F72E964A") ,com.kingdee.eas.custom.gl.ebd.ICostMap.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.ICostMap getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ICostMap)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F72E964A"));
    }
    public static com.kingdee.eas.custom.gl.ebd.ICostMap getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ICostMap)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F72E964A"));
    }
}