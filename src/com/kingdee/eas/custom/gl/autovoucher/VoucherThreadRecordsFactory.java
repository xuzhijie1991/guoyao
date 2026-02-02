package com.kingdee.eas.custom.gl.autovoucher;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class VoucherThreadRecordsFactory
{
    private VoucherThreadRecordsFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("4DB623F7") ,com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords.class);
    }
    
    public static com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("4DB623F7") ,com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("4DB623F7"));
    }
    public static com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("4DB623F7"));
    }
}