package com.kingdee.eas.custom.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.bills.app.*;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ContractPackage extends CoreBillBase implements IContractPackage
{
    public ContractPackage()
    {
        super();
        registerInterface(IContractPackage.class, this);
    }
    public ContractPackage(Context ctx)
    {
        super(ctx);
        registerInterface(IContractPackage.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("CE7C144D");
    }
    private ContractPackageController getController() throws BOSException
    {
        return (ContractPackageController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ContractPackageCollection getContractPackageCollection() throws BOSException
    {
        try {
            return getController().getContractPackageCollection(getContext());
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
    public ContractPackageCollection getContractPackageCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getContractPackageCollection(getContext(), view);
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
    public ContractPackageCollection getContractPackageCollection(String oql) throws BOSException
    {
        try {
            return getController().getContractPackageCollection(getContext(), oql);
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
    public ContractPackageInfo getContractPackageInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getContractPackageInfo(getContext(), pk);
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
    public ContractPackageInfo getContractPackageInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getContractPackageInfo(getContext(), pk, selector);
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
    public ContractPackageInfo getContractPackageInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getContractPackageInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}