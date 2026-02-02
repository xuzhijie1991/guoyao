package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AppendTaxFactory
{
    private AppendTaxFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IAppendTax getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IAppendTax)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("187B6DC9") ,com.kingdee.eas.custom.basedata.IAppendTax.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IAppendTax getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IAppendTax)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("187B6DC9") ,com.kingdee.eas.custom.basedata.IAppendTax.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IAppendTax getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IAppendTax)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("187B6DC9"));
    }
    public static com.kingdee.eas.custom.basedata.IAppendTax getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IAppendTax)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("187B6DC9"));
    }
}