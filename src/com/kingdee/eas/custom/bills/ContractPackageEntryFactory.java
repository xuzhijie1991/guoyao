package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractPackageEntryFactory
{
    private ContractPackageEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractPackageEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackageEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("8755AC25") ,com.kingdee.eas.custom.bills.IContractPackageEntry.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractPackageEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackageEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("8755AC25") ,com.kingdee.eas.custom.bills.IContractPackageEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractPackageEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackageEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("8755AC25"));
    }
    public static com.kingdee.eas.custom.bills.IContractPackageEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackageEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("8755AC25"));
    }
}