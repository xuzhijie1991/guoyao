package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CostMapEntryFactory
{
    private CostMapEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.ICostMapEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ICostMapEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("CEC5E048") ,com.kingdee.eas.custom.gl.ebd.ICostMapEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.ICostMapEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ICostMapEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("CEC5E048") ,com.kingdee.eas.custom.gl.ebd.ICostMapEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.ICostMapEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ICostMapEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("CEC5E048"));
    }
    public static com.kingdee.eas.custom.gl.ebd.ICostMapEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ICostMapEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("CEC5E048"));
    }
}