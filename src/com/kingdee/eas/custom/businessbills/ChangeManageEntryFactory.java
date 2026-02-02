package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ChangeManageEntryFactory
{
    private ChangeManageEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("82902FB6") ,com.kingdee.eas.custom.businessbills.IChangeManageEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IChangeManageEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("82902FB6") ,com.kingdee.eas.custom.businessbills.IChangeManageEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("82902FB6"));
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("82902FB6"));
    }
}