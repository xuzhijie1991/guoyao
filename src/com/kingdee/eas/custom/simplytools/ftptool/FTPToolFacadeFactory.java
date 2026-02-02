package com.kingdee.eas.custom.simplytools.ftptool;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class FTPToolFacadeFactory
{
    private FTPToolFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("9C0A4FEF") ,com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade.class);
    }
    
    public static com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("9C0A4FEF") ,com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("9C0A4FEF"));
    }
    public static com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.simplytools.ftptool.IFTPToolFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("9C0A4FEF"));
    }
}