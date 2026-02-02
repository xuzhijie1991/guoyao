package com.kingdee.eas.custom.demo;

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

public interface IInterfaceDetails extends IDataBase
{
    public InterfaceDetailsInfo getInterfaceDetailsInfo(IObjectPK pk) throws BOSException, EASBizException;
    public InterfaceDetailsInfo getInterfaceDetailsInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public InterfaceDetailsInfo getInterfaceDetailsInfo(String oql) throws BOSException, EASBizException;
    public InterfaceDetailsCollection getInterfaceDetailsCollection() throws BOSException;
    public InterfaceDetailsCollection getInterfaceDetailsCollection(EntityViewInfo view) throws BOSException;
    public InterfaceDetailsCollection getInterfaceDetailsCollection(String oql) throws BOSException;
}