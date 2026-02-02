package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class EleasingCodeBizPksEntryFactory
{
    private EleasingCodeBizPksEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("836382C8") ,com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("836382C8") ,com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("836382C8"));
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPksEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("836382C8"));
    }
}