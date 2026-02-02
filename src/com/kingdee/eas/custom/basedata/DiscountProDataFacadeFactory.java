package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DiscountProDataFacadeFactory
{
    private DiscountProDataFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IDiscountProDataFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDiscountProDataFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("896B6B48") ,com.kingdee.eas.custom.basedata.IDiscountProDataFacade.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IDiscountProDataFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDiscountProDataFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("896B6B48") ,com.kingdee.eas.custom.basedata.IDiscountProDataFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IDiscountProDataFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDiscountProDataFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("896B6B48"));
    }
    public static com.kingdee.eas.custom.basedata.IDiscountProDataFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDiscountProDataFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("896B6B48"));
    }
}