package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ArcVoucherCFFacadeFactory
{
    private ArcVoucherCFFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("9965EE00") ,com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("9965EE00") ,com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("9965EE00"));
    }
    public static com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("9965EE00"));
    }
}