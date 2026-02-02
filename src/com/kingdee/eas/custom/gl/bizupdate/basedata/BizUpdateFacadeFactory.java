package com.kingdee.eas.custom.gl.bizupdate.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class BizUpdateFacadeFactory
{
    private BizUpdateFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("37798659") ,com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("37798659") ,com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("37798659"));
    }
    public static com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.IBizUpdateFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("37798659"));
    }
}