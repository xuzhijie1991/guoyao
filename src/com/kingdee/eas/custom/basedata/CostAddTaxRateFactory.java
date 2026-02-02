package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class CostAddTaxRateFactory
{
    private CostAddTaxRateFactory()
    {
    }
    public static com.kingdee.eas.custom.basedata.ICostAddTaxRate getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostAddTaxRate)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("B64DF65F") ,com.kingdee.eas.custom.basedata.ICostAddTaxRate.class);
    }
    
    public static com.kingdee.eas.custom.basedata.ICostAddTaxRate getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostAddTaxRate)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("B64DF65F") ,com.kingdee.eas.custom.basedata.ICostAddTaxRate.class, objectCtx);
    }
    public static com.kingdee.eas.custom.basedata.ICostAddTaxRate getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostAddTaxRate)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("B64DF65F"));
    }
    public static com.kingdee.eas.custom.basedata.ICostAddTaxRate getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.basedata.ICostAddTaxRate)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("B64DF65F"));
    }
}