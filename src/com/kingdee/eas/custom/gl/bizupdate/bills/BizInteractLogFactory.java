package com.kingdee.eas.custom.gl.bizupdate.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizInteractLogFactory
{
    private BizInteractLogFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("435F184D") ,com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog.class);
    }
    
    public static com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("435F184D") ,com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("435F184D"));
    }
    public static com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("435F184D"));
    }
}