package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class EleasingCodeBizPksFactory
{
    private EleasingCodeBizPksFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E23563CA") ,com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E23563CA") ,com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E23563CA"));
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E23563CA"));
    }
}