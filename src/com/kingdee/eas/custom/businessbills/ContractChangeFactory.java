package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractChangeFactory
{
    private ContractChangeFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IContractChange getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChange)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E4FE9E89") ,com.kingdee.eas.custom.businessbills.IContractChange.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IContractChange getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChange)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E4FE9E89") ,com.kingdee.eas.custom.businessbills.IContractChange.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IContractChange getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChange)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E4FE9E89"));
    }
    public static com.kingdee.eas.custom.businessbills.IContractChange getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IContractChange)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E4FE9E89"));
    }
}