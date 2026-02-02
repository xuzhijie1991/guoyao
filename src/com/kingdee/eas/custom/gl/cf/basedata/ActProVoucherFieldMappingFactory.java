package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class ActProVoucherFieldMappingFactory
{
    private ActProVoucherFieldMappingFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("6A4C1B41") ,com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping.class);
    }
    
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("6A4C1B41") ,com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("6A4C1B41"));
    }
    public static com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("6A4C1B41"));
    }
}