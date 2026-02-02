package com.kingdee.eas.custom.gl.bizupdate.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizInteractLogHelperFacadeFactory
{
    private BizInteractLogHelperFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0F5712D5") ,com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0F5712D5") ,com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0F5712D5"));
    }
    public static com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLogHelperFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0F5712D5"));
    }
}