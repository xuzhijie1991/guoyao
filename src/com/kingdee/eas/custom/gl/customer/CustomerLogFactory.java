package com.kingdee.eas.custom.gl.customer;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CustomerLogFactory
{
    private CustomerLogFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerLog getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerLog)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("F1FF29FA") ,com.kingdee.eas.custom.gl.customer.ICustomerLog.class);
    }
    
    public static com.kingdee.eas.custom.gl.customer.ICustomerLog getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerLog)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("F1FF29FA") ,com.kingdee.eas.custom.gl.customer.ICustomerLog.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerLog getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerLog)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("F1FF29FA"));
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerLog getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerLog)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("F1FF29FA"));
    }
}