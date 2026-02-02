package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class DepartmentFactory
{
    private DepartmentFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IDepartment getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDepartment)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("A90532BA") ,com.kingdee.eas.custom.basedata.IDepartment.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IDepartment getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDepartment)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("A90532BA") ,com.kingdee.eas.custom.basedata.IDepartment.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IDepartment getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDepartment)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("A90532BA"));
    }
    public static com.kingdee.eas.custom.basedata.IDepartment getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IDepartment)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("A90532BA"));
    }
}