package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ExpenseTypeAccountViewFactory
{
    private ExpenseTypeAccountViewFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F68A2205") ,com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F68A2205") ,com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F68A2205"));
    }
    public static com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.IExpenseTypeAccountView)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F68A2205"));
    }
}