package com.kingdee.eas.custom.gl.dei.bizbill;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RedConfirmBillEntryFactory
{
    private RedConfirmBillEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("D9FBC244") ,com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("D9FBC244") ,com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("D9FBC244"));
    }
    public static com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBillEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("D9FBC244"));
    }
}