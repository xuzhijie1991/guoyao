package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InterestCalLogFactory
{
    private InterestCalLogFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("072794E2") ,com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog.class);
    }
    
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("072794E2") ,com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("072794E2"));
    }
    public static com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.IInterestCalLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("072794E2"));
    }
}