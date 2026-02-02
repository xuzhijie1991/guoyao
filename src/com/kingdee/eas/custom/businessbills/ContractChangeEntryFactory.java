package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractChangeEntryFactory
{
    private ContractChangeEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IContractChangeEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChangeEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("153C2769") ,com.kingdee.eas.custom.businessbills.IContractChangeEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IContractChangeEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChangeEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("153C2769") ,com.kingdee.eas.custom.businessbills.IContractChangeEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IContractChangeEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChangeEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("153C2769"));
    }
    public static com.kingdee.eas.custom.businessbills.IContractChangeEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChangeEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("153C2769"));
    }
}