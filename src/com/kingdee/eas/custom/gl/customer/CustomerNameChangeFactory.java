package com.kingdee.eas.custom.gl.customer;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CustomerNameChangeFactory
{
    private CustomerNameChangeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerNameChange getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerNameChange)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B663C6A5") ,com.kingdee.eas.custom.gl.customer.ICustomerNameChange.class);
    }
    
    public static com.kingdee.eas.custom.gl.customer.ICustomerNameChange getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerNameChange)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B663C6A5") ,com.kingdee.eas.custom.gl.customer.ICustomerNameChange.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerNameChange getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerNameChange)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B663C6A5"));
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerNameChange getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerNameChange)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B663C6A5"));
    }
}