package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ProvisionRatioFactory
{
    private ProvisionRatioFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IProvisionRatio getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IProvisionRatio)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("9065FF9E") ,com.kingdee.eas.custom.basedata.IProvisionRatio.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IProvisionRatio getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IProvisionRatio)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("9065FF9E") ,com.kingdee.eas.custom.basedata.IProvisionRatio.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IProvisionRatio getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IProvisionRatio)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("9065FF9E"));
    }
    public static com.kingdee.eas.custom.basedata.IProvisionRatio getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IProvisionRatio)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("9065FF9E"));
    }
}