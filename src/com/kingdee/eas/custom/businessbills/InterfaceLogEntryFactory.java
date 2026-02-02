package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InterfaceLogEntryFactory
{
    private InterfaceLogEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IInterfaceLogEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IInterfaceLogEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("2AF21F60") ,com.kingdee.eas.custom.businessbills.IInterfaceLogEntry.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IInterfaceLogEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IInterfaceLogEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("2AF21F60") ,com.kingdee.eas.custom.businessbills.IInterfaceLogEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IInterfaceLogEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IInterfaceLogEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("2AF21F60"));
    }
    public static com.kingdee.eas.custom.businessbills.IInterfaceLogEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IInterfaceLogEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("2AF21F60"));
    }
}