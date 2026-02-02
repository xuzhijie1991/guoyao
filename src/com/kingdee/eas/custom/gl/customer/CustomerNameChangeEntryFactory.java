package com.kingdee.eas.custom.gl.customer;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CustomerNameChangeEntryFactory
{
    private CustomerNameChangeEntryFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("CC97B0CD") ,com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry.class);
    }
    
    public static com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("CC97B0CD") ,com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("CC97B0CD"));
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerNameChangeEntry)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("CC97B0CD"));
    }
}