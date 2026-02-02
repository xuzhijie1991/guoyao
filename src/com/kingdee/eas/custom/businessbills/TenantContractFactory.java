package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TenantContractFactory
{
    private TenantContractFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContract getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContract)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("FBFC3703") ,com.kingdee.eas.custom.businessbills.ITenantContract.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ITenantContract getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContract)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("FBFC3703") ,com.kingdee.eas.custom.businessbills.ITenantContract.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContract getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContract)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("FBFC3703"));
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContract getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContract)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("FBFC3703"));
    }
}