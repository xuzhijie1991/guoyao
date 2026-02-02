package com.kingdee.eas.custom.gl.autovoucher;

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

public interface IVoucherThreadRecords extends IDataBase
{
    public VoucherThreadRecordsInfo getVoucherThreadRecordsInfo(IObjectPK pk) throws BOSException, EASBizException;
    public VoucherThreadRecordsInfo getVoucherThreadRecordsInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public VoucherThreadRecordsInfo getVoucherThreadRecordsInfo(String oql) throws BOSException, EASBizException;
    public VoucherThreadRecordsCollection getVoucherThreadRecordsCollection() throws BOSException;
    public VoucherThreadRecordsCollection getVoucherThreadRecordsCollection(EntityViewInfo view) throws BOSException;
    public VoucherThreadRecordsCollection getVoucherThreadRecordsCollection(String oql) throws BOSException;
}