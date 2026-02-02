package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SingleBankApplyFactory
{
    private SingleBankApplyFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.ISingleBankApply getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ISingleBankApply)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B2E55963") ,com.kingdee.eas.custom.gl.cf.ISingleBankApply.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.ISingleBankApply getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ISingleBankApply)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B2E55963") ,com.kingdee.eas.custom.gl.cf.ISingleBankApply.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.ISingleBankApply getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ISingleBankApply)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B2E55963"));
    }
    public static com.kingdee.eas.custom.gl.cf.ISingleBankApply getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ISingleBankApply)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B2E55963"));
    }
}