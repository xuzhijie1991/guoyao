package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class Invoice4EleasingFacadeFactory
{
    private Invoice4EleasingFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2FAB29BB") ,com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2FAB29BB") ,com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2FAB29BB"));
    }
    public static com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2FAB29BB"));
    }
}