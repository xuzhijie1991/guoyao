package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class RepayCapitalAndInterestFactory
{
    private RepayCapitalAndInterestFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2866B747") ,com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2866B747") ,com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2866B747"));
    }
    public static com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.IRepayCapitalAndInterest)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2866B747"));
    }
}