package com.kingdee.eas.custom.gl.cf.basedata;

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
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.custom.gl.cf.basedata.app.*;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ActProVoucherFieldMapping extends DataBase implements IActProVoucherFieldMapping
{
    public ActProVoucherFieldMapping()
    {
        super();
        registerInterface(IActProVoucherFieldMapping.class, this);
    }
    public ActProVoucherFieldMapping(Context ctx)
    {
        super(ctx);
        registerInterface(IActProVoucherFieldMapping.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("6A4C1B41");
    }
    private ActProVoucherFieldMappingController getController() throws BOSException
    {
        return (ActProVoucherFieldMappingController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getActProVoucherFieldMappingInfo(getContext(), pk);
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
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getActProVoucherFieldMappingInfo(getContext(), pk, selector);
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
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getActProVoucherFieldMappingInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection() throws BOSException
    {
        try {
            return getController().getActProVoucherFieldMappingCollection(getContext());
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
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getActProVoucherFieldMappingCollection(getContext(), view);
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
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection(String oql) throws BOSException
    {
        try {
            return getController().getActProVoucherFieldMappingCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}