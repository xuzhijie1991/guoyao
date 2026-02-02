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

public interface IProvisionRatio extends IDataBase
{
    public ProvisionRatioInfo getProvisionRatioInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ProvisionRatioInfo getProvisionRatioInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ProvisionRatioInfo getProvisionRatioInfo(String oql) throws BOSException, EASBizException;
    public ProvisionRatioCollection getProvisionRatioCollection() throws BOSException;
    public ProvisionRatioCollection getProvisionRatioCollection(EntityViewInfo view) throws BOSException;
    public ProvisionRatioCollection getProvisionRatioCollection(String oql) throws BOSException;
}