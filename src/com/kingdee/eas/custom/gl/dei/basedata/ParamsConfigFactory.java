package com.kingdee.eas.custom.gl.dei.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ParamsConfigFactory
{
    private ParamsConfigFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F8F32911") ,com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig.class);
    }
    
    public static com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F8F32911") ,com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F8F32911"));
    }
    public static com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.basedata.IParamsConfig)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F8F32911"));
    }
}