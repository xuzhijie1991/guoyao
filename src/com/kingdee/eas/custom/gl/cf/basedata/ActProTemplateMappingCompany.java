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

public class ActProTemplateMappingCompany extends DataBase implements IActProTemplateMappingCompany
{
    public ActProTemplateMappingCompany()
    {
        super();
        registerInterface(IActProTemplateMappingCompany.class, this);
    }
    public ActProTemplateMappingCompany(Context ctx)
    {
        super(ctx);
        registerInterface(IActProTemplateMappingCompany.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("0E04D38A");
    }
    private ActProTemplateMappingCompanyController getController() throws BOSException
    {
        return (ActProTemplateMappingCompanyController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ActProTemplateMappingCompanyInfo getActProTemplateMappingCompanyInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getActProTemplateMappingCompanyInfo(getContext(), pk);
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
    public ActProTemplateMappingCompanyInfo getActProTemplateMappingCompanyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getActProTemplateMappingCompanyInfo(getContext(), pk, selector);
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
    public ActProTemplateMappingCompanyInfo getActProTemplateMappingCompanyInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getActProTemplateMappingCompanyInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ActProTemplateMappingCompanyCollection getActProTemplateMappingCompanyCollection() throws BOSException
    {
        try {
            return getController().getActProTemplateMappingCompanyCollection(getContext());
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
    public ActProTemplateMappingCompanyCollection getActProTemplateMappingCompanyCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getActProTemplateMappingCompanyCollection(getContext(), view);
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
    public ActProTemplateMappingCompanyCollection getActProTemplateMappingCompanyCollection(String oql) throws BOSException
    {
        try {
            return getController().getActProTemplateMappingCompanyCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}