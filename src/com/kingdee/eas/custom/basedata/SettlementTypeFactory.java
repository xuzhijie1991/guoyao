package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SettlementTypeFactory
{
    private SettlementTypeFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.ISettlementType getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ISettlementType)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6784CB6B") ,com.kingdee.eas.custom.basedata.ISettlementType.class);
    }
    
    public static com.kingdee.eas.custom.basedata.ISettlementType getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ISettlementType)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6784CB6B") ,com.kingdee.eas.custom.basedata.ISettlementType.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.ISettlementType getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ISettlementType)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6784CB6B"));
    }
    public static com.kingdee.eas.custom.basedata.ISettlementType getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ISettlementType)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6784CB6B"));
    }
}