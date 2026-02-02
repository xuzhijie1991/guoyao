package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TenantContractCashEntryFactory
{
    private TenantContractCashEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractCashEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractCashEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("06CDC13C") ,com.kingdee.eas.custom.businessbills.ITenantContractCashEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ITenantContractCashEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractCashEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("06CDC13C") ,com.kingdee.eas.custom.businessbills.ITenantContractCashEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractCashEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractCashEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("06CDC13C"));
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractCashEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractCashEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("06CDC13C"));
    }
}