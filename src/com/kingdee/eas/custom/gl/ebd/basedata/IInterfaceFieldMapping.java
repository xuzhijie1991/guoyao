package com.kingdee.eas.custom.gl.ebd.basedata;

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

public interface IInterfaceFieldMapping extends IDataBase
{
    public InterfaceFieldMappingInfo getInterfaceFieldMappingInfo(IObjectPK pk) throws BOSException, EASBizException;
    public InterfaceFieldMappingInfo getInterfaceFieldMappingInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public InterfaceFieldMappingInfo getInterfaceFieldMappingInfo(String oql) throws BOSException, EASBizException;
    public InterfaceFieldMappingCollection getInterfaceFieldMappingCollection() throws BOSException;
    public InterfaceFieldMappingCollection getInterfaceFieldMappingCollection(EntityViewInfo view) throws BOSException;
    public InterfaceFieldMappingCollection getInterfaceFieldMappingCollection(String oql) throws BOSException;
}