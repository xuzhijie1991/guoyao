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

public class ContractChange extends CoreBillBase implements IContractChange
{
    public ContractChange()
    {
        super();
        registerInterface(IContractChange.class, this);
    }
    public ContractChange(Context ctx)
    {
        super(ctx);
        registerInterface(IContractChange.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("E4FE9E89");
    }
    private ContractChangeController getController() throws BOSException
    {
        return (ContractChangeController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ContractChangeCollection getContractChangeCollection() throws BOSException
    {
        try {
            return getController().getContractChangeCollection(getContext());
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
    public ContractChangeCollection getContractChangeCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getContractChangeCollection(getContext(), view);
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
    public ContractChangeCollection getContractChangeCollection(String oql) throws BOSException
    {
        try {
            return getController().getContractChangeCollection(getContext(), oql);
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
    public ContractChangeInfo getContractChangeInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getContractChangeInfo(getContext(), pk);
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
    public ContractChangeInfo getContractChangeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getContractChangeInfo(getContext(), pk, selector);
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
    public ContractChangeInfo getContractChangeInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getContractChangeInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *根据新旧和租赁合同的数值差异生成变更单-User defined method
     *@param oldContract 旧合同
     *@param newContract 新合同
     */
    public void genByContractDiff(TenantContractInfo oldContract, TenantContractInfo newContract) throws BOSException
    {
        try {
            getController().genByContractDiff(getContext(), oldContract, newContract);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}