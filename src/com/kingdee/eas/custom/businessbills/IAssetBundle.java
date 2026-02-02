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
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface IAssetBundle extends ICoreBillBase
{
    public AssetBundleCollection getAssetBundleCollection() throws BOSException;
    public AssetBundleCollection getAssetBundleCollection(EntityViewInfo view) throws BOSException;
    public AssetBundleCollection getAssetBundleCollection(String oql) throws BOSException;
    public AssetBundleInfo getAssetBundleInfo(IObjectPK pk) throws BOSException, EASBizException;
    public AssetBundleInfo getAssetBundleInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public AssetBundleInfo getAssetBundleInfo(String oql) throws BOSException, EASBizException;
}