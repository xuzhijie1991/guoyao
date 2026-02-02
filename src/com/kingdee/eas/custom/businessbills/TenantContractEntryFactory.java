package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TenantContractEntryFactory
{
    private TenantContractEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("052CCB2F") ,com.kingdee.eas.custom.businessbills.ITenantContractEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ITenantContractEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("052CCB2F") ,com.kingdee.eas.custom.businessbills.ITenantContractEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("052CCB2F"));
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("052CCB2F"));
    }
}