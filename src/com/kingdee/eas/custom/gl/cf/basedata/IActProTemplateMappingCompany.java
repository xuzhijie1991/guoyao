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

public interface IActProTemplateMappingCompany extends IDataBase
{
    public ActProTemplateMappingCompanyInfo getActProTemplateMappingCompanyInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ActProTemplateMappingCompanyInfo getActProTemplateMappingCompanyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ActProTemplateMappingCompanyInfo getActProTemplateMappingCompanyInfo(String oql) throws BOSException, EASBizException;
    public ActProTemplateMappingCompanyCollection getActProTemplateMappingCompanyCollection() throws BOSException;
    public ActProTemplateMappingCompanyCollection getActProTemplateMappingCompanyCollection(EntityViewInfo view) throws BOSException;
    public ActProTemplateMappingCompanyCollection getActProTemplateMappingCompanyCollection(String oql) throws BOSException;
}