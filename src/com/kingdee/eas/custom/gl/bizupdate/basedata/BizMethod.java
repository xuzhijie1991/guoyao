package com.kingdee.eas.custom.gl.bizupdate.basedata;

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
import com.kingdee.eas.custom.gl.bizupdate.basedata.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BizMethod extends DataBase implements IBizMethod
{
    public BizMethod()
    {
        super();
        registerInterface(IBizMethod.class, this);
    }
    public BizMethod(Context ctx)
    {
        super(ctx);
        registerInterface(IBizMethod.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("B321E4F7");
    }
    private BizMethodController getController() throws BOSException
    {
        return (BizMethodController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public BizMethodInfo getBizMethodInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getBizMethodInfo(getContext(), pk);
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
    public BizMethodInfo getBizMethodInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getBizMethodInfo(getContext(), pk, selector);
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
    public BizMethodInfo getBizMethodInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getBizMethodInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public BizMethodCollection getBizMethodCollection() throws BOSException
    {
        try {
            return getController().getBizMethodCollection(getContext());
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
    public BizMethodCollection getBizMethodCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getBizMethodCollection(getContext(), view);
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
    public BizMethodCollection getBizMethodCollection(String oql) throws BOSException
    {
        try {
            return getController().getBizMethodCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}