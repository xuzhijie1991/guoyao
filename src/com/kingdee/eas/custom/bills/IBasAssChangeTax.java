package com.kingdee.eas.custom.bills;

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

public interface IBasAssChangeTax extends ICoreBillBase
{
    public BasAssChangeTaxCollection getBasAssChangeTaxCollection() throws BOSException;
    public BasAssChangeTaxCollection getBasAssChangeTaxCollection(EntityViewInfo view) throws BOSException;
    public BasAssChangeTaxCollection getBasAssChangeTaxCollection(String oql) throws BOSException;
    public BasAssChangeTaxInfo getBasAssChangeTaxInfo(IObjectPK pk) throws BOSException, EASBizException;
    public BasAssChangeTaxInfo getBasAssChangeTaxInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public BasAssChangeTaxInfo getBasAssChangeTaxInfo(String oql) throws BOSException, EASBizException;
}