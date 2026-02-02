package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TenantContractRevCalEntryFactory
{
    private TenantContractRevCalEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("915D1404") ,com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("915D1404") ,com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("915D1404"));
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("915D1404"));
    }
}