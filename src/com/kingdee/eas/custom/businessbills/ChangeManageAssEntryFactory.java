package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ChangeManageAssEntryFactory
{
    private ChangeManageAssEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageAssEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageAssEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2DE868AD") ,com.kingdee.eas.custom.businessbills.IChangeManageAssEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IChangeManageAssEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageAssEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2DE868AD") ,com.kingdee.eas.custom.businessbills.IChangeManageAssEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageAssEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageAssEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2DE868AD"));
    }
    public static com.kingdee.eas.custom.businessbills.IChangeManageAssEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IChangeManageAssEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2DE868AD"));
    }
}