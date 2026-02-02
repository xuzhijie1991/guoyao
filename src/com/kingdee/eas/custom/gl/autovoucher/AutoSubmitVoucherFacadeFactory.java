package com.kingdee.eas.custom.gl.autovoucher;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class AutoSubmitVoucherFacadeFactory
{
    private AutoSubmitVoucherFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("31642334") ,com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("31642334") ,com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("31642334"));
    }
    public static com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.IAutoSubmitVoucherFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("31642334"));
    }
}