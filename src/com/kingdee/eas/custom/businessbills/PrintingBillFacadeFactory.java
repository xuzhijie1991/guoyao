package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PrintingBillFacadeFactory
{
    private PrintingBillFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IPrintingBillFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IPrintingBillFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B217CB30") ,com.kingdee.eas.custom.businessbills.IPrintingBillFacade.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IPrintingBillFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IPrintingBillFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B217CB30") ,com.kingdee.eas.custom.businessbills.IPrintingBillFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IPrintingBillFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IPrintingBillFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B217CB30"));
    }
    public static com.kingdee.eas.custom.businessbills.IPrintingBillFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IPrintingBillFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B217CB30"));
    }
}