package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InterestCalLogEntryFactory
{
    private InterestCalLogEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6C1C40B0") ,com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6C1C40B0") ,com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6C1C40B0"));
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLogEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6C1C40B0"));
    }
}