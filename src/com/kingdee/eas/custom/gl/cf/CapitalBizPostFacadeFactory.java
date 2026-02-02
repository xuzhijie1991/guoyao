package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CapitalBizPostFacadeFactory
{
    private CapitalBizPostFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("CD72B3AC") ,com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("CD72B3AC") ,com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("CD72B3AC"));
    }
    public static com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("CD72B3AC"));
    }
}