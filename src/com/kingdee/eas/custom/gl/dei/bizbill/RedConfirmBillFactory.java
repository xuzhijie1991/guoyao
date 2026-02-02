package com.kingdee.eas.custom.gl.dei.bizbill;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RedConfirmBillFactory
{
    private RedConfirmBillFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("981A66CE") ,com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill.class);
    }
    
    public static com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("981A66CE") ,com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("981A66CE"));
    }
    public static com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.IRedConfirmBill)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("981A66CE"));
    }
}