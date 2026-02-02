package com.kingdee.eas.custom.basedata;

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

public interface IPrefabricatedCertMapping extends IDataBase
{
    public PrefabricatedCertMappingInfo getPrefabricatedCertMappingInfo(IObjectPK pk) throws BOSException, EASBizException;
    public PrefabricatedCertMappingInfo getPrefabricatedCertMappingInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public PrefabricatedCertMappingInfo getPrefabricatedCertMappingInfo(String oql) throws BOSException, EASBizException;
    public PrefabricatedCertMappingCollection getPrefabricatedCertMappingCollection() throws BOSException;
    public PrefabricatedCertMappingCollection getPrefabricatedCertMappingCollection(EntityViewInfo view) throws BOSException;
    public PrefabricatedCertMappingCollection getPrefabricatedCertMappingCollection(String oql) throws BOSException;
}