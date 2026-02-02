package com.kingdee.eas.custom.gl.newfb.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class VoucherInterfaceLogFactory
{
    private VoucherInterfaceLogFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0D56703C") ,com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog.class);
    }
    
    public static com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0D56703C") ,com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0D56703C"));
    }
    public static com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.newfb.basedata.IVoucherInterfaceLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0D56703C"));
    }
}