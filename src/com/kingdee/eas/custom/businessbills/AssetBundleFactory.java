package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AssetBundleFactory
{
    private AssetBundleFactory()
    {
    }
    public static com.kingdee.eas.custom.businessbills.IAssetBundle getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAssetBundle)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F6B719CB") ,com.kingdee.eas.custom.businessbills.IAssetBundle.class);
    }
    
    public static com.kingdee.eas.custom.businessbills.IAssetBundle getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAssetBundle)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F6B719CB") ,com.kingdee.eas.custom.businessbills.IAssetBundle.class, objectCtx);
    }
    public static com.kingdee.eas.custom.businessbills.IAssetBundle getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAssetBundle)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F6B719CB"));
    }
    public static com.kingdee.eas.custom.businessbills.IAssetBundle getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.businessbills.IAssetBundle)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F6B719CB"));
    }
}