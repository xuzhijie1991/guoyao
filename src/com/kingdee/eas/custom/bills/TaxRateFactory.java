package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class TaxRateFactory
{
    private TaxRateFactory()
    {
    }
    public static com.kingdee.eas.custom.bills.ITaxRate getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.bills.ITaxRate)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("BB1F8DA4") ,com.kingdee.eas.custom.bills.ITaxRate.class);
    }
    
    public static com.kingdee.eas.custom.bills.ITaxRate getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.ITaxRate)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("BB1F8DA4") ,com.kingdee.eas.custom.bills.ITaxRate.class, objectCtx);
    }
    public static com.kingdee.eas.custom.bills.ITaxRate getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.ITaxRate)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("BB1F8DA4"));
    }
    public static com.kingdee.eas.custom.bills.ITaxRate getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.bills.ITaxRate)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("BB1F8DA4"));
    }
}