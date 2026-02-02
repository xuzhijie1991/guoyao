package com.kingdee.eas.custom.gl.customer;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CustomerPostFacadeFactory
{
    private CustomerPostFacadeFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerPostFacade getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerPostFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("4835DDE4") ,com.kingdee.eas.custom.gl.customer.ICustomerPostFacade.class);
    }
    
    public static com.kingdee.eas.custom.gl.customer.ICustomerPostFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerPostFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("4835DDE4") ,com.kingdee.eas.custom.gl.customer.ICustomerPostFacade.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerPostFacade getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerPostFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("4835DDE4"));
    }
    public static com.kingdee.eas.custom.gl.customer.ICustomerPostFacade getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.customer.ICustomerPostFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("4835DDE4"));
    }
}