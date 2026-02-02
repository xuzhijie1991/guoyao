package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import java.util.Map;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public interface IReceiptPrintingBill extends ICoreBillBase
{
    public ReceiptPrintingBillCollection getReceiptPrintingBillCollection() throws BOSException;
    public ReceiptPrintingBillCollection getReceiptPrintingBillCollection(EntityViewInfo view) throws BOSException;
    public ReceiptPrintingBillCollection getReceiptPrintingBillCollection(String oql) throws BOSException;
    public ReceiptPrintingBillInfo getReceiptPrintingBillInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ReceiptPrintingBillInfo getReceiptPrintingBillInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ReceiptPrintingBillInfo getReceiptPrintingBillInfo(String oql) throws BOSException, EASBizException;
    public void afterPrint(ReceiptPrintingBillInfo model) throws BOSException;
    public Map foundDownUrl(Map map) throws BOSException;
}