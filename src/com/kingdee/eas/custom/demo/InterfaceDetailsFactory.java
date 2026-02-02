package com.kingdee.eas.custom.demo;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InterfaceDetailsFactory
{
    private InterfaceDetailsFactory()
    {
    }
    public static com.kingdee.eas.custom.demo.IInterfaceDetails getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.demo.IInterfaceDetails)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("1B6AA949") ,com.kingdee.eas.custom.demo.IInterfaceDetails.class);
    }
    
    public static com.kingdee.eas.custom.demo.IInterfaceDetails getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.demo.IInterfaceDetails)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("1B6AA949") ,com.kingdee.eas.custom.demo.IInterfaceDetails.class, objectCtx);
    }
    public static com.kingdee.eas.custom.demo.IInterfaceDetails getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.demo.IInterfaceDetails)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("1B6AA949"));
    }
    public static com.kingdee.eas.custom.demo.IInterfaceDetails getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.demo.IInterfaceDetails)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("1B6AA949"));
    }
}