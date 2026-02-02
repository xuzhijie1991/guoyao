package com.kingdee.eas.custom.commonutil.facade;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.eas.custom.commonutil.facade.*;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class DBUtilsFacade extends AbstractBizCtrl implements IDBUtilsFacade
{
    public DBUtilsFacade()
    {
        super();
        registerInterface(IDBUtilsFacade.class, this);
    }
    public DBUtilsFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IDBUtilsFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("6AC85EE2");
    }
    private DBUtilsFacadeController getController() throws BOSException
    {
        return (DBUtilsFacadeController)getBizController();
    }
    /**
     *执行sql-User defined method
     *@param executeSql 执行SQL
     */
    public void executeSqlVoid(String executeSql) throws BOSException, EASBizException
    {
        try {
            getController().executeSqlVoid(getContext(), executeSql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *[description][%description][invokedemo][%invokedemo][returndesc]查询结果[%returndesc]-User defined method
     *@param executeSql 执行SQL
     *@return
     */
    public IRowSet executeQuery(String executeSql) throws BOSException, EASBizException
    {
        try {
            return getController().executeQuery(getContext(), executeSql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}