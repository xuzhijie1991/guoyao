package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TeamBankApplyFactory
{
    private TeamBankApplyFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.ITeamBankApply getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ITeamBankApply)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2B96DD2E") ,com.kingdee.eas.custom.gl.cf.ITeamBankApply.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.ITeamBankApply getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ITeamBankApply)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2B96DD2E") ,com.kingdee.eas.custom.gl.cf.ITeamBankApply.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.ITeamBankApply getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ITeamBankApply)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2B96DD2E"));
    }
    public static com.kingdee.eas.custom.gl.cf.ITeamBankApply getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.ITeamBankApply)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2B96DD2E"));
    }
}