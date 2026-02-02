package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PayComfirmFactory
{
    private PayComfirmFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPayComfirm getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPayComfirm)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("51A5105E") ,com.kingdee.eas.custom.bills.IPayComfirm.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPayComfirm getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPayComfirm)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("51A5105E") ,com.kingdee.eas.custom.bills.IPayComfirm.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPayComfirm getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPayComfirm)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("51A5105E"));
    }
    public static com.kingdee.eas.custom.bills.IPayComfirm getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPayComfirm)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("51A5105E"));
    }
}