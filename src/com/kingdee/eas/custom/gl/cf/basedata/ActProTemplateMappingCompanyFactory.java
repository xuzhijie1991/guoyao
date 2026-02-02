package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ActProTemplateMappingCompanyFactory
{
    private ActProTemplateMappingCompanyFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0E04D38A") ,com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0E04D38A") ,com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0E04D38A"));
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProTemplateMappingCompany)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0E04D38A"));
    }
}