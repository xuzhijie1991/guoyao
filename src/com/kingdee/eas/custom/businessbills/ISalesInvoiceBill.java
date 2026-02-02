package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface ISalesInvoiceBill extends IDataBase
{
    public SalesInvoiceBillInfo getSalesInvoiceBillInfo(IObjectPK pk) throws BOSException, EASBizException;
    public SalesInvoiceBillInfo getSalesInvoiceBillInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public SalesInvoiceBillInfo getSalesInvoiceBillInfo(String oql) throws BOSException, EASBizException;
    public SalesInvoiceBillCollection getSalesInvoiceBillCollection() throws BOSException;
    public SalesInvoiceBillCollection getSalesInvoiceBillCollection(EntityViewInfo view) throws BOSException;
    public SalesInvoiceBillCollection getSalesInvoiceBillCollection(String oql) throws BOSException;
}