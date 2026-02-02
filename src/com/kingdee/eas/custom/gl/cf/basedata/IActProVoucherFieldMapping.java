package com.kingdee.eas.custom.gl.cf.basedata;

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

public interface IActProVoucherFieldMapping extends IDataBase
{
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(String oql) throws BOSException, EASBizException;
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection() throws BOSException;
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection(EntityViewInfo view) throws BOSException;
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection(String oql) throws BOSException;
}