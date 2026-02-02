package com.kingdee.eas.custom.gl.cf;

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

public interface ISingleBankApply extends ICoreBillBase
{
    public SingleBankApplyCollection getSingleBankApplyCollection() throws BOSException;
    public SingleBankApplyCollection getSingleBankApplyCollection(EntityViewInfo view) throws BOSException;
    public SingleBankApplyCollection getSingleBankApplyCollection(String oql) throws BOSException;
    public SingleBankApplyInfo getSingleBankApplyInfo(IObjectPK pk) throws BOSException, EASBizException;
    public SingleBankApplyInfo getSingleBankApplyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public SingleBankApplyInfo getSingleBankApplyInfo(String oql) throws BOSException, EASBizException;
}