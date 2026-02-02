package com.kingdee.eas.custom.gl.oaextends.basedata;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class InvoiceTypeOAConfigFactory
{
    private InvoiceTypeOAConfigFactory()
    {
    }
    public static com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("71E8D893") ,com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig.class);
    }
    
    public static com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("71E8D893") ,com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig.class, objectCtx);
    }
    public static com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("71E8D893"));
    }
    public static com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.gl.oaextends.basedata.IInvoiceTypeOAConfig)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("71E8D893"));
    }
}