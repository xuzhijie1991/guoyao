package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ExpenseTypeAccountMappingFactory
{
    private ExpenseTypeAccountMappingFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("DACF33EB") ,com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("DACF33EB") ,com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("DACF33EB"));
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountMapping)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("DACF33EB"));
    }
}