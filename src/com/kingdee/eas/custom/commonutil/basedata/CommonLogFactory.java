package com.kingdee.eas.custom.commonutil.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CommonLogFactory
{
    private CommonLogFactory()
    {
    }
    public static com.kingdee.eas.custom.commonutil.basedata.ICommonLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.basedata.ICommonLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("BF5404A2") ,com.kingdee.eas.custom.commonutil.basedata.ICommonLog.class);
    }
    
    public static com.kingdee.eas.custom.commonutil.basedata.ICommonLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.basedata.ICommonLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("BF5404A2") ,com.kingdee.eas.custom.commonutil.basedata.ICommonLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.commonutil.basedata.ICommonLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.basedata.ICommonLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("BF5404A2"));
    }
    public static com.kingdee.eas.custom.commonutil.basedata.ICommonLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.commonutil.basedata.ICommonLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("BF5404A2"));
    }
}