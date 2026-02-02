package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InterfaceLogFactory
{
    private InterfaceLogFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IInterfaceLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IInterfaceLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("A76D4832") ,com.kingdee.eas.custom.businessbills.IInterfaceLog.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IInterfaceLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IInterfaceLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("A76D4832") ,com.kingdee.eas.custom.businessbills.IInterfaceLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IInterfaceLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IInterfaceLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("A76D4832"));
    }
    public static com.kingdee.eas.custom.businessbills.IInterfaceLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IInterfaceLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("A76D4832"));
    }
}