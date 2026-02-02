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

public interface ITeamBankApply extends ICoreBillBase
{
    public TeamBankApplyCollection getTeamBankApplyCollection() throws BOSException;
    public TeamBankApplyCollection getTeamBankApplyCollection(EntityViewInfo view) throws BOSException;
    public TeamBankApplyCollection getTeamBankApplyCollection(String oql) throws BOSException;
    public TeamBankApplyInfo getTeamBankApplyInfo(IObjectPK pk) throws BOSException, EASBizException;
    public TeamBankApplyInfo getTeamBankApplyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public TeamBankApplyInfo getTeamBankApplyInfo(String oql) throws BOSException, EASBizException;
}