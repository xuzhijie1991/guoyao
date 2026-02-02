package com.kingdee.eas.custom.cbudget.app;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.cbudget.Test2Collection;
import com.kingdee.eas.custom.cbudget.Test2Info;
import com.kingdee.eas.framework.app.DataBaseController;
import java.rmi.RemoteException;

public interface Test2Controller extends DataBaseController {
  Test2Info getTest2Info(Context paramContext, IObjectPK paramIObjectPK) throws BOSException, EASBizException, RemoteException;
  
  Test2Info getTest2Info(Context paramContext, IObjectPK paramIObjectPK, SelectorItemCollection paramSelectorItemCollection) throws BOSException, EASBizException, RemoteException;
  
  Test2Info getTest2Info(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  Test2Collection getTest2Collection(Context paramContext) throws BOSException, RemoteException;
  
  Test2Collection getTest2Collection(Context paramContext, EntityViewInfo paramEntityViewInfo) throws BOSException, RemoteException;
  
  Test2Collection getTest2Collection(Context paramContext, String paramString) throws BOSException, RemoteException;
}


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\app\Test2Controller.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */