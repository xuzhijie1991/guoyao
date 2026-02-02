package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ReverseAndMergePeriodFactory
{
    private ReverseAndMergePeriodFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("310692FC") ,com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("310692FC") ,com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("310692FC"));
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IReverseAndMergePeriod)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("310692FC"));
    }
}