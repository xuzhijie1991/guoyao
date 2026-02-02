package com.kingdee.eas.custom.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.bills.app.*;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ContractPackageEntry extends CoreBillEntryBase implements IContractPackageEntry
{
    public ContractPackageEntry()
    {
        super();
        registerInterface(IContractPackageEntry.class, this);
    }
    public ContractPackageEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IContractPackageEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("8755AC25");
    }
    private ContractPackageEntryController getController() throws BOSException
    {
        return (ContractPackageEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ContractPackageEntryInfo getContractPackageEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getContractPackageEntryInfo(getContext(), pk);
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
    public ContractPackageEntryInfo getContractPackageEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getContractPackageEntryInfo(getContext(), pk, selector);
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
    public ContractPackageEntryInfo getContractPackageEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getContractPackageEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ContractPackageEntryCollection getContractPackageEntryCollection() throws BOSException
    {
        try {
            return getController().getContractPackageEntryCollection(getContext());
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
    public ContractPackageEntryCollection getContractPackageEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getContractPackageEntryCollection(getContext(), view);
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
    public ContractPackageEntryCollection getContractPackageEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getContractPackageEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}