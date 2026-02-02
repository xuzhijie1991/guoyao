package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractPackageRentCountFactory
{
    private ContractPackageRentCountFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractPackageRentCount getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackageRentCount)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F277B389") ,com.kingdee.eas.custom.bills.IContractPackageRentCount.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractPackageRentCount getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackageRentCount)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F277B389") ,com.kingdee.eas.custom.bills.IContractPackageRentCount.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractPackageRentCount getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackageRentCount)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F277B389"));
    }
    public static com.kingdee.eas.custom.bills.IContractPackageRentCount getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackageRentCount)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F277B389"));
    }
}