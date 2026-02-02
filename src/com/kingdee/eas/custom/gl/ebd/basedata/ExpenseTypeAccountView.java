package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.gl.ebd.basedata.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ExpenseTypeAccountView extends DataBase implements IExpenseTypeAccountView
{
    public ExpenseTypeAccountView()
    {
        super();
        registerInterface(IExpenseTypeAccountView.class, this);
    }
    public ExpenseTypeAccountView(Context ctx)
    {
        super(ctx);
        registerInterface(IExpenseTypeAccountView.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("02DE3CA8");
    }
    private ExpenseTypeAccountViewController getController() throws BOSException
    {
        return (ExpenseTypeAccountViewController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ExpenseTypeAccountViewInfo getExpenseTypeAccountViewInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getExpenseTypeAccountViewInfo(getContext(), pk);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@param selector 取值
     *@return
     */
    public ExpenseTypeAccountViewInfo getExpenseTypeAccountViewInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getExpenseTypeAccountViewInfo(getContext(), pk, selector);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param oql 取值
     *@return
     */
    public ExpenseTypeAccountViewInfo getExpenseTypeAccountViewInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getExpenseTypeAccountViewInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ExpenseTypeAccountViewCollection getExpenseTypeAccountViewCollection() throws BOSException
    {
        try {
            return getController().getExpenseTypeAccountViewCollection(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@param view 取集合
     *@return
     */
    public ExpenseTypeAccountViewCollection getExpenseTypeAccountViewCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getExpenseTypeAccountViewCollection(getContext(), view);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@param oql 取集合
     *@return
     */
    public ExpenseTypeAccountViewCollection getExpenseTypeAccountViewCollection(String oql) throws BOSException
    {
        try {
            return getController().getExpenseTypeAccountViewCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}