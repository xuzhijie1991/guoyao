package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ExpenseTypeAccountMappingEntryFactory
{
    private ExpenseTypeAccountMappingEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2ABB9F47") ,com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2ABB9F47") ,com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2ABB9F47"));
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMappingEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2ABB9F47"));
    }
}