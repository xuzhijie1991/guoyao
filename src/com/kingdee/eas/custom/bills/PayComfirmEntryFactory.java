package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class PayComfirmEntryFactory
{
    private PayComfirmEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IPayComfirmEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPayComfirmEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("DF6C92B4") ,com.kingdee.eas.custom.bills.IPayComfirmEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IPayComfirmEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPayComfirmEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("DF6C92B4") ,com.kingdee.eas.custom.bills.IPayComfirmEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IPayComfirmEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPayComfirmEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("DF6C92B4"));
    }
    public static com.kingdee.eas.custom.bills.IPayComfirmEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IPayComfirmEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("DF6C92B4"));
    }
}