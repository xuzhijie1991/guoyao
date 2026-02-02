package com.kingdee.eas.custom.gl.bizupdate.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class SourceSysSourceSysEntryFactory
{
    private SourceSysSourceSysEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("CE80B015") ,com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("CE80B015") ,com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("CE80B015"));
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSysSourceSysEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("CE80B015"));
    }
}