package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractPackageFactory
{
    private ContractPackageFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractPackage getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackage)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("CE7C144D") ,com.kingdee.eas.custom.bills.IContractPackage.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractPackage getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackage)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("CE7C144D") ,com.kingdee.eas.custom.bills.IContractPackage.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractPackage getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackage)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("CE7C144D"));
    }
    public static com.kingdee.eas.custom.bills.IContractPackage getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractPackage)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("CE7C144D"));
    }
}