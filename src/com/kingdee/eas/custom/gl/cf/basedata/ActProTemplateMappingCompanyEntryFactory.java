package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ActProTemplateMappingCompanyEntryFactory
{
    private ActProTemplateMappingCompanyEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("1283EB08") ,com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("1283EB08") ,com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("1283EB08"));
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompanyEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("1283EB08"));
    }
}