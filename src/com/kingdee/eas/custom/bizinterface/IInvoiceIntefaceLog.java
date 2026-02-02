package com.kingdee.eas.custom.bizinterface;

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

public interface IInvoiceIntefaceLog extends IDataBase
{
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(IObjectPK pk) throws BOSException, EASBizException;
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(String oql) throws BOSException, EASBizException;
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection() throws BOSException;
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection(EntityViewInfo view) throws BOSException;
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection(String oql) throws BOSException;
    public String readDateFromFileByJsonCashUtil(String dyncFolder, String dyncFileName, String characterCode) throws BOSException, EASBizException;
    public void callEleasingInterfaceRes(String requestDateJsonStr) throws BOSException, EASBizException;
}