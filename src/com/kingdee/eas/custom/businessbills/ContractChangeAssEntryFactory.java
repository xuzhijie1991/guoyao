package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractChangeAssEntryFactory
{
    private ContractChangeAssEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IContractChangeAssEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChangeAssEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("87F6701A") ,com.kingdee.eas.custom.businessbills.IContractChangeAssEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IContractChangeAssEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChangeAssEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("87F6701A") ,com.kingdee.eas.custom.businessbills.IContractChangeAssEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IContractChangeAssEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChangeAssEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("87F6701A"));
    }
    public static com.kingdee.eas.custom.businessbills.IContractChangeAssEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChangeAssEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("87F6701A"));
    }
}