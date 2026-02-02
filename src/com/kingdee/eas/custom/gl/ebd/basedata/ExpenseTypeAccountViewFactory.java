package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ExpenseTypeAccountViewFactory
{
    private ExpenseTypeAccountViewFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("02DE3CA8") ,com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView.class);
    }
    
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("02DE3CA8") ,com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("02DE3CA8"));
    }
    public static com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.IExpenseTypeAccountView)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("02DE3CA8"));
    }
}