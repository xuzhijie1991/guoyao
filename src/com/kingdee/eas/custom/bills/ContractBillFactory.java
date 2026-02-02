package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ContractBillFactory
{
    private ContractBillFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.IContractBill getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractBill)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("D74F9960") ,com.kingdee.eas.custom.bills.IContractBill.class);
    }
    
    public static com.kingdee.eas.custom.bills.IContractBill getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractBill)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("D74F9960") ,com.kingdee.eas.custom.bills.IContractBill.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.IContractBill getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractBill)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("D74F9960"));
    }
    public static com.kingdee.eas.custom.bills.IContractBill getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.IContractBill)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("D74F9960"));
    }
}