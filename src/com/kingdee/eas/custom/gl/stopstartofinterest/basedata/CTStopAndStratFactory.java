package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CTStopAndStratFactory
{
    private CTStopAndStratFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("70697822") ,com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat.class);
    }
    
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("70697822") ,com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("70697822"));
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.ICTStopAndStrat)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("70697822"));
    }
}