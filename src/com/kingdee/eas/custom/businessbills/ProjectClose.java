package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ProjectClose extends CoreBillBase implements IProjectClose
{
    public ProjectClose()
    {
        super();
        registerInterface(IProjectClose.class, this);
    }
    public ProjectClose(Context ctx)
    {
        super(ctx);
        registerInterface(IProjectClose.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("8A4D6B46");
    }
    private ProjectCloseController getController() throws BOSException
    {
        return (ProjectCloseController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ProjectCloseCollection getProjectCloseCollection() throws BOSException
    {
        try {
            return getController().getProjectCloseCollection(getContext());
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
    public ProjectCloseCollection getProjectCloseCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getProjectCloseCollection(getContext(), view);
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
    public ProjectCloseCollection getProjectCloseCollection(String oql) throws BOSException
    {
        try {
            return getController().getProjectCloseCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ProjectCloseInfo getProjectCloseInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getProjectCloseInfo(getContext(), pk);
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
    public ProjectCloseInfo getProjectCloseInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getProjectCloseInfo(getContext(), pk, selector);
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
    public ProjectCloseInfo getProjectCloseInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getProjectCloseInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}