package com.kingdee.eas.custom.cbudget;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.framework.IDataBase;

public interface ITest2 extends IDataBase {
  Test2Info getTest2Info(IObjectPK paramIObjectPK) throws BOSException, EASBizException;
  
  Test2Info getTest2Info(IObjectPK paramIObjectPK, SelectorItemCollection paramSelectorItemCollection) throws BOSException, EASBizException;
  
  Test2Info getTest2Info(String paramString) throws BOSException, EASBizException;
  
  Test2Collection getTest2Collection() throws BOSException;
  
  Test2Collection getTest2Collection(EntityViewInfo paramEntityViewInfo) throws BOSException;
  
  Test2Collection getTest2Collection(String paramString) throws BOSException;
}


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\ITest2.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */