package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface IReceiptManagementEntry extends ICoreBillEntryBase
{
    public ReceiptManagementEntryInfo getReceiptManagementEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ReceiptManagementEntryInfo getReceiptManagementEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ReceiptManagementEntryInfo getReceiptManagementEntryInfo(String oql) throws BOSException, EASBizException;
    public ReceiptManagementEntryCollection getReceiptManagementEntryCollection() throws BOSException;
    public ReceiptManagementEntryCollection getReceiptManagementEntryCollection(EntityViewInfo view) throws BOSException;
    public ReceiptManagementEntryCollection getReceiptManagementEntryCollection(String oql) throws BOSException;
}