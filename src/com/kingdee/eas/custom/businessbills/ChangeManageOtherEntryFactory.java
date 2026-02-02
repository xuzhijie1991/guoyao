package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ChangeManageOtherEntryFactory
{
    private ChangeManageOtherEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("700F467E") ,com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("700F467E") ,com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("700F467E"));
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageOtherEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("700F467E"));
    }
}