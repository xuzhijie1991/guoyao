package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ExpenseTypeAccountMappingBillTypeEntryFactory
{
    private ExpenseTypeAccountMappingBillTypeEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0D6582E6") ,com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0D6582E6") ,com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0D6582E6"));
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingBillTypeEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0D6582E6"));
    }
}