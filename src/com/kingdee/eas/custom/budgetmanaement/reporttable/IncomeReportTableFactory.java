package com.kingdee.eas.custom.budgetmanaement.reporttable;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.BOSObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.Context;

public class IncomeReportTableFactory
{
    private IncomeReportTableFactory()
    {
    }
    public static com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable getRemoteInstance() throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("E7242DA1") ,com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable.class);
    }
    
    public static com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("E7242DA1") ,com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable.class, objectCtx);
    }
    public static com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable getLocalInstance(Context ctx) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("E7242DA1"));
    }
    public static com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable getLocalInstance(String sessionID) throws BOSException
    {
        return (com.kingdee.eas.custom.budgetmanaement.reporttable.IIncomeReportTable)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("E7242DA1"));
    }
}