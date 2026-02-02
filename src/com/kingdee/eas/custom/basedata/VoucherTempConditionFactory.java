package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class VoucherTempConditionFactory
{
    private VoucherTempConditionFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.IVoucherTempCondition getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IVoucherTempCondition)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("D5DF9101") ,com.kingdee.eas.custom.basedata.IVoucherTempCondition.class);
    }
    
    public static com.kingdee.eas.custom.basedata.IVoucherTempCondition getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IVoucherTempCondition)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("D5DF9101") ,com.kingdee.eas.custom.basedata.IVoucherTempCondition.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.IVoucherTempCondition getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IVoucherTempCondition)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("D5DF9101"));
    }
    public static com.kingdee.eas.custom.basedata.IVoucherTempCondition getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.IVoucherTempCondition)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("D5DF9101"));
    }
}