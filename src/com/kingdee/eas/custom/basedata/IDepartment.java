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

public interface IDepartment extends IDataBase
{
    public DepartmentInfo getDepartmentInfo(IObjectPK pk) throws BOSException, EASBizException;
    public DepartmentInfo getDepartmentInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public DepartmentInfo getDepartmentInfo(String oql) throws BOSException, EASBizException;
    public DepartmentCollection getDepartmentCollection() throws BOSException;
    public DepartmentCollection getDepartmentCollection(EntityViewInfo view) throws BOSException;
    public DepartmentCollection getDepartmentCollection(String oql) throws BOSException;
}