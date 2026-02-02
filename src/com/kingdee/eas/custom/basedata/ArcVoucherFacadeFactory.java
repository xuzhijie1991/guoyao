package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ArcVoucherFacadeFactory
{
    private ArcVoucherFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IArcVoucherFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IArcVoucherFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("C7A93D1E") ,com.kingdee.eas.custom.basedata.IArcVoucherFacade.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IArcVoucherFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IArcVoucherFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("C7A93D1E") ,com.kingdee.eas.custom.basedata.IArcVoucherFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IArcVoucherFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IArcVoucherFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("C7A93D1E"));
    }
    public static com.kingdee.eas.custom.basedata.IArcVoucherFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IArcVoucherFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("C7A93D1E"));
    }
}