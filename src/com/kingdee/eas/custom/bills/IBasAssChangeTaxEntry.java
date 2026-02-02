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

public interface IBasAssChangeTaxEntry extends ICoreBillEntryBase
{
    public BasAssChangeTaxEntryInfo getBasAssChangeTaxEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public BasAssChangeTaxEntryInfo getBasAssChangeTaxEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public BasAssChangeTaxEntryInfo getBasAssChangeTaxEntryInfo(String oql) throws BOSException, EASBizException;
    public BasAssChangeTaxEntryCollection getBasAssChangeTaxEntryCollection() throws BOSException;
    public BasAssChangeTaxEntryCollection getBasAssChangeTaxEntryCollection(EntityViewInfo view) throws BOSException;
    public BasAssChangeTaxEntryCollection getBasAssChangeTaxEntryCollection(String oql) throws BOSException;
}