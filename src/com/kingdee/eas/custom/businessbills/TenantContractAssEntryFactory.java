package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TenantContractAssEntryFactory
{
    private TenantContractAssEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractAssEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractAssEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("9C78EE94") ,com.kingdee.eas.custom.businessbills.ITenantContractAssEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.ITenantContractAssEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractAssEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("9C78EE94") ,com.kingdee.eas.custom.businessbills.ITenantContractAssEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractAssEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractAssEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("9C78EE94"));
    }
    public static com.kingdee.eas.custom.businessbills.ITenantContractAssEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.ITenantContractAssEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("9C78EE94"));
    }
}