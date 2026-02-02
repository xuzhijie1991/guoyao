package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TradingAndcounteractFactory
{
    private TradingAndcounteractFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E48CBA71") ,com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E48CBA71") ,com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E48CBA71"));
    }
    public static com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.ITradingAndcounteract)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E48CBA71"));
    }
}