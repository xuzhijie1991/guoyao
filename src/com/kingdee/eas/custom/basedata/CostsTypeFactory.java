package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CostsTypeFactory
{
    private CostsTypeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.ICostsType getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostsType)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("91AE3E38") ,com.kingdee.eas.custom.basedata.ICostsType.class);
    }
    
    public static com.kingdee.eas.custom.basedata.ICostsType getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostsType)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("91AE3E38") ,com.kingdee.eas.custom.basedata.ICostsType.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.ICostsType getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostsType)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("91AE3E38"));
    }
    public static com.kingdee.eas.custom.basedata.ICostsType getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostsType)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("91AE3E38"));
    }
}