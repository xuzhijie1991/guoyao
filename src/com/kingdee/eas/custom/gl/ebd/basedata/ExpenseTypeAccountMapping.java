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

public class ExpenseTypeAccountMapping extends DataBase implements IExpenseTypeAccountMapping
{
    public ExpenseTypeAccountMapping()
    {
        super();
        registerInterface(IExpenseTypeAccountMapping.class, this);
    }
    public ExpenseTypeAccountMapping(Context ctx)
    {
        super(ctx);
        registerInterface(IExpenseTypeAccountMapping.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("DACF33EB");
    }
    private ExpenseTypeAccountMappingController getController() throws BOSException
    {
        return (ExpenseTypeAccountMappingController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ExpenseTypeAccountMappingInfo getExpenseTypeAccountMappingInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getExpenseTypeAccountMappingInfo(getContext(), pk);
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
    public ExpenseTypeAccountMappingInfo getExpenseTypeAccountMappingInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getExpenseTypeAccountMappingInfo(getContext(), pk, selector);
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
    public ExpenseTypeAccountMappingInfo getExpenseTypeAccountMappingInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getExpenseTypeAccountMappingInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ExpenseTypeAccountMappingCollection getExpenseTypeAccountMappingCollection() throws BOSException
    {
        try {
            return getController().getExpenseTypeAccountMappingCollection(getContext());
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
    public ExpenseTypeAccountMappingCollection getExpenseTypeAccountMappingCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getExpenseTypeAccountMappingCollection(getContext(), view);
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
    public ExpenseTypeAccountMappingCollection getExpenseTypeAccountMappingCollection(String oql) throws BOSException
    {
        try {
            return getController().getExpenseTypeAccountMappingCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}