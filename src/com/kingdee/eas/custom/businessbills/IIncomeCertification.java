package com.kingdee.eas.custom.businessbills;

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

public interface IIncomeCertification extends IDataBase
{
    public IncomeCertificationInfo getIncomeCertificationInfo(IObjectPK pk) throws BOSException, EASBizException;
    public IncomeCertificationInfo getIncomeCertificationInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public IncomeCertificationInfo getIncomeCertificationInfo(String oql) throws BOSException, EASBizException;
    public IncomeCertificationCollection getIncomeCertificationCollection() throws BOSException;
    public IncomeCertificationCollection getIncomeCertificationCollection(EntityViewInfo view) throws BOSException;
    public IncomeCertificationCollection getIncomeCertificationCollection(String oql) throws BOSException;
}