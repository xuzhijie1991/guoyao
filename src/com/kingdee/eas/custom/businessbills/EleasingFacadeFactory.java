package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class EleasingFacadeFactory
{
    private EleasingFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IEleasingFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IEleasingFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("CECC6086") ,com.kingdee.eas.custom.businessbills.IEleasingFacade.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IEleasingFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IEleasingFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("CECC6086") ,com.kingdee.eas.custom.businessbills.IEleasingFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IEleasingFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IEleasingFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("CECC6086"));
    }
    public static com.kingdee.eas.custom.businessbills.IEleasingFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IEleasingFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("CECC6086"));
    }
}