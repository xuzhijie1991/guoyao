package com.kingdee.eas.custom.gl.dei.tool;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CommonUtilFacadeFactory
{
    private CommonUtilFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("40073CB3") ,com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("40073CB3") ,com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("40073CB3"));
    }
    public static com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("40073CB3"));
    }
}