package com.kingdee.eas.custom.gl.dei.bizbill;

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

public interface IRedConfirmBillEntry extends ICoreBillEntryBase
{
    public RedConfirmBillEntryInfo getRedConfirmBillEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public RedConfirmBillEntryInfo getRedConfirmBillEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public RedConfirmBillEntryInfo getRedConfirmBillEntryInfo(String oql) throws BOSException, EASBizException;
    public RedConfirmBillEntryCollection getRedConfirmBillEntryCollection() throws BOSException;
    public RedConfirmBillEntryCollection getRedConfirmBillEntryCollection(EntityViewInfo view) throws BOSException;
    public RedConfirmBillEntryCollection getRedConfirmBillEntryCollection(String oql) throws BOSException;
}