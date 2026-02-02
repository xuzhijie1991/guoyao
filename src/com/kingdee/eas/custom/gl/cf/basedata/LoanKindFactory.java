package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class LoanKindFactory
{
    private LoanKindFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.ILoanKind getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.ILoanKind)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("BD313DAA") ,com.kingdee.eas.custom.gl.cf.basedata.ILoanKind.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.basedata.ILoanKind getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.ILoanKind)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("BD313DAA") ,com.kingdee.eas.custom.gl.cf.basedata.ILoanKind.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.ILoanKind getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.ILoanKind)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("BD313DAA"));
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.ILoanKind getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.ILoanKind)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("BD313DAA"));
    }
}