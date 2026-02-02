package com.kingdee.eas.custom.gl.autovoucher;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CreatorAutoSumitConfigFactory
{
    private CreatorAutoSumitConfigFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B0BCFC8A") ,com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig.class);
    }
    
    public static com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B0BCFC8A") ,com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B0BCFC8A"));
    }
    public static com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B0BCFC8A"));
    }
}