package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AppendTaxEntryFactory
{
    private AppendTaxEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IAppendTaxEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IAppendTaxEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("579EE029") ,com.kingdee.eas.custom.basedata.IAppendTaxEntry.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IAppendTaxEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IAppendTaxEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("579EE029") ,com.kingdee.eas.custom.basedata.IAppendTaxEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IAppendTaxEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IAppendTaxEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("579EE029"));
    }
    public static com.kingdee.eas.custom.basedata.IAppendTaxEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IAppendTaxEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("579EE029"));
    }
}