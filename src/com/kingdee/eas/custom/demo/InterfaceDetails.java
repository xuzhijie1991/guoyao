package com.kingdee.eas.custom.demo;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.eas.custom.demo.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class InterfaceDetails extends DataBase implements IInterfaceDetails
{
    public InterfaceDetails()
    {
        super();
        registerInterface(IInterfaceDetails.class, this);
    }
    public InterfaceDetails(Context ctx)
    {
        super(ctx);
        registerInterface(IInterfaceDetails.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("1B6AA949");
    }
    private InterfaceDetailsController getController() throws BOSException
    {
        return (InterfaceDetailsController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public InterfaceDetailsInfo getInterfaceDetailsInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getInterfaceDetailsInfo(getContext(), pk);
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
    public InterfaceDetailsInfo getInterfaceDetailsInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getInterfaceDetailsInfo(getContext(), pk, selector);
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
    public InterfaceDetailsInfo getInterfaceDetailsInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getInterfaceDetailsInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public InterfaceDetailsCollection getInterfaceDetailsCollection() throws BOSException
    {
        try {
            return getController().getInterfaceDetailsCollection(getContext());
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
    public InterfaceDetailsCollection getInterfaceDetailsCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getInterfaceDetailsCollection(getContext(), view);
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
    public InterfaceDetailsCollection getInterfaceDetailsCollection(String oql) throws BOSException
    {
        try {
            return getController().getInterfaceDetailsCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}