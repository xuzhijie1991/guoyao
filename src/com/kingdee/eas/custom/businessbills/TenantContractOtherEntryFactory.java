package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TenantContractOtherEntryFactory
{
    private TenantContractOtherEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("7C95EEA5") ,com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("7C95EEA5") ,com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("7C95EEA5"));
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractOtherEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("7C95EEA5"));
    }
}