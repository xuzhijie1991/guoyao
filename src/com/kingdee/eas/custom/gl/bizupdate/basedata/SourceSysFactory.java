package com.kingdee.eas.custom.gl.bizupdate.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SourceSysFactory
{
    private SourceSysFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("317529D5") ,com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys.class);
    }
    
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("317529D5") ,com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("317529D5"));
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("317529D5"));
    }
}