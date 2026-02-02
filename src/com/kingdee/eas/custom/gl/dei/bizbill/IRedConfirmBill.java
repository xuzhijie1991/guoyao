package com.kingdee.eas.custom.gl.dei.bizbill;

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
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface IRedConfirmBill extends ICoreBillBase
{
    public RedConfirmBillCollection getRedConfirmBillCollection() throws BOSException;
    public RedConfirmBillCollection getRedConfirmBillCollection(EntityViewInfo view) throws BOSException;
    public RedConfirmBillCollection getRedConfirmBillCollection(String oql) throws BOSException;
    public RedConfirmBillInfo getRedConfirmBillInfo(IObjectPK pk) throws BOSException, EASBizException;
    public RedConfirmBillInfo getRedConfirmBillInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public RedConfirmBillInfo getRedConfirmBillInfo(String oql) throws BOSException, EASBizException;
}